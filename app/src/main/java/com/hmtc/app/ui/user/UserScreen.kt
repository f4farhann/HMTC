package com.hmtc.app.ui.user

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.HealthAndSafety
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.hmtc.app.data.MockData
import com.hmtc.app.model.Appointment
import com.hmtc.app.model.AppointmentStatus
import com.hmtc.app.model.Doctor
import com.hmtc.app.model.LabTest
import com.hmtc.app.model.LabTestOrder
import com.hmtc.app.model.TestOrderStatus
import com.hmtc.app.ui.components.AppointmentCard
import com.hmtc.app.ui.components.DoctorBookingDialog
import com.hmtc.app.ui.components.DoctorCategoryCard
import com.hmtc.app.ui.components.DoctorItemCard
import com.hmtc.app.ui.components.LabTestBookingBottomSheet
import com.hmtc.app.ui.components.LabTestItemCard
import com.hmtc.app.ui.components.TestOrderCard

@Composable
fun UserHomeScreen(
    appointments: List<Appointment>,
    labOrders: List<LabTestOrder>,
    onBookAppointment: (Appointment) -> Unit,
    onBookTestOrder: (LabTestOrder) -> Unit,
    onCancelAppointment: (String) -> Unit,
    onLogout: () -> Unit
) {
    var selectedUserTab by remember { mutableStateOf(0) }
    var searchQuery by remember { mutableStateOf("") }
    var selectedCategoryId by remember { mutableStateOf<String?>(null) }

    var doctorToBook by remember { mutableStateOf<Doctor?>(null) }
    var testToBook by remember { mutableStateOf<LabTest?>(null) }

    Column(modifier = Modifier.fillMaxSize()) {
        Surface(
            color = MaterialTheme.colorScheme.primary,
            shape = RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Row(
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .clip(CircleShape)
                                .background(Color.White.copy(alpha = 0.2f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Person,
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier.size(28.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                text = "Welcome back 👋",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.White.copy(alpha = 0.8f)
                            )
                            Text(
                                text = "Alex Morgan",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }
                    }

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        BadgedBox(badge = { Badge { Text("${appointments.size + labOrders.size}") } }) {
                            IconButton(onClick = {}) {
                                Icon(
                                    imageVector = Icons.Filled.Notifications,
                                    contentDescription = "Notifications",
                                    tint = Color.White
                                )
                            }
                        }

                        IconButton(onClick = onLogout) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ExitToApp,
                                contentDescription = "Logout",
                                tint = Color.White
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = { Text("Search Doctors, Specialties, Lab Tests...", color = Color.White.copy(0.7f)) },
                    leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null, tint = Color.White) },
                    trailingIcon = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(onClick = { searchQuery = "" }) {
                                Icon(Icons.Filled.Clear, contentDescription = "Clear Search", tint = Color.White)
                            }
                        }
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = Color.White.copy(alpha = 0.2f),
                        unfocusedContainerColor = Color.White.copy(alpha = 0.15f),
                        focusedBorderColor = Color.White,
                        unfocusedBorderColor = Color.Transparent,
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White
                    ),
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }

        ScrollableTabRow(
            selectedTabIndex = selectedUserTab,
            edgePadding = 16.dp,
            containerColor = MaterialTheme.colorScheme.background,
            modifier = Modifier.fillMaxWidth()
        ) {
            Tab(
                selected = selectedUserTab == 0,
                onClick = { selectedUserTab = 0 },
                text = { Text("Explore & Book", fontWeight = FontWeight.Bold) }
            )
            Tab(
                selected = selectedUserTab == 1,
                onClick = { selectedUserTab = 1 },
                text = {
                    Text(
                        "My Bookings (${appointments.size + labOrders.size})",
                        fontWeight = FontWeight.Bold
                    )
                }
            )
        }

        if (selectedUserTab == 0) {
            BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
                val gridSpanCount = when {
                    maxWidth >= 840.dp -> 3
                    maxWidth >= 600.dp -> 2
                    else -> 1
                }

                val filteredDoctors = MockData.doctors.filter { doc ->
                    (selectedCategoryId == null || doc.categoryId == selectedCategoryId) &&
                            (searchQuery.isBlank() || doc.name.contains(searchQuery, ignoreCase = true) ||
                                    doc.categoryName.contains(searchQuery, ignoreCase = true))
                }

                val filteredTests = MockData.labTests.filter { test ->
                    searchQuery.isBlank() || test.name.contains(searchQuery, ignoreCase = true) ||
                            test.category.contains(searchQuery, ignoreCase = true)
                }

                LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    item {
                        Card(
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.padding(16.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(44.dp)
                                        .clip(CircleShape)
                                        .background(MaterialTheme.colorScheme.secondary),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.HealthAndSafety,
                                        contentDescription = null,
                                        tint = Color.White
                                    )
                                }
                                Spacer(modifier = Modifier.width(12.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "20% Discount on Health Checkups",
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onSecondaryContainer
                                    )
                                    Text(
                                        text = "Free home sample collection for orders over ₹500",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.8f)
                                    )
                                }
                            }
                        }
                    }

                    item {
                        Column {
                            Row(
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = "Doctor Categories",
                                    style = MaterialTheme.typography.titleLarge,
                                    fontWeight = FontWeight.Bold
                                )

                                if (selectedCategoryId != null) {
                                    Text(
                                        text = "Clear Filter",
                                        color = MaterialTheme.colorScheme.primary,
                                        style = MaterialTheme.typography.labelMedium,
                                        modifier = Modifier.clickable { selectedCategoryId = null }
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(10.dp))

                            LazyRow(
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                items(MockData.categories) { category ->
                                    DoctorCategoryCard(
                                        category = category,
                                        isSelected = selectedCategoryId == category.id,
                                        onClick = {
                                            selectedCategoryId =
                                                if (selectedCategoryId == category.id) null else category.id
                                        }
                                    )
                                }
                            }
                        }
                    }

                    item {
                        Text(
                            text = "Book Lab Tests",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    item {
                        LazyVerticalGrid(
                            columns = GridCells.Fixed(gridSpanCount),
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(if (gridSpanCount > 1) 320.dp else 600.dp)
                        ) {
                            items(filteredTests) { labTest ->
                                LabTestItemCard(
                                    labTest = labTest,
                                    onOrderClick = { testToBook = labTest }
                                )
                            }
                        }
                    }

                    item {
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = if (selectedCategoryId != null) "Available Specialists" else "Top Recommended Doctors",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "${filteredDoctors.size} Found",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    items(filteredDoctors) { doctor ->
                        DoctorItemCard(
                            doctor = doctor,
                            onBookClick = { doctorToBook = doctor }
                        )
                    }
                }
            }
        } else {
            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                item {
                    Text(
                        text = "My Doctor Appointments (${appointments.size})",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                }

                if (appointments.isEmpty()) {
                    item {
                        Surface(
                            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 8.dp)
                        ) {
                            Text(
                                text = "No appointments booked yet. Explore doctors to schedule one!",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(16.dp)
                            )
                        }
                    }
                } else {
                    items(appointments) { apt ->
                        AppointmentCard(
                            appointment = apt,
                            onCancel = { onCancelAppointment(apt.id) }
                        )
                    }
                }

                item {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "My Lab Test Orders (${labOrders.size})",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                }

                if (labOrders.isEmpty()) {
                    item {
                        Surface(
                            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 8.dp)
                        ) {
                            Text(
                                text = "No lab test orders placed yet.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(16.dp)
                            )
                        }
                    }
                } else {
                    items(labOrders) { order ->
                        TestOrderCard(order = order)
                    }
                }
            }
        }
    }

    doctorToBook?.let { doc ->
        DoctorBookingDialog(
            doctor = doc,
            onDismiss = { doctorToBook = null },
            onConfirmBooking = { date, timeSlot, patientName, age, issue ->
                val newAppointment = Appointment(
                    id = "apt_${System.currentTimeMillis() % 10000}",
                    doctorId = doc.id,
                    doctorName = doc.name,
                    categoryName = doc.categoryName,
                    patientName = patientName,
                    patientAge = age,
                    patientPhone = "+1 555-0192",
                    issueDescription = issue,
                    date = date,
                    timeSlot = timeSlot,
                    fee = doc.fee,
                    status = AppointmentStatus.PENDING
                )
                onBookAppointment(newAppointment)
                doctorToBook = null
            }
        )
    }

    testToBook?.let { labTest ->
        LabTestBookingBottomSheet(
            labTest = labTest,
            onDismiss = { testToBook = null },
            onConfirmOrder = { address, dateSlot ->
                val newOrder = LabTestOrder(
                    id = "ord_${System.currentTimeMillis() % 10000}",
                    testId = labTest.id,
                    testName = labTest.name,
                    userName = "Alex Morgan",
                    userPhone = "+1 555-0192",
                    address = address,
                    date = "2026-09-03",
                    timeSlot = dateSlot,
                    totalAmount = labTest.discountedPrice,
                    status = TestOrderStatus.PENDING_ACTION
                )
                onBookTestOrder(newOrder)
                testToBook = null
            }
        )
    }
}
