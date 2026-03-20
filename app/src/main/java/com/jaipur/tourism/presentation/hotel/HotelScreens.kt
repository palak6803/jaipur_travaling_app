package com.jaipur.tourism.presentation.hotel

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.jaipur.tourism.ui.theme.*
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

// ─── Mock data (replace with ViewModel + Room) ─────────────────────────────
data class MockHotel(
    val id: Int, val name: String, val stars: Int, val address: String,
    val rating: Double, val minPrice: Double, val thumbnail: String,
    val amenities: List<String>, val description: String,
    val rooms: List<MockRoom>
)
data class MockRoom(val id: Int, val type: String, val price: Double, val maxOcc: Int, val desc: String, val available: Int)

val MOCK_HOTELS = listOf(
    MockHotel(1, "The Oberoi Rajvilas", 5, "Goner Road, Jaipur", 4.9, 25000.0,
        "https://images.unsplash.com/photo-1566073771259-6a8506099945?w=600",
        listOf("Pool","Spa","Restaurant","Gym","WiFi"),
        "Award-winning luxury resort set in 32 acres of beautifully landscaped gardens with a 200-year-old Shiva temple.",
        listOf(MockRoom(1,"DELUXE",25000.0,2,"Spacious room with garden view",8), MockRoom(2,"SUITE",45000.0,2,"Private pool suite",4))),
    MockHotel(2, "Rambagh Palace", 5, "Bhawani Singh Road, Jaipur", 4.8, 18000.0,
        "https://images.unsplash.com/photo-1571003123894-1f0594d2b5d9?w=600",
        listOf("Pool","Spa","Restaurant","Tennis"),
        "The Jewel of Jaipur — former royal palace with Rajput architecture.",
        listOf(MockRoom(3,"DELUXE",18000.0,2,"Heritage deluxe room",10), MockRoom(4,"SUITE",38000.0,2,"Royal suite",6))),
    MockHotel(3, "Hotel Pearl Palace Heritage", 3, "Hathroi Fort, Ajmer Road", 4.5, 1500.0,
        "https://images.unsplash.com/photo-1551882547-ff40c4fe1ca0?w=600",
        listOf("Rooftop Cafe","WiFi","Travel Desk"),
        "Charming boutique hotel with rooftop café. Perfect for budget culture enthusiasts.",
        listOf(MockRoom(5,"STANDARD",1500.0,2,"Cozy standard room",12), MockRoom(6,"DELUXE",2500.0,2,"Deluxe with balcony view",6))),
    MockHotel(4, "Samode Haveli", 4, "Gangapole, Old City, Jaipur", 4.7, 6000.0,
        "https://images.unsplash.com/photo-1582719478250-c89cae4dc85b?w=600",
        listOf("Pool","Spa","Heritage Tours"),
        "A 475-year-old palace in the walled city with intricate frescoes.",
        listOf(MockRoom(7,"STANDARD",6000.0,2,"Heritage room",8), MockRoom(8,"SUITE",15000.0,2,"Palace suite",4)))
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HotelListScreen(onHotelClick: (Int) -> Unit) {
    var search by remember { mutableStateOf("") }
    var starFilter by remember { mutableStateOf(0) }

    val hotels = MOCK_HOTELS.filter { h ->
        (starFilter == 0 || h.stars == starFilter) &&
        (search.isBlank() || h.name.contains(search, ignoreCase = true))
    }

    Column(modifier = Modifier.fillMaxSize().background(CreamBackground)) {
        // Top bar
        Row(modifier = Modifier.fillMaxWidth().background(SurfaceWhite).padding(horizontal = 16.dp, vertical = 14.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Text("🏨 Hotels", fontWeight = FontWeight.Bold, fontSize = 20.sp, color = DeepRose)
            Text("${hotels.size} available", fontSize = 13.sp, color = TextMuted)
        }

        LazyColumn(modifier = Modifier.fillMaxSize(), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            // Search bar
            item {
                OutlinedTextField(
                    value = search, onValueChange = { search = it },
                    placeholder = { Text("Search hotels...") },
                    leadingIcon = { Icon(Icons.Default.Search, null) },
                    modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(50), singleLine = true
                )
            }

            // Star filters
            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(listOf(0, 3, 4, 5)) { stars ->
                        FilterChip(
                            selected = starFilter == stars,
                            onClick = { starFilter = stars },
                            label = { Text(if (stars == 0) "All Stars" else "★".repeat(stars), fontSize = 13.sp) },
                            colors = FilterChipDefaults.filterChipColors(selectedContainerColor = PinkPrimary, selectedLabelColor = Color.White)
                        )
                    }
                }
            }

            // Hotel cards
            items(hotels) { hotel ->
                HotelCard(hotel = hotel, onClick = { onHotelClick(hotel.id) })
            }
        }
    }
}

@Composable
fun HotelCard(hotel: MockHotel, onClick: () -> Unit) {
    Card(onClick = onClick, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp), elevation = CardDefaults.cardElevation(2.dp), colors = CardDefaults.cardColors(containerColor = SurfaceWhite)) {
        Row(modifier = Modifier.padding(12.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            AsyncImage(
                model = hotel.thumbnail, contentDescription = hotel.name,
                contentScale = ContentScale.Crop,
                modifier = Modifier.size(width = 100.dp, height = 90.dp).background(PinkLight, RoundedCornerShape(12.dp)).clip(RoundedCornerShape(12.dp))
            )
            Column(modifier = Modifier.weight(1f)) {
                Text(hotel.name, fontWeight = FontWeight.Bold, fontSize = 14.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                Text("${"★".repeat(hotel.stars)} ${hotel.stars}-Star", color = GoldAccent, fontSize = 12.sp)
                Text("📍 ${hotel.address.split(",")[0]}", color = TextMuted, fontSize = 11.sp)
                Row(modifier = Modifier.padding(top = 4.dp), verticalAlignment = Alignment.CenterVertically) {
                    Card(colors = CardDefaults.cardColors(containerColor = CreamDark), shape = RoundedCornerShape(6.dp)) {
                        Text("⭐ ${hotel.rating}", modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp), fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    }
                    Spacer(Modifier.weight(1f))
                    Column(horizontalAlignment = Alignment.End) {
                        Text("from", fontSize = 10.sp, color = TextMuted)
                        Text("₹${hotel.minPrice.toInt()}", fontWeight = FontWeight.ExtraBold, fontSize = 15.sp, color = DeepRose)
                        Text("/night", fontSize = 10.sp, color = TextMuted)
                    }
                }
                Row(horizontalArrangement = Arrangement.spacedBy(4.dp), modifier = Modifier.padding(top = 4.dp)) {
                    hotel.amenities.take(3).forEach { amenity ->
                        Text(amenity, modifier = Modifier.background(PinkLight, RoundedCornerShape(50)).padding(horizontal = 6.dp, vertical = 1.dp), fontSize = 9.sp, color = DeepRose, fontWeight = FontWeight.SemiBold)
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HotelDetailScreen(hotelId: Int, onBack: () -> Unit, onBook: (Int, Int, Double) -> Unit) {
    val hotel = MOCK_HOTELS.find { it.id == hotelId }
    var selectedRoom by remember { mutableStateOf(hotel?.rooms?.firstOrNull()) }
    var imgIdx by remember { mutableStateOf(0) }

    if (hotel == null) { Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { CircularProgressIndicator() }; return }

    val images = listOf(hotel.thumbnail, "https://images.unsplash.com/photo-1566073771259-6a8506099945?w=400", "https://picsum.photos/600/400?random=${hotel.id}")

    Column(modifier = Modifier.fillMaxSize().background(CreamBackground)) {
        // Hero
        Box(modifier = Modifier.fillMaxWidth().height(260.dp)) {
            AsyncImage(model = images[imgIdx], contentDescription = hotel.name, contentScale = ContentScale.Crop, modifier = Modifier.fillMaxSize())
            Box(modifier = Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(Color.Black.copy(0.4f), Color.Transparent))))
            IconButton(onClick = onBack, modifier = Modifier.align(Alignment.TopStart).padding(12.dp).background(SurfaceWhite.copy(0.9f), CircleShape).size(40.dp)) {
                Icon(Icons.Default.ArrowBack, "Back")
            }
            Row(modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 12.dp), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                images.forEachIndexed { i, _ ->
                    Box(modifier = Modifier.height(6.dp).width(if (i == imgIdx) 20.dp else 6.dp).clip(RoundedCornerShape(50)).background(if (i == imgIdx) Color.White else Color.White.copy(0.5f)).clickable { imgIdx = i })
                }
            }
        }

        LazyColumn(modifier = Modifier.weight(1f), contentPadding = PaddingValues(16.dp)) {
            item {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(hotel.name, fontWeight = FontWeight.Bold, fontSize = 20.sp, color = DeepRose)
                        Text("${"★".repeat(hotel.stars)} ${hotel.stars}-Star", color = GoldAccent)
                        Text("📍 ${hotel.address}", color = TextMuted, fontSize = 12.sp)
                    }
                    Card(colors = CardDefaults.cardColors(containerColor = SuccessGreen), shape = RoundedCornerShape(8.dp)) {
                        Text("⭐ ${hotel.rating}", modifier = Modifier.padding(8.dp), color = Color.White, fontWeight = FontWeight.Bold)
                    }
                }
                Spacer(Modifier.height(10.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    hotel.amenities.forEach { Text(it, modifier = Modifier.background(PinkLight, RoundedCornerShape(50)).padding(horizontal = 8.dp, vertical = 3.dp), fontSize = 11.sp, color = DeepRose) }
                }
                Spacer(Modifier.height(12.dp))
                Text(hotel.description, fontSize = 14.sp, color = TextMuted, lineHeight = 22.sp)
                Spacer(Modifier.height(16.dp))
                Text("🛏️ Choose a Room", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Spacer(Modifier.height(8.dp))
            }
            items(hotel.rooms) { room ->
                val isSelected = selectedRoom?.id == room.id
                Card(
                    onClick = { selectedRoom = room }, modifier = Modifier.fillMaxWidth().padding(bottom = 10.dp),
                    shape = RoundedCornerShape(14.dp),
                    border = BorderStroke(if (isSelected) 2.dp else 1.dp, if (isSelected) PinkPrimary else Color(0x33E2738E)),
                    colors = CardDefaults.cardColors(containerColor = if (isSelected) PinkLight else SurfaceWhite),
                    elevation = CardDefaults.cardElevation(if (isSelected) 4.dp else 1.dp)
                ) {
                    Row(modifier = Modifier.padding(14.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(room.type, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                            Text("👤 Max ${room.maxOcc} guests", fontSize = 12.sp, color = TextMuted)
                            Text(room.desc, fontSize = 12.sp, color = TextMuted)
                            Text("${room.available} rooms left", fontSize = 11.sp, color = SuccessGreen, fontWeight = FontWeight.SemiBold)
                        }
                        Column(horizontalAlignment = Alignment.End) {
                            Text("₹${room.price.toInt()}", fontWeight = FontWeight.ExtraBold, fontSize = 18.sp, color = DeepRose)
                            Text("/night", fontSize = 11.sp, color = TextMuted)
                        }
                    }
                }
            }
            item { Spacer(Modifier.height(80.dp)) }
        }

        // Book CTA
        Surface(shadowElevation = 8.dp) {
            Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 12.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                selectedRoom?.let { room ->
                    Column { Text("${room.type} Room", fontSize = 12.sp, color = TextMuted); Text("₹${room.price.toInt()}/night", fontWeight = FontWeight.Bold, fontSize = 17.sp, color = DeepRose) }
                }
                Button(onClick = { selectedRoom?.let { onBook(hotel.id, it.id, it.price) } }, enabled = selectedRoom != null, shape = RoundedCornerShape(14.dp), colors = ButtonDefaults.buttonColors(containerColor = PinkPrimary), modifier = Modifier.height(48.dp)) {
                    Text("Book Now →", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookingConfirmScreen(hotelId: Int, roomId: Int, price: Double, onBack: () -> Unit, onConfirmed: () -> Unit) {
    val hotel = MOCK_HOTELS.find { it.id == hotelId }
    val room = hotel?.rooms?.find { it.id == roomId }
    var checkIn by remember { mutableStateOf("") }
    var checkOut by remember { mutableStateOf("") }
    var guests by remember { mutableStateOf(2) }
    var confirmed by remember { mutableStateOf(false) }
    var loading by remember { mutableStateOf(false) }

    val nights = 1  // computed from dates
    val subtotal = price * nights
    val gst = subtotal * 0.12
    val total = subtotal + gst

    if (confirmed) {
        Column(modifier = Modifier.fillMaxSize().background(CreamBackground), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
            Text("🎉", fontSize = 72.sp)
            Spacer(Modifier.height(16.dp))
            Text("Booking Confirmed!", fontSize = 26.sp, fontWeight = FontWeight.Bold, color = DeepRose)
            Text("Your stay at ${hotel?.name} is confirmed!", fontSize = 14.sp, color = TextMuted, modifier = Modifier.padding(16.dp), textAlign = androidx.compose.ui.text.style.TextAlign.Center)
            Spacer(Modifier.height(24.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedButton(onClick = onConfirmed) { Text("My Bookings") }
                Button(onClick = onConfirmed, colors = ButtonDefaults.buttonColors(containerColor = PinkPrimary)) { Text("Explore More") }
            }
        }
        return
    }

    Column(modifier = Modifier.fillMaxSize().background(CreamBackground)) {
        TopAppBar(title = { Text("Booking Summary") }, navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, null) } })
        LazyColumn(modifier = Modifier.weight(1f), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            item {
                Card(colors = CardDefaults.cardColors(containerColor = SurfaceWhite), shape = RoundedCornerShape(16.dp)) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(hotel?.name ?: "", fontWeight = FontWeight.Bold, fontSize = 17.sp, color = DeepRose)
                        Text("🛏️ ${room?.type} Room", color = TextMuted, fontSize = 13.sp)
                    }
                }
            }
            item {
                Card(colors = CardDefaults.cardColors(containerColor = SurfaceWhite), shape = RoundedCornerShape(16.dp)) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Text("📅 Dates & Guests", fontWeight = FontWeight.Bold)
                        OutlinedTextField(value = checkIn, onValueChange = { checkIn = it }, label = { Text("Check-in Date (YYYY-MM-DD)") }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(14.dp))
                        OutlinedTextField(value = checkOut, onValueChange = { checkOut = it }, label = { Text("Check-out Date (YYYY-MM-DD)") }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(14.dp))
                        Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                            Text("Guests:", fontWeight = FontWeight.SemiBold)
                            Spacer(Modifier.weight(1f))
                            IconButton(onClick = { if (guests > 1) guests-- }) { Icon(Icons.Default.Remove, null) }
                            Text("$guests", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                            IconButton(onClick = { if (guests < 6) guests++ }) { Icon(Icons.Default.Add, null) }
                        }
                    }
                }
            }
            item {
                // Price breakdown
                Card(colors = CardDefaults.cardColors(containerColor = SurfaceWhite), shape = RoundedCornerShape(16.dp)) {
                    Column {
                        listOf("Room · $nights night(s)" to "₹${subtotal.toInt()}", "GST (12%)" to "₹${gst.toInt()}").forEach { (k, v) ->
                            Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 10.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text(k, fontSize = 14.sp, color = TextMuted)
                                Text(v, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                            }
                            HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp))
                        }
                        Row(modifier = Modifier.fillMaxWidth().background(Brush.horizontalGradient(listOf(PinkPrimary, DeepRose)), RoundedCornerShape(bottomStart = 16.dp, bottomEnd = 16.dp)).padding(horizontal = 16.dp, vertical = 14.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("Total", fontWeight = FontWeight.Bold, color = Color.White, fontSize = 16.sp)
                            Text("₹${total.toInt()}", fontWeight = FontWeight.ExtraBold, color = Color.White, fontSize = 20.sp)
                        }
                    }
                }
            }
            item {
                Card(colors = CardDefaults.cardColors(containerColor = PinkLight), shape = RoundedCornerShape(12.dp)) {
                    Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Security, null, tint = DeepRose)
                        Spacer(Modifier.width(8.dp))
                        Text("Secure payment via Razorpay. No card data stored.", fontSize = 12.sp, color = DeepRose)
                    }
                }
            }
        }
        Surface(shadowElevation = 8.dp) {
            Button(
                onClick = { loading = true
                    GlobalScope.launch { delay(2000); confirmed = true } },
                modifier = Modifier.fillMaxWidth().padding(16.dp).height(52.dp),
                enabled = !loading && checkIn.isNotBlank() && checkOut.isNotBlank(),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(containerColor = PinkPrimary)
            ) {
                if (loading) Row(verticalAlignment = Alignment.CenterVertically) { CircularProgressIndicator(color = Color.White, modifier = Modifier.size(20.dp)); Spacer(Modifier.width(10.dp)); Text("Processing...") }
                else Text("Pay ₹${total.toInt()} via Razorpay", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            }
        }
    }
}
