package com.jaipur.tourism.presentation.auth

import android.app.DatePickerDialog
import androidx.compose.animation.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.*
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.jaipur.tourism.ui.theme.*
import java.util.Calendar

// ═══════════════════════════════════════════════════
//  LOGIN SCREEN
// ═══════════════════════════════════════════════════
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginScreen(
    onLoginSuccess: () -> Unit,
    onNavigateToRegister: () -> Unit,
    onSkip: () -> Unit,
    viewModel: AuthViewModel = hiltViewModel()
) {
    val uiState by viewModel.loginState.collectAsState()
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }

    LaunchedEffect(uiState) {
        if (uiState is AuthUiState.Success) onLoginSuccess()
    }

    Column(
        modifier = Modifier.fillMaxSize().background(CreamBackground).verticalScroll(rememberScrollState())
    ) {
        // Hero image with Jaipur fort
        Box(modifier = Modifier.fillMaxWidth().height(240.dp)) {
            AsyncImage(
                model = "https://images.unsplash.com/photo-1477587458883-47145ed68b36?w=800",
                contentDescription = "Jaipur Fort",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            Box(modifier = Modifier.fillMaxSize().background(Brush.verticalGradient(
                colors = listOf(Color(0x99000000), Color(0x33000000), Color(0xBB8B1A3A)),
            )))
            Column(modifier = Modifier.align(Alignment.BottomStart).padding(20.dp)) {
                Text("🏰", fontSize = 36.sp)
                Text("Welcome Back", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = SurfaceWhite)
                Text("Sign in to continue exploring Jaipur", fontSize = 14.sp, color = SurfaceWhite.copy(alpha = 0.85f))
            }
        }

        // Form
        Column(modifier = Modifier.fillMaxWidth().padding(24.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Spacer(Modifier.height(4.dp))

            OutlinedTextField(
                value = email, onValueChange = { email = it }, label = { Text("Email") },
                leadingIcon = { Icon(Icons.Default.Email, null) },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                singleLine = true, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(14.dp)
            )

            OutlinedTextField(
                value = password, onValueChange = { password = it }, label = { Text("Password") },
                leadingIcon = { Icon(Icons.Default.Lock, null) },
                trailingIcon = { IconButton(onClick = { passwordVisible = !passwordVisible }) { Icon(if (passwordVisible) Icons.Default.VisibilityOff else Icons.Default.Visibility, null) } },
                visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                singleLine = true, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(14.dp)
            )

            AnimatedVisibility(visible = uiState is AuthUiState.Error) {
                Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer), shape = RoundedCornerShape(10.dp)) {
                    Text((uiState as? AuthUiState.Error)?.message ?: "", modifier = Modifier.padding(12.dp), color = MaterialTheme.colorScheme.onErrorContainer, fontSize = 13.sp)
                }
            }

            Button(
                onClick = { viewModel.login(email, password) },
                modifier = Modifier.fillMaxWidth().height(52.dp),
                enabled = email.isNotBlank() && password.isNotBlank() && uiState !is AuthUiState.Loading,
                shape = RoundedCornerShape(14.dp), colors = ButtonDefaults.buttonColors(containerColor = PinkPrimary)
            ) {
                if (uiState is AuthUiState.Loading) CircularProgressIndicator(color = SurfaceWhite, modifier = Modifier.size(22.dp))
                else Text("Sign In", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                HorizontalDivider(modifier = Modifier.weight(1f))
                Text("  or  ", color = TextMuted, fontSize = 12.sp)
                HorizontalDivider(modifier = Modifier.weight(1f))
            }

            // Enhanced guest mode button
            Button(
                onClick = onSkip,
                modifier = Modifier.fillMaxWidth().height(50.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(containerColor = GoldAccent)
            ) {
                Icon(Icons.Default.Explore, null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(8.dp))
                Text("Explore as Guest 🕌", fontWeight = FontWeight.Bold, fontSize = 15.sp, color = Color.White)
            }

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
                Text("Don't have an account? ", color = TextMuted, fontSize = 14.sp)
                Text("Register", color = PinkPrimary, fontWeight = FontWeight.Bold, fontSize = 14.sp,
                    modifier = Modifier.clickable { onNavigateToRegister() })
            }

            // Test credentials hint
            Card(colors = CardDefaults.cardColors(containerColor = NatureBg), shape = RoundedCornerShape(10.dp)) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text("🧪 Test Accounts:", fontWeight = FontWeight.Bold, fontSize = 11.sp, color = NatureText)
                    Text("palak@jaipur.com / password", fontSize = 11.sp, color = NatureText)
                    Text("test@test.com / password", fontSize = 11.sp, color = NatureText)
                }
            }
        }
    }
}

// ═══════════════════════════════════════════════════
//  ENHANCED REGISTER SCREEN (2-STEP STEPPER)
// ═══════════════════════════════════════════════════
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegisterScreen(
    onRegisterSuccess: () -> Unit,
    onNavigateToLogin: () -> Unit,
    viewModel: AuthViewModel = hiltViewModel()
) {
    val uiState by viewModel.registerState.collectAsState()
    var step by remember { mutableIntStateOf(1) }

    // Step 1 fields
    var fullName by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var dob by remember { mutableStateOf("") }

    // Step 2 fields
    var aadhaar by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }

    // Validation states
    val emailRegex = Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.(com|in|org|net)$")
    val nameError = if (fullName.isNotEmpty() && fullName.length < 2) "Name must be at least 2 characters" else null
    val emailError = if (email.isNotEmpty() && !emailRegex.matches(email)) "Invalid email format" else null
    val phoneError = when {
        phone.isEmpty() -> null
        phone.length != 10 -> "Phone must be exactly 10 digits"
        phone.startsWith("0") -> "Phone cannot start with 0"
        else -> null
    }

    // DOB validation (18+ years)
    val context = LocalContext.current
    val dobError = if (dob.isNotEmpty()) {
        try {
            val parts = dob.split("/")
            val cal = Calendar.getInstance()
            cal.set(parts[2].toInt(), parts[1].toInt() - 1, parts[0].toInt())
            val now = Calendar.getInstance()
            val age = now.get(Calendar.YEAR) - cal.get(Calendar.YEAR)
            if (age < 18) "Must be at least 18 years old" else null
        } catch (_: Exception) { "Invalid date" }
    } else null

    val aadhaarError = when {
        aadhaar.isEmpty() -> null
        aadhaar.length != 12 -> "Aadhaar must be exactly 12 digits"
        aadhaar.all { it == aadhaar[0] } -> "Invalid Aadhaar number"
        else -> null
    }
    val passwordError = when {
        password.isEmpty() -> null
        password.length < 8 -> "Password must be at least 8 characters"
        !password.any { it.isDigit() } -> "Password must contain at least 1 number"
        else -> null
    }
    val confirmError = if (confirmPassword.isNotEmpty() && confirmPassword != password) "Passwords do not match" else null

    val step1Valid = fullName.length >= 2 && emailRegex.matches(email) &&
            phone.length == 10 && !phone.startsWith("0") && dob.isNotEmpty() && dobError == null
    val step2Valid = aadhaar.length == 12 && !aadhaar.all { it == aadhaar[0] } &&
            password.length >= 8 && password.any { it.isDigit() } && password == confirmPassword

    LaunchedEffect(uiState) {
        if (uiState is AuthUiState.Success) onRegisterSuccess()
    }

    Column(modifier = Modifier.fillMaxSize().background(CreamBackground).verticalScroll(rememberScrollState())) {
        // Header
        Box(modifier = Modifier.fillMaxWidth().height(180.dp).background(Brush.linearGradient(listOf(DeepRose, PinkPrimary))),
            contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("Create Account", fontSize = 26.sp, fontWeight = FontWeight.Bold, color = SurfaceWhite)
                Text("Join the Pink City community", fontSize = 14.sp, color = SurfaceWhite.copy(0.85f))
            }
        }

        // Stepper indicator
        Row(modifier = Modifier.fillMaxWidth().padding(24.dp, 16.dp), horizontalArrangement = Arrangement.Center, verticalAlignment = Alignment.CenterVertically) {
            StepIndicator(number = 1, label = "Personal Info", active = step == 1, completed = step > 1)
            Box(modifier = Modifier.width(40.dp).height(2.dp).background(if (step > 1) PinkPrimary else CreamDark))
            StepIndicator(number = 2, label = "Security", active = step == 2, completed = false)
        }

        Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
            AnimatedVisibility(visible = step == 1, enter = slideInHorizontally { -it } + fadeIn(), exit = slideOutHorizontally { -it } + fadeOut()) {
                Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    // Full Name
                    OutlinedTextField(
                        value = fullName, onValueChange = { fullName = it }, label = { Text("Full Name *") },
                        leadingIcon = { Icon(Icons.Default.Person, null) }, singleLine = true,
                        modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(14.dp),
                        isError = nameError != null, supportingText = nameError?.let { { Text(it, color = ErrorRed, fontSize = 11.sp) } }
                    )
                    // Email
                    OutlinedTextField(
                        value = email, onValueChange = { email = it }, label = { Text("Email *") },
                        leadingIcon = { Icon(Icons.Default.Email, null) }, singleLine = true,
                        modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(14.dp),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                        isError = emailError != null, supportingText = emailError?.let { { Text(it, color = ErrorRed, fontSize = 11.sp) } }
                    )
                    // Phone
                    OutlinedTextField(
                        value = phone, onValueChange = { if (it.length <= 10 && it.all { c -> c.isDigit() }) phone = it },
                        label = { Text("Phone Number *") },
                        leadingIcon = { Icon(Icons.Default.Phone, null) }, prefix = { Text("+91 ") },
                        singleLine = true, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(14.dp),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        isError = phoneError != null, supportingText = phoneError?.let { { Text(it, color = ErrorRed, fontSize = 11.sp) } }
                    )
                    // DOB
                    OutlinedTextField(
                        value = dob, onValueChange = {}, label = { Text("Date of Birth *") },
                        leadingIcon = { Icon(Icons.Default.CalendarToday, null) }, readOnly = true,
                        singleLine = true, modifier = Modifier.fillMaxWidth().clickable {
                            val cal = Calendar.getInstance()
                            DatePickerDialog(context, { _, y, m, d -> dob = "$d/${m + 1}/$y" },
                                cal.get(Calendar.YEAR) - 20, cal.get(Calendar.MONTH), cal.get(Calendar.DAY_OF_MONTH)).show()
                        }, shape = RoundedCornerShape(14.dp), enabled = false,
                        isError = dobError != null, supportingText = dobError?.let { { Text(it, color = ErrorRed, fontSize = 11.sp) } }
                    )

                    Button(
                        onClick = { step = 2 }, modifier = Modifier.fillMaxWidth().height(52.dp),
                        enabled = step1Valid, shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = PinkPrimary)
                    ) { Text("Next →", fontWeight = FontWeight.Bold, fontSize = 16.sp) }
                }
            }

            AnimatedVisibility(visible = step == 2, enter = slideInHorizontally { it } + fadeIn(), exit = slideOutHorizontally { it } + fadeOut()) {
                Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    // Aadhaar
                    val aadhaarFormatted = aadhaar.chunked(4).joinToString("-")
                    OutlinedTextField(
                        value = aadhaarFormatted,
                        onValueChange = { raw -> val digits = raw.replace("-", "").filter { it.isDigit() }; if (digits.length <= 12) aadhaar = digits },
                        label = { Text("Aadhaar Card Number *") },
                        leadingIcon = { Icon(Icons.Default.CreditCard, null) }, singleLine = true,
                        modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(14.dp),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        isError = aadhaarError != null, supportingText = aadhaarError?.let { { Text(it, color = ErrorRed, fontSize = 11.sp) } }
                    )
                    // Password
                    OutlinedTextField(
                        value = password, onValueChange = { password = it }, label = { Text("Password *") },
                        leadingIcon = { Icon(Icons.Default.Lock, null) },
                        trailingIcon = { IconButton(onClick = { passwordVisible = !passwordVisible }) { Icon(if (passwordVisible) Icons.Default.VisibilityOff else Icons.Default.Visibility, null) } },
                        visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                        singleLine = true, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(14.dp),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                        isError = passwordError != null, supportingText = passwordError?.let { { Text(it, color = ErrorRed, fontSize = 11.sp) } }
                    )
                    // Confirm Password
                    OutlinedTextField(
                        value = confirmPassword, onValueChange = { confirmPassword = it }, label = { Text("Confirm Password *") },
                        leadingIcon = { Icon(Icons.Default.Lock, null) },
                        visualTransformation = PasswordVisualTransformation(),
                        singleLine = true, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(14.dp),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                        isError = confirmError != null, supportingText = confirmError?.let { { Text(it, color = ErrorRed, fontSize = 11.sp) } }
                    )

                    AnimatedVisibility(visible = uiState is AuthUiState.Error) {
                        Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer), shape = RoundedCornerShape(10.dp)) {
                            Text((uiState as? AuthUiState.Error)?.message ?: "", modifier = Modifier.padding(12.dp), color = MaterialTheme.colorScheme.onErrorContainer, fontSize = 13.sp)
                        }
                    }

                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        OutlinedButton(onClick = { step = 1 }, modifier = Modifier.weight(1f).height(52.dp),
                            shape = RoundedCornerShape(14.dp), border = BorderStroke(1.dp, PinkPrimary)) {
                            Text("← Back", color = PinkPrimary, fontWeight = FontWeight.SemiBold)
                        }
                        Button(
                            onClick = { viewModel.register(email, fullName, password) },
                            modifier = Modifier.weight(2f).height(52.dp), enabled = step2Valid && uiState !is AuthUiState.Loading,
                            shape = RoundedCornerShape(14.dp), colors = ButtonDefaults.buttonColors(containerColor = PinkPrimary)
                        ) {
                            if (uiState is AuthUiState.Loading) CircularProgressIndicator(color = SurfaceWhite, modifier = Modifier.size(22.dp))
                            else Text("Create Account ✨", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                        }
                    }
                }
            }

            Spacer(Modifier.height(8.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
                Text("Already have an account? ", color = TextMuted, fontSize = 14.sp)
                Text("Sign In", color = PinkPrimary, fontWeight = FontWeight.Bold, fontSize = 14.sp, modifier = Modifier.clickable { onNavigateToLogin() })
            }
            Spacer(Modifier.height(40.dp))
        }
    }
}

@Composable
private fun StepIndicator(number: Int, label: String, active: Boolean, completed: Boolean) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier.size(36.dp).clip(CircleShape)
                .background(when { completed -> SuccessGreen; active -> PinkPrimary; else -> CreamDark }),
            contentAlignment = Alignment.Center
        ) {
            if (completed) Icon(Icons.Default.Check, null, tint = Color.White, modifier = Modifier.size(18.dp))
            else Text("$number", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = if (active) Color.White else TextMuted)
        }
        Spacer(Modifier.height(4.dp))
        Text(label, fontSize = 10.sp, fontWeight = if (active) FontWeight.Bold else FontWeight.Normal,
            color = if (active) PinkPrimary else TextMuted)
    }
}
