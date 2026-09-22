package com.hmtc.app.ui.doctor

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.PendingActions
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.hmtc.app.model.Appointment
import com.hmtc.app.model.AppointmentStatus
import com.hmtc.app.model.Doctor
import com.hmtc.app.ui.components.AppointmentCard

@Composable
fun DoctorDashboardScreen(
    doctor: Doctor?,
    appointments: List<Appointment>,
    onAcceptAppointment: (String) -> Unit,
    onDenyAppointment: (String) -> Unit,
    onLogout: () -> Unit
) {
    var selectedTab by remember { mutableIntStateOf(0) }

    val doctorName = doctor?.name ?: "Dr. Healthcare Specialist"
    val doctorSpecialty = doctor?.let { "${it.categoryName} • ${it.hospital}" } ?: "Specialist • City Medical Hospital"

    // Filter appointments for this doctor if matching
    val filteredAppointments = if (doctor != null) {
        appointments.filter { it.doctorId == doctor.id || it.doctorName.equals(doctor.name, ignoreCase = true) }
    } else {
        appointments
    }

    val pendingRequests = filteredAppointments.filter { it.status == AppointmentStatus.PENDING }
    val upcomingAppointments = filteredAppointments.filter { it.status == AppointmentStatus.ACCEPTED }
    val historyAppointments = filteredAppointments.filter {
        it.status == AppointmentStatus.COMPLETED ||
                it.status == AppointmentStatus.DENIED ||
                it.status == AppointmentStatus.CANCELLED
    }

    Column(modifier = Modifier.fillMaxSize()) {
        Surface(
            color = MaterialTheme.colorScheme.primary,
            shape = RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(52.dp)
                            .clip(CircleShape)
                            .background(Color.White.copy(alpha = 0.2f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Person,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(32.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Doctor Portal Logged In",
                            style = MaterialTheme.typography.labelMedium,
                            color = Color.White.copy(alpha = 0.8f)
                        )
                        Text(
                            text = doctorName,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Text(
                            text = doctorSpecialty,
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.White.copy(alpha = 0.9f)
                        )
                    }

                    IconButton(onClick = onLogout) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ExitToApp,
                            contentDescription = "Logout",
                            tint = Color.White
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    StatBadge(
                        title = "Pending",
                        value = "${pendingRequests.size}",
                        icon = Icons.Filled.PendingActions,
                        containerColor = Color.White.copy(alpha = 0.2f),
                        modifier = Modifier.weight(1f)
                    )
                    StatBadge(
                        title = "Upcoming",
                        value = "${upcomingAppointments.size}",
                        icon = Icons.Filled.CalendarMonth,
                        containerColor = Color.White.copy(alpha = 0.2f),
                        modifier = Modifier.weight(1f)
                    )
                    StatBadge(
                        title = "Rating",
                        value = "${doctor?.rating ?: 4.9} ★",
                        icon = Icons.Filled.Star,
                        containerColor = Color.White.copy(alpha = 0.2f),
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }

        PrimaryTabRow(
            selectedTabIndex = selectedTab,
            containerColor = MaterialTheme.colorScheme.background,
            modifier = Modifier.fillMaxWidth()
        ) {
            Tab(
                selected = selectedTab == 0,
                onClick = { selectedTab = 0 },
                text = { Text("Pending (${pendingRequests.size})", fontWeight = FontWeight.Bold) }
            )
            Tab(
                selected = selectedTab == 1,
                onClick = { selectedTab = 1 },
                text = { Text("Upcoming (${upcomingAppointments.size})", fontWeight = FontWeight.Bold) }
            )
            Tab(
                selected = selectedTab == 2,
                onClick = { selectedTab = 2 },
                text = { Text("History (${historyAppointments.size})", fontWeight = FontWeight.Bold) }
            )
        }

        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            when (selectedTab) {
                0 -> {
                    item {
                        Text(
                            text = "Pending Patient Requests for $doctorName",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    if (pendingRequests.isEmpty()) {
                        item {
                            EmptyStateCard(message = "No pending patient requests for $doctorName. All caught up!")
                        }
                    } else {
                        items(pendingRequests) { appointment ->
                            AppointmentCard(
                                appointment = appointment,
                                showDoctorActions = true,
                                onAccept = { onAcceptAppointment(appointment.id) },
                                onDeny = { onDenyAppointment(appointment.id) }
                            )
                        }
                    }
                }

                1 -> {
                    item {
                        Text(
                            text = "Confirmed Upcoming Schedule",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    if (upcomingAppointments.isEmpty()) {
                        item {
                           // EmptyStateCard(message = "No upcoming accepted appointments.")
                        }
                    } else {
                        items(upcomingAppointments) { appointment ->
                            AppointmentCard(
                                appointment = appointment,
                                showDoctorActions = false
                            )
                        }
                    }
                }

                2 -> {
                    item {
                        Text(
                            text = "Past Visit History & Records",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    if (historyAppointments.isEmpty()) {
                        item {
                            EmptyStateCard(message = "No past appointment history recorded.")
                        }
                    } else {
                        items(historyAppointments) { appointment ->
                            AppointmentCard(
                                appointment = appointment,
                                showDoctorActions = false
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun StatBadge(
    title: String,
    value: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    containerColor: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        color = containerColor,
        shape = RoundedCornerShape(12.dp),
        modifier = modifier
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(vertical = 10.dp, horizontal = 6.dp)
        ) {
            Icon(imageVector = icon, contentDescription = null, tint = Color.White, modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.height(2.dp))
            Text(text = value, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = Color.White)
            Text(text = title, style = MaterialTheme.typography.labelSmall, color = Color.White.copy(alpha = 0.8f))
        }
    }
}

@Composable
fun EmptyStateCard(message: String) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)),
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(24.dp)
        ) {
            Icon(
                imageVector = Icons.Filled.CheckCircle,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(40.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = message,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
