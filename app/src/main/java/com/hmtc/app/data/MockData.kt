package com.hmtc.app.data

import com.hmtc.app.model.Appointment
import com.hmtc.app.model.AppointmentStatus
import com.hmtc.app.model.Doctor
import com.hmtc.app.model.DoctorCategory
import com.hmtc.app.model.LabTest
import com.hmtc.app.model.LabTestOrder
import com.hmtc.app.model.TestOrderStatus

object MockData {

    val categories = listOf(
        DoctorCategory("cat_ortho", "Orthopedic", "accessible", 14, "Bones & Joints"),
        DoctorCategory("cat_gen", "General Physician", "medical_services", 28, "Primary Care"),
        DoctorCategory("cat_cardio", "Cardiologist", "favorite", 12, "Heart Care"),
        DoctorCategory("cat_pedia", "Pediatrician", "child_care", 18, "Child Health"),
        DoctorCategory("cat_neuro", "Neurologist", "psychology", 9, "Brain & Nerves"),
        DoctorCategory("cat_derma", "Dermatologist", "face", 16, "Skin & Hair"),
        DoctorCategory("cat_ent", "ENT Specialist", "hearing", 11, "Ear Nose Throat"),
        DoctorCategory("cat_eye", "Ophthalmologist", "visibility", 15, "Eye Care")
    )

    val doctors = listOf(
        Doctor(
            id = "doc_1",
            name = "Dr. Rajesh Kumar",
            email = "rajesh.kumar@hmtcdoctor.com",
            categoryId = "cat_cardio",
            categoryName = "Cardiologist",
            qualification = "MBBS, MD, DM (Cardiology)",
            experienceYears = 14,
            rating = 4.9,
            reviewsCount = 340,
            fee = 800.0,
            hospital = "City Heart Institute",
            bio = "Senior Interventional Cardiologist specializing in heart checkups, ECG interpretation, and preventive cardiology.",
            availableDays = listOf("Mon", "Wed", "Fri", "Sat"),
            availableSlots = listOf("09:00 AM", "10:30 AM", "02:00 PM", "04:30 PM", "06:00 PM")
        ),
        Doctor(
            id = "doc_2",
            name = "Dr. Sarah Jenkins",
            email = "sarah.jenkins@hmtcdoctor.com",
            categoryId = "cat_ortho",
            categoryName = "Orthopedic",
            qualification = "MBBS, MS (Orthopedics)",
            experienceYears = 11,
            rating = 4.8,
            reviewsCount = 210,
            fee = 650.0,
            hospital = "Apex Joint & Trauma Clinic",
            bio = "Expert in joint replacement, sports injury rehabilitation, and arthritis care with over 11 years of clinical practice.",
            availableDays = listOf("Mon", "Tue", "Thu", "Sat"),
            availableSlots = listOf("10:00 AM", "11:30 AM", "03:00 PM", "05:00 PM")
        ),
        Doctor(
            id = "doc_3",
            name = "Dr. Emily Vance",
            email = "emily.vance@hmtcdoctor.com",
            categoryId = "cat_pedia",
            categoryName = "Pediatrician",
            qualification = "MBBS, DCH, MD (Pediatrics)",
            experienceYears = 9,
            rating = 4.9,
            reviewsCount = 185,
            fee = 500.0,
            hospital = "Sunshine Children's Hospital",
            bio = "Dedicated pediatrician focused on child immunization, growth monitoring, and adolescent health care.",
            availableDays = listOf("Mon", "Wed", "Thu", "Fri"),
            availableSlots = listOf("09:30 AM", "11:00 AM", "02:30 PM", "04:00 PM")
        ),
        Doctor(
            id = "doc_4",
            name = "Dr. Michael Chang",
            email = "michael.chang@hmtcdoctor.com",
            categoryId = "cat_gen",
            categoryName = "General Physician",
            qualification = "MBBS, MD (General Medicine)",
            experienceYears = 16,
            rating = 4.7,
            reviewsCount = 420,
            fee = 400.0,
            hospital = "Metro General Health",
            bio = "Comprehensive primary healthcare, fever diagnosis, diabetes management, and chronic disease consulting.",
            availableDays = listOf("Mon", "Tue", "Wed", "Thu", "Fri", "Sat"),
            availableSlots = listOf("08:30 AM", "10:00 AM", "11:30 AM", "03:00 PM", "05:30 PM")
        ),
        Doctor(
            id = "doc_5",
            name = "Dr. Priya Sharma",
            email = "priya.sharma@hmtcdoctor.com",
            categoryId = "cat_neuro",
            categoryName = "Neurologist",
            qualification = "MBBS, MD, DM (Neurology)",
            experienceYears = 12,
            rating = 4.9,
            reviewsCount = 150,
            fee = 900.0,
            hospital = "Brain & Spine Medical Center",
            bio = "Specialist in migraine, epilepsy treatment, nerve disorders, and stroke care.",
            availableDays = listOf("Tue", "Thu", "Sat"),
            availableSlots = listOf("11:00 AM", "01:30 PM", "04:00 PM")
        ),
        Doctor(
            id = "doc_6",
            name = "Dr. David Miller",
            email = "david.miller@hmtcdoctor.com",
            categoryId = "cat_derma",
            categoryName = "Dermatologist",
            qualification = "MBBS, MD (Dermatology)",
            experienceYears = 8,
            rating = 4.6,
            reviewsCount = 190,
            fee = 600.0,
            hospital = "ClearSkin Laser & Skin Clinic",
            bio = "Cosmetic dermatologist treating acne, psoriasis, hair fall issues, and advanced skin care treatments.",
            availableDays = listOf("Mon", "Wed", "Fri"),
            availableSlots = listOf("10:00 AM", "12:00 PM", "03:30 PM", "06:00 PM")
        )
    )

    val labTests = listOf(
        LabTest(
            id = "test_1",
            name = "Complete Blood Count (CBC)",
            category = "Blood Test",
            originalPrice = 500.0,
            discountedPrice = 299.0,
            durationHours = 12,
            fastingRequired = false,
            parametersCount = 28,
            description = "Measures RBC, WBC, Hemoglobin, Platelets, and differential count to check overall health.",
            testIncludes = listOf("Hemoglobin", "RBC Count", "WBC Count", "Platelet Count", "PCV / Hematocrit")
        ),
        LabTest(
            id = "test_2",
            name = "MRI Brain & Spine",
            category = "Imaging",
            originalPrice = 6500.0,
            discountedPrice = 4999.0,
            durationHours = 24,
            fastingRequired = false,
            parametersCount = 1,
            description = "High-resolution 3T MRI scan for detailed brain structures, spinal cord, and disc evaluation.",
            testIncludes = listOf("3T MRI Brain", "Cervical & Lumbar Spine Scan", "Radiologist Consult")
        ),
        LabTest(
            id = "test_3",
            name = "Chest X-Ray Digital",
            category = "X-Ray",
            originalPrice = 800.0,
            discountedPrice = 450.0,
            durationHours = 6,
            fastingRequired = false,
            parametersCount = 1,
            description = "Digital PA view chest X-ray for pulmonary infections, ribs, and heart size evaluation.",
            testIncludes = listOf("Chest PA View", "Digital Softcopy Report")
        ),
        LabTest(
            id = "test_4",
            name = "Lipid Profile & Cholesterol",
            category = "Blood Test",
            originalPrice = 900.0,
            discountedPrice = 599.0,
            durationHours = 12,
            fastingRequired = true,
            parametersCount = 8,
            description = "Comprehensive cardiac screening test checking LDL, HDL, Triglycerides, and Total Cholesterol.",
            testIncludes = listOf("Total Cholesterol", "HDL (Good Cholesterol)", "LDL (Bad Cholesterol)", "Triglycerides")
        ),
        LabTest(
            id = "test_5",
            name = "HbA1c Diabetes Screen",
            category = "Blood Test",
            originalPrice = 700.0,
            discountedPrice = 399.0,
            durationHours = 8,
            fastingRequired = false,
            parametersCount = 3,
            description = "Checks average blood sugar levels over the past 3 months to monitor and detect diabetes.",
            testIncludes = listOf("Glycated Hemoglobin (HbA1c)", "Average Blood Glucose (eAG)")
        ),
        LabTest(
            id = "test_6",
            name = "Full Body Wellness Checkup",
            category = "Health Package",
            originalPrice = 3500.0,
            discountedPrice = 1499.0,
            durationHours = 24,
            fastingRequired = true,
            parametersCount = 68,
            description = "All-inclusive health package covering liver, kidney, heart, blood sugar, lipid, and thyroid profiles.",
            testIncludes = listOf("CBC (28 tests)", "Liver Function (11 tests)", "Kidney Function (8 tests)", "Lipid Profile", "Thyroid T3/T4/TSH")
        )
    )

    val initialAppointments = listOf(
        Appointment(
            id = "apt_101",
            doctorId = "doc_1",
            doctorName = "Dr. Rajesh Kumar",
            categoryName = "Cardiologist",
            patientName = "Alex Morgan",
            patientAge = 34,
            patientPhone = "+1 555-0192",
            issueDescription = "Experiencing chest tightness and mild shortness of breath during morning workouts.",
            date = "2026-09-03",
            timeSlot = "10:30 AM",
            fee = 800.0,
            status = AppointmentStatus.PENDING
        ),
        Appointment(
            id = "apt_102",
            doctorId = "doc_2",
            doctorName = "Dr. Sarah Jenkins",
            categoryName = "Orthopedic",
            patientName = "Sophia Hayes",
            patientAge = 28,
            patientPhone = "+1 555-0144",
            issueDescription = "Right knee swelling after tennis practice.",
            date = "2026-09-02",
            timeSlot = "03:00 PM",
            fee = 650.0,
            status = AppointmentStatus.ACCEPTED
        ),
        Appointment(
            id = "apt_103",
            doctorId = "doc_4",
            doctorName = "Dr. Michael Chang",
            categoryName = "General Physician",
            patientName = "David Beckman",
            patientAge = 45,
            patientPhone = "+1 555-0881",
            issueDescription = "High fever for 3 days accompanied by severe body ache.",
            date = "2026-09-01",
            timeSlot = "11:30 AM",
            fee = 400.0,
            status = AppointmentStatus.PENDING
        ),
        Appointment(
            id = "apt_104",
            doctorId = "doc_3",
            doctorName = "Dr. Emily Vance",
            categoryName = "Pediatrician",
            patientName = "Leo Watson (Child)",
            patientAge = 5,
            patientPhone = "+1 555-0322",
            issueDescription = "Routine 5-year child growth consultation and booster vaccination.",
            date = "2026-08-28",
            timeSlot = "02:30 PM",
            fee = 500.0,
            status = AppointmentStatus.COMPLETED
        )
    )

    val initialTestOrders = listOf(
        LabTestOrder(
            id = "ord_201",
            testId = "test_1",
            testName = "Complete Blood Count (CBC)",
            userName = "Alex Morgan",
            userPhone = "+1 555-0192",
            address = "742 Evergreen Terrace, Sector 4",
            date = "2026-09-02",
            timeSlot = "08:00 AM - 09:00 AM",
            totalAmount = 299.0,
            status = TestOrderStatus.PENDING_ACTION
        ),
        LabTestOrder(
            id = "ord_202",
            testId = "test_6",
            testName = "Full Body Wellness Checkup",
            userName = "Clara Oswald",
            userPhone = "+1 555-0711",
            address = "128 Baker Street, Suite 3B",
            date = "2026-09-01",
            timeSlot = "07:30 AM - 08:30 AM",
            totalAmount = 1499.0,
            status = TestOrderStatus.SAMPLE_COLLECTED
        ),
        LabTestOrder(
            id = "ord_203",
            testId = "test_2",
            testName = "MRI Brain & Spine",
            userName = "Robert Paulson",
            userPhone = "+1 555-0923",
            address = "55 Pine Valley Road",
            date = "2026-08-30",
            timeSlot = "02:00 PM - 03:00 PM",
            totalAmount = 4999.0,
            status = TestOrderStatus.REPORT_READY
        )
    )
}
