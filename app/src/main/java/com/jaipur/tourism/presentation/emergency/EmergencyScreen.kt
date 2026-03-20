package com.jaipur.tourism.presentation.emergency

import android.content.Intent
import android.net.Uri
import androidx.compose.animation.core.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jaipur.tourism.ui.theme.*

data class EmergencyContact(val id: Int, val name: String, val category: String, val phone: String, val description: String, val icon: String = "📞")

val EMERGENCY_DATA = listOf(
    EmergencyContact(1, "Police Control Room", "POLICE", "100", "Main emergency police number", "🚔"),
    EmergencyContact(2, "Tourist Police Helpline", "TOURIST", "1363", "Dedicated tourist helpline by Rajasthan Tourism", "🛡️"),
    EmergencyContact(3, "Ambulance", "MEDICAL", "108", "National ambulance emergency", "🚑"),
    EmergencyContact(4, "Fire Station", "FIRE", "101", "Fire emergency", "🚒"),
    EmergencyContact(5, "SMS Hospital Jaipur", "MEDICAL", "0141-2518888", "Sawai Man Singh Hospital — Rajasthan's largest hospital", "🏥"),
    EmergencyContact(6, "Fortis Jaipur", "MEDICAL", "0141-2547000", "Multi-speciality private hospital", "🏥"),
    EmergencyContact(7, "Rajasthan Tourism Office", "TOURIST", "0141-5110598", "Official tourism office on M.I. Road", "🗺️"),
    EmergencyContact(8, "US Embassy", "EMBASSY", "+91-11-2419-8000", "For American citizens — New Delhi", "🇺🇸"),
    EmergencyContact(9, "British High Commission", "EMBASSY", "+91-11-2419-2100", "For British nationals — New Delhi", "🇬🇧"),
    EmergencyContact(10, "Jaipur Metro", "TRANSPORT", "0141-2375252", "Metro routes and schedules", "🚇"),
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EmergencyScreen(onBack: () -> Unit) {
    val context = LocalContext.current

    fun callNumber(phone: String) {
        val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$phone"))
        context.startActivity(intent)
    }

    // SOS pulse animation
    val infiniteTransition = rememberInfiniteTransition(label = "sos")
    val sosScale by infiniteTransition.animateFloat(
        initialValue = 1f, targetValue = 1.08f,
        animationSpec = infiniteRepeatable(tween(1000, easing = EaseInOut), RepeatMode.Reverse),
        label = "sosScale"
    )

    val grouped = EMERGENCY_DATA.groupBy { it.category }

    Column(modifier = Modifier.fillMaxSize().background(CreamBackground)) {
        TopAppBar(title = { Text("Emergency & Safety") }, navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, null) } })

        LazyColumn(contentPadding = PaddingValues(16.dp)) {
            // SOS Button Section
            item {
                Card(
                    modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF5F5)),
                    shape = RoundedCornerShape(20.dp)
                ) {
                    Column(modifier = Modifier.padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("In an emergency, tap SOS", fontSize = 14.sp, color = TextMuted, fontWeight = FontWeight.Medium)
                        Spacer(Modifier.height(16.dp))
                        Button(
                            onClick = { callNumber("112") },
                            modifier = Modifier.size(130.dp).scale(sosScale),
                            shape = CircleShape,
                            colors = ButtonDefaults.buttonColors(containerColor = ErrorRed),
                            elevation = ButtonDefaults.buttonElevation(defaultElevation = 8.dp)
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text("🆘", fontSize = 28.sp)
                                Text("SOS", fontWeight = FontWeight.ExtraBold, fontSize = 22.sp, color = Color.White, letterSpacing = 2.sp)
                            }
                        }
                        Spacer(Modifier.height(12.dp))
                        Text("Calls 112 — National Emergency", fontSize = 12.sp, color = TextMuted)
                    }
                }
            }

            // Quick dial
            item {
                Text("Quick Dial", fontWeight = FontWeight.Bold, fontSize = 15.sp, modifier = Modifier.padding(bottom = 10.dp))
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    listOf(
                        Triple("🚔", "Police", "100"),
                        Triple("🚑", "Ambulance", "108"),
                        Triple("🛡️", "Tourist", "1363")
                    ).forEach { (emoji, label, number) ->
                        Card(
                            onClick = { callNumber(number) },
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(14.dp),
                            elevation = CardDefaults.cardElevation(2.dp),
                            colors = CardDefaults.cardColors(containerColor = SurfaceWhite)
                        ) {
                            Column(modifier = Modifier.padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(emoji, fontSize = 28.sp)
                                Text(number, fontWeight = FontWeight.ExtraBold, color = ErrorRed, fontSize = 18.sp)
                                Text(label, fontSize = 11.sp, color = TextMuted)
                            }
                        }
                    }
                }
                Spacer(Modifier.height(16.dp))
            }

            // Grouped contacts
            grouped.forEach { (category, contacts) ->
                val (icon, color, bg) = when (category) {
                    "POLICE" -> Triple("🚔", InfoBlue, Color(0xFFE3F2FD))
                    "MEDICAL" -> Triple("🏥", ErrorRed, Color(0xFFFFEBEE))
                    "FIRE" -> Triple("🚒", WarningOrange, Color(0xFFFFF3E0))
                    "TOURIST" -> Triple("🛡️", Color(0xFF4A148C), Color(0xFFF3E5F5))
                    "EMBASSY" -> Triple("🌐", SuccessGreen, NatureBg)
                    "TRANSPORT" -> Triple("🚌", Color(0xFF004D40), Color(0xFFE0F2F1))
                    else -> Triple("📞", TextMuted, CreamDark)
                }
                item {
                    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(vertical = 8.dp)) {
                        Text(icon, fontSize = 16.sp)
                        Spacer(Modifier.width(6.dp))
                        Text(category, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = color)
                    }
                }
                items(contacts) { contact ->
                    Card(
                        onClick = { callNumber(contact.phone) },
                        modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp),
                        shape = RoundedCornerShape(12.dp),
                        elevation = CardDefaults.cardElevation(1.dp),
                        colors = CardDefaults.cardColors(containerColor = SurfaceWhite)
                    ) {
                        Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                            Box(modifier = Modifier.size(44.dp).background(bg, RoundedCornerShape(12.dp)), contentAlignment = Alignment.Center) {
                                Text(contact.icon, fontSize = 20.sp)
                            }
                            Spacer(Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(contact.name, fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
                                Text(contact.description, fontSize = 11.sp, color = TextMuted, lineHeight = 16.sp)
                            }
                            Spacer(Modifier.width(8.dp))
                            OutlinedButton(
                                onClick = { callNumber(contact.phone) },
                                contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                                modifier = Modifier.height(34.dp),
                                border = BorderStroke(1.dp, color)
                            ) { Text("📞 ${contact.phone}", fontSize = 11.sp, fontWeight = FontWeight.SemiBold, color = color) }
                        }
                    }
                }
            }

            // Safety tips
            item {
                Spacer(Modifier.height(8.dp))
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.Transparent)
                ) {
                    Box(modifier = Modifier.background(Brush.linearGradient(listOf(DeepRose, PinkPrimary))).padding(20.dp)) {
                        Column {
                            Text("🔐 Safety Tips for Jaipur", fontWeight = FontWeight.Bold, color = Color.White, fontSize = 15.sp)
                            Spacer(Modifier.height(10.dp))
                            listOf(
                                "Keep a copy of your passport separate from the original",
                                "Use prepaid auto-rickshaws from official stands",
                                "Bargain firmly but politely — it's part of the culture",
                                "Stay hydrated — carry water especially in summer",
                                "Register at your embassy for long-period visits"
                            ).forEach { tip ->
                                Row(modifier = Modifier.padding(vertical = 3.dp)) {
                                    Text("• ", color = Color.White.copy(0.8f), fontSize = 13.sp)
                                    Text(tip, color = Color.White.copy(0.9f), fontSize = 13.sp, lineHeight = 20.sp)
                                }
                            }
                        }
                    }
                }
                Spacer(Modifier.height(20.dp))
            }
        }
    }
}
