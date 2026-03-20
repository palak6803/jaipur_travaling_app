package com.jaipur.tourism.presentation.profile

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jaipur.tourism.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    onMyBookings: () -> Unit,
    onLogout: () -> Unit,
    onEmergencyClick: () -> Unit
) {
    var language by remember { mutableStateOf("English") }
    var isDarkMode by remember { mutableStateOf(false) }
    var notifications by remember { mutableStateOf(true) }
    var showLogoutDialog by remember { mutableStateOf(false) }

    if (showLogoutDialog) {
        AlertDialog(
            onDismissRequest = { showLogoutDialog = false },
            title = { Text("Logout", fontWeight = FontWeight.Bold) },
            text = { Text("Are you sure you want to logout?") },
            confirmButton = {
                Button(onClick = { showLogoutDialog = false; onLogout() }, colors = ButtonDefaults.buttonColors(containerColor = ErrorRed)) { Text("Logout") }
            },
            dismissButton = {
                OutlinedButton(onClick = { showLogoutDialog = false }) { Text("Cancel") }
            }
        )
    }

    Column(modifier = Modifier.fillMaxSize().background(CreamBackground).verticalScroll(rememberScrollState())) {
        // Profile header
        Box(
            modifier = Modifier.fillMaxWidth().height(220.dp)
                .background(Brush.linearGradient(colors = listOf(DeepRose, PinkPrimary, GoldAccent)))
        ) {
            Column(modifier = Modifier.align(Alignment.Center), horizontalAlignment = Alignment.CenterHorizontally) {
                // Avatar circle
                Box(
                    modifier = Modifier.size(90.dp).clip(CircleShape)
                        .background(SurfaceWhite.copy(0.3f)),
                    contentAlignment = Alignment.Center
                ) {
                    Text("👤", fontSize = 40.sp)
                }
                Spacer(Modifier.height(12.dp))
                Text("Aarav Singh", fontWeight = FontWeight.Bold, fontSize = 20.sp, color = SurfaceWhite)
                Text("aarav@example.com", fontSize = 14.sp, color = SurfaceWhite.copy(0.85f))
                Spacer(Modifier.height(6.dp))
                Box(modifier = Modifier.background(SurfaceWhite.copy(0.2f), RoundedCornerShape(50)).padding(horizontal = 12.dp, vertical = 4.dp)) {
                    Text("🇮🇳 Indian Traveller", fontSize = 12.sp, color = SurfaceWhite)
                }
            }
        }

        // Stats row
        Row(modifier = Modifier.fillMaxWidth().padding(16.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            listOf(Triple("2", "Bookings", "📋"), Triple("5", "Places\nVisited", "📍"), Triple("3", "Packages", "🎒")).forEach { (count, label, emoji) ->
                Card(modifier = Modifier.weight(1f), colors = CardDefaults.cardColors(containerColor = SurfaceWhite), shape = RoundedCornerShape(14.dp), elevation = CardDefaults.cardElevation(2.dp)) {
                    Column(modifier = Modifier.padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(emoji, fontSize = 20.sp)
                        Text(count, fontWeight = FontWeight.ExtraBold, fontSize = 22.sp, color = DeepRose)
                        Text(label, fontSize = 10.sp, color = TextMuted, textAlign = androidx.compose.ui.text.style.TextAlign.Center, lineHeight = 14.sp)
                    }
                }
            }
        }

        // Menu items
        Column(modifier = Modifier.padding(horizontal = 16.dp), verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Text("Account", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = TextMuted, modifier = Modifier.padding(vertical = 8.dp, horizontal = 4.dp))
            ProfileMenuItem(Icons.Default.BookOnline, "My Bookings", "Hotels & packages", color = InfoBlue, onClick = onMyBookings)
            ProfileMenuItem(Icons.Default.Favorite, "Saved Places", "Your bookmarked destinations", color = ErrorRed, onClick = {})
            ProfileMenuItem(Icons.Default.Person, "Edit Profile", "Name, nationality, language", color = PinkPrimary, onClick = {})

            Spacer(Modifier.height(8.dp))
            Text("Preferences", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = TextMuted, modifier = Modifier.padding(vertical = 8.dp, horizontal = 4.dp))

            // Language
            Card(colors = CardDefaults.cardColors(containerColor = SurfaceWhite), shape = RoundedCornerShape(14.dp), elevation = CardDefaults.cardElevation(1.dp)) {
                Row(modifier = Modifier.fillMaxWidth().padding(16.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(modifier = Modifier.size(40.dp).background(PinkLight, RoundedCornerShape(10.dp)), contentAlignment = Alignment.Center) { Icon(Icons.Default.Language, null, tint = PinkPrimary) }
                        Spacer(Modifier.width(12.dp))
                        Column { Text("Language", fontWeight = FontWeight.SemiBold); Text(language, fontSize = 12.sp, color = TextMuted) }
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        listOf("English", "हिंदी", "Français").forEach { lang ->
                            FilterChip(selected = language == lang, onClick = { language = lang }, label = { Text(lang, fontSize = 11.sp) }, colors = FilterChipDefaults.filterChipColors(selectedContainerColor = PinkPrimary, selectedLabelColor = Color.White))
                        }
                    }
                }
            }
            Spacer(Modifier.height(2.dp))

            // Notifications
            Card(colors = CardDefaults.cardColors(containerColor = SurfaceWhite), shape = RoundedCornerShape(14.dp), elevation = CardDefaults.cardElevation(1.dp)) {
                Row(modifier = Modifier.fillMaxWidth().padding(16.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(modifier = Modifier.size(40.dp).background(FoodBg, RoundedCornerShape(10.dp)), contentAlignment = Alignment.Center) { Icon(Icons.Default.Notifications, null, tint = FoodText) }
                        Spacer(Modifier.width(12.dp))
                        Column { Text("Notifications", fontWeight = FontWeight.SemiBold); Text("Booking reminders & updates", fontSize = 12.sp, color = TextMuted) }
                    }
                    Switch(checked = notifications, onCheckedChange = { notifications = it }, colors = SwitchDefaults.colors(checkedThumbColor = PinkPrimary, checkedTrackColor = PinkLight))
                }
            }
            Spacer(Modifier.height(8.dp))

            Text("Help & Safety", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = TextMuted, modifier = Modifier.padding(vertical = 8.dp, horizontal = 4.dp))
            ProfileMenuItem(Icons.Default.Emergency, "Emergency Contacts", "SOS and helpline numbers", color = ErrorRed, onClick = onEmergencyClick)
            ProfileMenuItem(Icons.Default.Info, "About App", "Version 1.0.0", color = InfoBlue, onClick = {})
            ProfileMenuItem(Icons.Default.Share, "Share App", "Recommend to friends", color = SuccessGreen, onClick = {})

            Spacer(Modifier.height(16.dp))
            Button(
                onClick = { showLogoutDialog = true },
                modifier = Modifier.fillMaxWidth().height(50.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(containerColor = ErrorRed)
            ) {
                Icon(Icons.Default.Logout, null); Spacer(Modifier.width(8.dp)); Text("Logout", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            }
            Spacer(Modifier.height(100.dp))
        }
    }
}

@Composable
fun ProfileMenuItem(icon: ImageVector, title: String, subtitle: String, color: Color, onClick: () -> Unit) {
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth().padding(bottom = 2.dp),
        shape = RoundedCornerShape(14.dp),
        elevation = CardDefaults.cardElevation(1.dp),
        colors = CardDefaults.cardColors(containerColor = SurfaceWhite)
    ) {
        Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(modifier = Modifier.size(40.dp).background(color.copy(0.12f), RoundedCornerShape(10.dp)), contentAlignment = Alignment.Center) { Icon(icon, null, tint = color, modifier = Modifier.size(20.dp)) }
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) { Text(title, fontWeight = FontWeight.SemiBold, fontSize = 14.sp); Text(subtitle, fontSize = 12.sp, color = TextMuted) }
            Icon(Icons.Default.ChevronRight, null, tint = TextLight)
        }
    }
}
