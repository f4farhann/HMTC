package com.hmtc.app.model

enum class UserRole(val label: String, val description: String) {
    USER("User / Patient", "Book doctors & lab tests"),
    DOCTOR("Doctor", "Manage appointments & patient requests"),
    ADMIN("Admin", "Global system management & order dispatch")
}

data class UserAccount(
    val email: String,
    val name: String,
    val role: UserRole,
    val doctorId: String? = null
)

data class DoctorCategory(
    val id: String,
    val name: String,
    val iconName: String,
    val doctorCount: Int,
    val tag: String
)

data class Doctor(
    val id: String,
    val name: String,
    val email: String,
    val categoryId: String,
    val categoryName: String,
    val qualification: String,
    val experienceYears: Int,
    val rating: Double,
    val reviewsCount: Int,
    val fee: Double,
    val hospital: String,
    val bio: String,
    val availableDays: List<String>,
    val availableSlots: List<String>
)

data class LabTest(
    val id: String,
    val name: String,
    val category: String,
    val originalPrice: Double,
    val discountedPrice: Double,
    val durationHours: Int,
    val fastingRequired: Boolean,
    val parametersCount: Int,
    val description: String,
    val testIncludes: List<String>
)

enum class AppointmentStatus(val label: String) {
    PENDING("Pending"),
    ACCEPTED("Accepted"),
    DENIED("Denied"),
    COMPLETED("Completed"),
    CANCELLED("Cancelled")
}

data class Appointment(
    val id: String,
    val doctorId: String,
    val doctorName: String,
    val categoryName: String,
    val patientName: String,
    val patientAge: Int,
    val patientPhone: String,
    val issueDescription: String,
    val date: String,
    val timeSlot: String,
    val fee: Double,
    val status: AppointmentStatus
)

enum class TestOrderStatus(val label: String) {
    PENDING_ACTION("Pending Action"),
    SAMPLE_COLLECTED("Sample Collected"),
    PROCESSING("Processing"),
    REPORT_READY("Report Ready"),
    CANCELLED("Cancelled")
}

data class LabTestOrder(
    val id: String,
    val testId: String,
    val testName: String,
    val userName: String,
    val userPhone: String,
    val address: String,
    val date: String,
    val timeSlot: String,
    val totalAmount: Double,
    val status: TestOrderStatus
)
