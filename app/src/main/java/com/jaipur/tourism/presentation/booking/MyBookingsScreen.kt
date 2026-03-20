package com.jaipur.tourism.presentation.booking

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.jaipur.tourism.presentation.hotel.MOCK_HOTELS
import com.jaipur.tourism.presentation.packages.MOCK_PACKAGES
import com.jaipur.tourism.ui.theme.*

data class MockHotelBooking(val id: Int, val hotelId: Int, val roomType: String, val checkIn: String, val checkOut: String, val guests: Int, val total: Double, val status: String)
data class MockPkgBooking(val id: Int, val pkgId: Int, val travelDate: String, val travelers: Int, val total: Double, val status: String)

val MOCK_HOTEL_BOOKINGS_LIST = listOf(
    MockHotelBooking(1, 1, "SUITE", "2026-04-10", "2026-04-12", 2, 90000.0, "CONFIRMED"),
    MockHotelBooking(2, 3, "STANDARD", "2026-03-25", "2026-03-26", 1, 1500.0, "COMPLETED"),
)
val MOCK_PKG_BOOKINGS_LIST = listOf(
    MockPkgBooking(1, 1, "2026-04-08", 3, 7500.0, "CONFIRMED"),
    MockPkgBooking(2, 4, "2026-03-20", 2, 1800.0, "COMPLETED"),
)

fun statusColor(status: String) = when (status) {
    "CONFIRMED" -> SuccessGreen
    "PENDING" -> WarningOrange
    "CANCELLED" -> ErrorRed
    "COMPLETED" -> InfoBlue
    else -> TextMuted
}
fun statusBg(status: String) = when (status) {
    "CONFIRMED" -> Color(0xFFE8F5E9)
    "PENDING" -> Color(0xFFFFF8E1)
    "CANCELLED" -> Color(0xFFFFEBEE)
    "COMPLETED" -> Color(0xFFE3F2FD)
    else -> CreamDark
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyBookingsScreen(onBack: () -> Unit) {
    var tab by remember { mutableStateOf(0) }
    val tabs = listOf("🏨 Hotels", "🎒 Packages")

    Column(modifier = Modifier.fillMaxSize().background(CreamBackground)) {
        TopAppBar(title = { Text("📋 My Bookings") }, navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, null) } })

        TabRow(selectedTabIndex = tab, containerColor = SurfaceWhite) {
            tabs.forEachIndexed { i, label ->
                Tab(selected = tab == i, onClick = { tab = i }) {
                    Text(label, modifier = Modifier.padding(12.dp), fontWeight = if (tab == i) FontWeight.Bold else FontWeight.Normal)
                }
            }
        }

        LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            if (tab == 0) {
                if (MOCK_HOTEL_BOOKINGS_LIST.isEmpty()) {
                    item { EmptyBookingsCard("No hotel bookings yet") }
                } else {
                    items(MOCK_HOTEL_BOOKINGS_LIST) { booking ->
                        val hotel = MOCK_HOTELS.find { it.id == booking.hotelId }
                        Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp), elevation = CardDefaults.cardElevation(2.dp), colors = CardDefaults.cardColors(containerColor = SurfaceWhite)) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    AsyncImage(model = hotel?.thumbnail, contentDescription = null, contentScale = ContentScale.Crop, modifier = Modifier.size(70.dp, 60.dp).background(PinkLight, RoundedCornerShape(10.dp)))
                                    Spacer(Modifier.width(12.dp))
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(hotel?.name ?: "Hotel", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                                        Text("🛏️ ${booking.roomType}  ·  👤 ${booking.guests}", color = TextMuted, fontSize = 12.sp)
                                        Box(modifier = Modifier.background(statusBg(booking.status), RoundedCornerShape(50)).padding(horizontal = 8.dp, vertical = 2.dp)) {
                                            Text(booking.status, fontSize = 10.sp, fontWeight = FontWeight.Bold, color = statusColor(booking.status))
                                        }
                                    }
                                }
                                Spacer(Modifier.height(10.dp))
                                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                    DateTile("Check-in", booking.checkIn)
                                    Text("→", fontSize = 18.sp, color = PinkPrimary, modifier = Modifier.align(Alignment.CenterVertically))
                                    DateTile("Check-out", booking.checkOut)
                                }
                                Spacer(Modifier.height(10.dp))
                                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                                    Text("₹${booking.total.toInt()}", fontWeight = FontWeight.ExtraBold, fontSize = 18.sp, color = DeepRose)
                                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                        OutlinedButton(onClick = {}, contentPadding = PaddingValues(horizontal = 10.dp, vertical = 0.dp), modifier = Modifier.height(32.dp)) { Text("🎫 E-Ticket", fontSize = 12.sp) }
                                        if (booking.status == "CONFIRMED") OutlinedButton(onClick = {}, contentPadding = PaddingValues(horizontal = 10.dp, vertical = 0.dp), modifier = Modifier.height(32.dp), border = BorderStroke(1.dp, ErrorRed)) { Text("Cancel", fontSize = 12.sp, color = ErrorRed) }
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                if (MOCK_PKG_BOOKINGS_LIST.isEmpty()) {
                    item { EmptyBookingsCard("No package bookings yet") }
                } else {
                    items(MOCK_PKG_BOOKINGS_LIST) { booking ->
                        val pkg = MOCK_PACKAGES.find { it.id == booking.pkgId }
                        Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp), elevation = CardDefaults.cardElevation(2.dp), colors = CardDefaults.cardColors(containerColor = SurfaceWhite)) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    AsyncImage(model = pkg?.thumbnail, contentDescription = null, contentScale = ContentScale.Crop, modifier = Modifier.size(70.dp, 60.dp).background(PinkLight, RoundedCornerShape(10.dp)))
                                    Spacer(Modifier.width(12.dp))
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(pkg?.name ?: "Package", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                                        Text("🗓 ${booking.travelDate}  ·  👥 ${booking.travelers}", color = TextMuted, fontSize = 12.sp)
                                        Box(modifier = Modifier.background(statusBg(booking.status), RoundedCornerShape(50)).padding(horizontal = 8.dp, vertical = 2.dp)) {
                                            Text(booking.status, fontSize = 10.sp, fontWeight = FontWeight.Bold, color = statusColor(booking.status))
                                        }
                                    }
                                }
                                Spacer(Modifier.height(10.dp))
                                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                                    Text("₹${booking.total.toInt()}", fontWeight = FontWeight.ExtraBold, fontSize = 18.sp, color = DeepRose)
                                    OutlinedButton(onClick = {}, contentPadding = PaddingValues(horizontal = 10.dp, vertical = 0.dp), modifier = Modifier.height(32.dp)) { Text("🎫 E-Ticket", fontSize = 12.sp) }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun DateTile(label: String, date: String) {
    Card(colors = CardDefaults.cardColors(containerColor = CreamDark), shape = RoundedCornerShape(10.dp)) {
        Column(modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text(label, fontSize = 10.sp, color = TextMuted)
            Text(date, fontWeight = FontWeight.Bold, fontSize = 13.sp)
        }
    }
}

@Composable
fun EmptyBookingsCard(message: String) {
    Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = SurfaceWhite), shape = RoundedCornerShape(16.dp)) {
        Column(modifier = Modifier.padding(32.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text("📋", fontSize = 40.sp)
            Spacer(Modifier.height(8.dp))
            Text(message, color = TextMuted, fontSize = 15.sp, fontWeight = FontWeight.Medium)
        }
    }
}
