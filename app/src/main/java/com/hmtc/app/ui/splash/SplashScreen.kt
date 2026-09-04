package com.hmtc.app.ui.splash

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandHorizontally
import androidx.compose.animation.fadeIn
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AdminPanelSettings
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.HealthAndSafety
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.MedicalServices
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.hmtc.app.model.Doctor
import com.hmtc.app.model.UserAccount
import com.hmtc.app.model.UserRole
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(
    registeredDoctors: List<Doctor>,
    onLoginSuccess: (UserAccount) -> Unit
) {
    val logoScale = remember { Animatable(0.5f) }
    val pulseScale = remember { Animatable(1.0f) }

    var showHealth by remember { mutableStateOf(false) }
    var showMedicine by remember { mutableStateOf(false) }
    var showTest by remember { mutableStateOf(false) }
    var showCare by remember { mutableStateOf(false) }
    var showLoginForm by remember { mutableStateOf(false) }

    // Login vs Register state
    var selectedAuthTab by remember { mutableIntStateOf(0) } // 0 = Login, 1 = Register

    // Form inputs
    var emailInput by remember { mutableStateOf("") }
    var passwordInput by remember { mutableStateOf("") }
    var nameInput by remember { mutableStateOf("") }
    var phoneInput by remember { mutableStateOf("") }

    var isPasswordVisible by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    // Live domain detection badge logic
    val lowerEmail = emailInput.trim().lowercase()
    val detectedRole = when {
        lowerEmail.contains("@hmtcadmin.com") -> UserRole.ADMIN
        lowerEmail.contains("@hmtcdoctor.com") -> UserRole.DOCTOR
        else -> UserRole.USER
    }

    LaunchedEffect(Unit) {
        logoScale.animateTo(1.1f, animationSpec = tween(600, easing = FastOutSlowInEasing))
        logoScale.animateTo(1.0f, animationSpec = tween(300))

        delay(300)
        showHealth = true
        delay(250)
        showMedicine = true
        delay(250)
        showTest = true
        delay(250)
        showCare = true

        delay(400)
        showLoginForm = true

        pulseScale.animateTo(
            targetValue = 1.08f,
            animationSpec = infiniteRepeatable(
                animation = tween(1000, easing = FastOutSlowInEasing),
                repeatMode = RepeatMode.Reverse
            )
        )
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF0D47A1),
                        Color(0xFF1565C0),
                        Color(0xFF00897B)
                    )
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(vertical = 32.dp, horizontal = 20.dp)
        ) {
            // Animated Pulsing Healthcare Logo Badge
            Surface(
                shape = CircleShape,
                color = Color.White.copy(alpha = 0.15f),
                modifier = Modifier
                    .size(96.dp)
                    .scale(logoScale.value * pulseScale.value)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Surface(
                        shape = CircleShape,
                        color = Color.White,
                        modifier = Modifier.size(68.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Filled.HealthAndSafety,
                                contentDescription = "HMTC Logo",
                                tint = Color(0xFF0D47A1),
                                modifier = Modifier.size(42.dp)
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Main App Acronym
            Text(
                text = "hmtc",
                style = MaterialTheme.typography.headlineLarge.copy(
                    fontSize = 44.sp,
                    letterSpacing = 2.sp
                ),
                color = Color.White,
                fontWeight = FontWeight.ExtraBold
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Meaning Expansion Container
            Surface(
                color = Color.White.copy(alpha = 0.12f),
                shape = RoundedCornerShape(20.dp),
                modifier = Modifier.padding(horizontal = 8.dp)
            ) {
                Row(
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                ) {
                    AnimatedVisibility(visible = showHealth, enter = fadeIn() + expandHorizontally()) {
                        Text("Health", color = Color(0xFF80D8FF), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    }
                    if (showMedicine) Text(" • ", color = Color.White.copy(0.7f), fontWeight = FontWeight.Bold)
                    AnimatedVisibility(visible = showMedicine, enter = fadeIn() + expandHorizontally()) {
                        Text("Medicine", color = Color(0xFFA7FFEB), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    }
                    if (showTest) Text(" • ", color = Color.White.copy(0.7f), fontWeight = FontWeight.Bold)
                    AnimatedVisibility(visible = showTest, enter = fadeIn() + expandHorizontally()) {
                        Text("Test", color = Color(0xFFFFD180), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    }
                    if (showCare) Text(" • ", color = Color.White.copy(0.7f), fontWeight = FontWeight.Bold)
                    AnimatedVisibility(visible = showCare, enter = fadeIn() + expandHorizontally()) {
                        Text("Care", color = Color(0xFFFF80AB), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    }
                }
            }

            Spacer(modifier = Modifier.height(28.dp))

            if (!showLoginForm) {
                LinearProgressIndicator(
                    color = Color.White,
                    trackColor = Color.White.copy(alpha = 0.2f),
                    modifier = Modifier
                        .width(140.dp)
                        .height(4.dp)
                )
            }

            AnimatedVisibility(
                visible = showLoginForm,
                enter = fadeIn()
            ) {
                Card(
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Text(
                            text = "Enter Experience",
                            style = MaterialTheme.typography.titleLarge,
                            color = Color(0xFF0D47A1),
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.fillMaxWidth()
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        // Auth Toggle Tabs (Login vs Register)
                        PrimaryTabRow(
                            selectedTabIndex = selectedAuthTab,
                            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(12.dp))
                        ) {
                            Tab(
                                selected = selectedAuthTab == 0,
                                onClick = {
                                    selectedAuthTab = 0
                                    errorMessage = null
                                },
                                text = { Text("Login", fontWeight = FontWeight.Bold) }
                            )
                            Tab(
                                selected = selectedAuthTab == 1,
                                onClick = {
                                    selectedAuthTab = 1
                                    errorMessage = null
                                },
                                text = { Text("Register", fontWeight = FontWeight.Bold) }
                            )
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        if (selectedAuthTab == 1) {
                            // Register Extra Fields
                            OutlinedTextField(
                                value = nameInput,
                                onValueChange = { nameInput = it },
                                label = { Text("Full Name") },
                                leadingIcon = { Icon(Icons.Filled.Person, contentDescription = null) },
                                singleLine = true,
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.fillMaxWidth()
                            )

                            Spacer(modifier = Modifier.height(10.dp))

                            OutlinedTextField(
                                value = phoneInput,
                                onValueChange = { phoneInput = it },
                                label = { Text("Phone Number") },
                                leadingIcon = { Icon(Icons.Filled.Phone, contentDescription = null) },
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                                singleLine = true,
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.fillMaxWidth()
                            )

                            Spacer(modifier = Modifier.height(10.dp))
                        }

                        // Email Field
                        OutlinedTextField(
                            value = emailInput,
                            onValueChange = {
                                emailInput = it
                                errorMessage = null
                            },
                            label = { Text("Email Address") },
                            placeholder = { Text("user@gmail.com, doctor@hmtcdoctor.com, admin@hmtcadmin.com") },
                            leadingIcon = { Icon(Icons.Filled.Email, contentDescription = null) },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                            singleLine = true,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth()
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        // Dynamic Portal Role Detection Badge
                        if (emailInput.isNotBlank()) {
                            Surface(
                                color = when (detectedRole) {
                                    UserRole.ADMIN -> Color(0xFFFFF3E0)
                                    UserRole.DOCTOR -> Color(0xFFE8F5E9)
                                    UserRole.USER -> Color(0xFFE3F2FD)
                                },
                                shape = RoundedCornerShape(8.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                ) {
                                    Icon(
                                        imageVector = when (detectedRole) {
                                            UserRole.ADMIN -> Icons.Filled.AdminPanelSettings
                                            UserRole.DOCTOR -> Icons.Filled.MedicalServices
                                            UserRole.USER -> Icons.Filled.Person
                                        },
                                        contentDescription = null,
                                        tint = when (detectedRole) {
                                            UserRole.ADMIN -> Color(0xFFE65100)
                                            UserRole.DOCTOR -> Color(0xFF2E7D32)
                                            UserRole.USER -> Color(0xFF1565C0)
                                        },
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = when (detectedRole) {
                                            UserRole.ADMIN -> "Validated Access: ADMIN Portal (@hmtcadmin.com)"
                                            UserRole.DOCTOR -> "Validated Access: DOCTOR Portal (@hmtcdoctor.com)"
                                            UserRole.USER -> "Standard Access: PATIENT Portal"
                                        },
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = when (detectedRole) {
                                            UserRole.ADMIN -> Color(0xFFE65100)
                                            UserRole.DOCTOR -> Color(0xFF2E7D32)
                                            UserRole.USER -> Color(0xFF1565C0)
                                        }
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        // Password Field
                        OutlinedTextField(
                            value = passwordInput,
                            onValueChange = {
                                passwordInput = it
                                errorMessage = null
                            },
                            label = { Text("Password") },
                            leadingIcon = { Icon(Icons.Filled.Lock, contentDescription = null) },
                            trailingIcon = {
                                IconButton(onClick = { isPasswordVisible = !isPasswordVisible }) {
                                    Icon(
                                        imageVector = if (isPasswordVisible) Icons.Filled.Visibility else Icons.Filled.VisibilityOff,
                                        contentDescription = "Toggle Password"
                                    )
                                }
                            },
                            visualTransformation = if (isPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                            singleLine = true,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth()
                        )

                        errorMessage?.let { err ->
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = err,
                                color = MaterialTheme.colorScheme.error,
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = FontWeight.SemiBold
                            )
                        }

                        Spacer(modifier = Modifier.height(18.dp))

                        // Submit Button
                        Button(
                            onClick = {
                                val trimmedEmail = emailInput.trim()
                                if (trimmedEmail.isBlank() || !trimmedEmail.contains("@")) {
                                    errorMessage = "Please enter a valid email address."
                                    return@Button
                                }
                                if (passwordInput.length < 3) {
                                    errorMessage = "Password must be at least 3 characters."
                                    return@Button
                                }

                                if (selectedAuthTab == 1 && nameInput.isBlank()) {
                                    errorMessage = "Please enter your full name to register."
                                    return@Button
                                }

                                // Role Validation Logic
                                val finalRole = when {
                                    trimmedEmail.contains("@hmtcadmin.com", ignoreCase = true) -> UserRole.ADMIN
                                    trimmedEmail.contains("@hmtcdoctor.com", ignoreCase = true) -> UserRole.DOCTOR
                                    else -> UserRole.USER
                                }

                                var matchedDoctorId: String? = null
                                if (finalRole == UserRole.DOCTOR) {
                                    // Match doctor by exact email or prefix
                                    val matchedDoc = registeredDoctors.find {
                                        it.email.equals(trimmedEmail, ignoreCase = true) ||
                                                trimmedEmail.startsWith(it.name.replace("Dr. ", "").replace(" ", ".").lowercase())
                                    } ?: registeredDoctors.firstOrNull()

                                    matchedDoctorId = matchedDoc?.id
                                }

                                val accountName = when {
                                    nameInput.isNotBlank() -> nameInput.trim()
                                    finalRole == UserRole.ADMIN -> "System Administrator"
                                    finalRole == UserRole.DOCTOR -> {
                                        registeredDoctors.find { it.id == matchedDoctorId }?.name ?: "Dr. Healthcare Specialist"
                                    }
                                    else -> "Alex Morgan"
                                }

                                onLoginSuccess(
                                    UserAccount(
                                        email = trimmedEmail,
                                        name = accountName,
                                        role = finalRole,
                                        doctorId = matchedDoctorId
                                    )
                                )
                            },
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0D47A1)),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp)
                        ) {
                            Text(
                                text = if (selectedAuthTab == 0) "Login to Portal" else "Register & Continue",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }
    }
}
