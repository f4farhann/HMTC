package com.hmtc.app.ui.main

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.hmtc.app.data.MockData
import com.hmtc.app.model.Appointment
import com.hmtc.app.model.AppointmentStatus
import com.hmtc.app.model.Doctor
import com.hmtc.app.model.LabTestOrder
import com.hmtc.app.model.UserAccount
import com.hmtc.app.model.UserRole
import com.hmtc.app.ui.admin.AdminDashboardScreen
import com.hmtc.app.ui.doctor.DoctorDashboardScreen
import com.hmtc.app.ui.splash.SplashScreen
import com.hmtc.app.ui.user.UserHomeScreen

@Composable
fun MainHealthcareApp() {
    var showSplash by remember { mutableStateOf(true) }
    var loggedInAccount by remember { mutableStateOf<UserAccount?>(null) }

    // Global Mock Reactive State
    val doctors = remember { mutableStateListOf<Doctor>().apply { addAll(MockData.doctors) } }
    val appointments = remember { mutableStateListOf<Appointment>().apply { addAll(MockData.initialAppointments) } }
    val labOrders = remember { mutableStateListOf<LabTestOrder>().apply { addAll(MockData.initialTestOrders) } }

    if (showSplash || loggedInAccount == null) {
        SplashScreen(
            registeredDoctors = doctors,
            onLoginSuccess = { account ->
                loggedInAccount = account
                showSplash = false
            }
        )
    } else {
        val user = loggedInAccount!!

        Box(modifier = Modifier.fillMaxSize()) {
            when (user.role) {
                UserRole.USER -> {
                    UserHomeScreen(
                        appointments = appointments,
                        labOrders = labOrders,
                        onBookAppointment = { newApt ->
                            appointments.add(0, newApt)
                        },
                        onBookTestOrder = { newOrder ->
                            labOrders.add(0, newOrder)
                        },
                        onCancelAppointment = { aptId ->
                            val idx = appointments.indexOfFirst { it.id == aptId }
                            if (idx != -1) {
                                appointments[idx] = appointments[idx].copy(status = AppointmentStatus.CANCELLED)
                            }
                        },
                        onLogout = {
                            loggedInAccount = null
                            showSplash = true
                        }
                    )
                }

                UserRole.DOCTOR -> {
                    val currentDoctor = doctors.find { it.id == user.doctorId } ?: doctors.firstOrNull()

                    DoctorDashboardScreen(
                        doctor = currentDoctor,
                        appointments = appointments,
                        onAcceptAppointment = { aptId ->
                            val idx = appointments.indexOfFirst { it.id == aptId }
                            if (idx != -1) {
                                appointments[idx] = appointments[idx].copy(status = AppointmentStatus.ACCEPTED)
                            }
                        },
                        onDenyAppointment = { aptId ->
                            val idx = appointments.indexOfFirst { it.id == aptId }
                            if (idx != -1) {
                                appointments[idx] = appointments[idx].copy(status = AppointmentStatus.DENIED)
                            }
                        },
                        onLogout = {
                            loggedInAccount = null
                            showSplash = true
                        }
                    )
                }

                UserRole.ADMIN -> {
                    AdminDashboardScreen(
                        appointments = appointments,
                        labOrders = labOrders,
                        registeredDoctors = doctors,
                        onUpdateTestStatus = { orderId, newStatus ->
                            val idx = labOrders.indexOfFirst { it.id == orderId }
                            if (idx != -1) {
                                labOrders[idx] = labOrders[idx].copy(status = newStatus)
                            }
                        },
                        onAddNewDoctor = { newDoc ->
                            doctors.add(0, newDoc)
                        },
                        onLogout = {
                            loggedInAccount = null
                            showSplash = true
                        }
                    )
                }
            }
        }
    }
}
