package com.jaipur.tourism.presentation.packages

import androidx.compose.foundation.*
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
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.jaipur.tourism.ui.theme.*
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

data class TravelPkg(
    val id: Int, val name: String, val category: String, val durationDays: Int,
    val pricePerPerson: Double, val maxGroupSize: Int, val thumbnail: String,
    val description: String, val inclusions: List<String>, val exclusions: List<String>,
    val departureDates: List<String>, val itinerary: Map<String, String>
)

val MOCK_PACKAGES = listOf(
    TravelPkg(1, "Heritage Day Tour", "HERITAGE", 1, 2500.0, 15,
        "https://images.unsplash.com/photo-1477587458883-47145ed31bef?w=600",
        "A curated all-day tour of Jaipur's most iconic heritage sites with expert guide.",
        listOf("Amber Fort entry","City Palace entry","Expert guide","AC vehicle","Lunch"),
        listOf("Flights","Personal expenses","Camera fee"),
        listOf("2026-04-01","2026-04-08","2026-04-15"),
        mapOf("Morning" to "Amber Fort & elephant ride (8 AM – 12 PM)", "Afternoon" to "City Palace + Jantar Mantar", "Evening" to "Hawa Mahal + bazaar walk")),
    TravelPkg(2, "Pink City 3-Day Escape", "HERITAGE", 3, 8500.0, 20,
        "https://images.unsplash.com/photo-1524492412937-b28074a5d7da?w=600",
        "2-night, 3-day immersive Jaipur experience including hotel, breakfast, and transport.",
        listOf("2 nights hotel","Daily breakfast","3 site entries","AC transport"),
        listOf("Flights","Dinner","Shopping"),
        listOf("2026-04-05","2026-04-12","2026-04-19"),
        mapOf("Day 1" to "City Palace + Bazaar", "Day 2" to "Amber Fort + Chokhi Dhani", "Day 3" to "Nahargarh + Departure")),
    TravelPkg(3, "Royal Rajasthan Circuit", "LUXURY", 6, 35000.0, 12,
        "https://images.unsplash.com/photo-1590523277543-a94d2e4eb00b?w=600",
        "Grand 5-night tour covering Jaipur, Jodhpur, and Udaipur.",
        listOf("5 nights luxury hotels","All meals","AC coach","All entries","Professional guide"),
        listOf("Flights","Personal expenses","Tips"),
        listOf("2026-04-10","2026-04-20"),
        mapOf("Day 1-2" to "Jaipur — Amber Fort, City Palace", "Day 3" to "Jodhpur — Mehrangarh", "Day 4-5" to "Udaipur — Lake Palace", "Day 6" to "Departure")),
    TravelPkg(4, "Sunrise Fort Trek", "ADVENTURE", 1, 900.0, 15,
        "https://images.unsplash.com/photo-1613395877344-13d4a8e0d49e?w=600",
        "Watch the Pink City wake up from Nahargarh Fort. Guided morning trek with tea.",
        listOf("Trek guide","Morning tea & snacks","Nahargarh entry","Photography tips"),
        listOf("Transport to start","Personal gear"),
        listOf("Daily"),
        mapOf("5:00 AM" to "Assemble at base", "Dawn" to "Trek to summit", "Sunrise" to "Views + photography", "Morning" to "Tea & return")),
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PackageListScreen(onPackageClick: (Int) -> Unit) {
    Column(modifier = Modifier.fillMaxSize().background(CreamBackground)) {
        Row(modifier = Modifier.fillMaxWidth().background(SurfaceWhite).padding(horizontal = 16.dp, vertical = 14.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Text("🎒 Tour Packages", fontWeight = FontWeight.Bold, fontSize = 20.sp, color = DeepRose)
            Text("${MOCK_PACKAGES.size} packages", fontSize = 13.sp, color = TextMuted)
        }

        LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            // Hero banner
            item {
                Box(modifier = Modifier.fillMaxWidth().height(120.dp).background(Brush.linearGradient(listOf(DeepRose, PinkPrimary, GoldAccent)), RoundedCornerShape(20.dp)), contentAlignment = Alignment.CenterStart) {
                    Text("🏰", fontSize = 64.sp, modifier = Modifier.align(Alignment.CenterEnd).padding(end = 16.dp).alpha(0.2f))
                    Column(modifier = Modifier.padding(20.dp)) {
                        Text("Explore Rajasthan", fontWeight = FontWeight.Bold, color = Color.White, fontSize = 18.sp)
                        Text("From half-day walks to 6-day royal circuits", color = Color.White.copy(0.85f), fontSize = 13.sp)
                    }
                }
            }
            items(MOCK_PACKAGES) { pkg ->
                PackageCard(pkg = pkg, onClick = { onPackageClick(pkg.id) })
            }
        }
    }
}

@Composable
fun PackageCard(pkg: TravelPkg, onClick: () -> Unit) {
    val categoryColor = when (pkg.category) { "LUXURY" -> Color(0xFF7B5800); "ADVENTURE" -> SuccessGreen; else -> HeritageText }
    val categoryBg = when (pkg.category) { "LUXURY" -> FoodBg; "ADVENTURE" -> NatureBg; else -> HeritageBg }

    Card(onClick = onClick, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp), elevation = CardDefaults.cardElevation(3.dp), colors = CardDefaults.cardColors(containerColor = SurfaceWhite)) {
        Column {
            Box(modifier = Modifier.fillMaxWidth().height(160.dp)) {
                AsyncImage(model = pkg.thumbnail, contentDescription = pkg.name, contentScale = ContentScale.Crop, modifier = Modifier.fillMaxSize())
                Box(modifier = Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(Color.Transparent, Color.Black.copy(0.65f)))))
                Text(pkg.category, modifier = Modifier.align(Alignment.TopStart).padding(12.dp).background(categoryBg, RoundedCornerShape(50)).padding(horizontal = 10.dp, vertical = 4.dp), fontSize = 11.sp, fontWeight = FontWeight.Bold, color = categoryColor)
                Text("₹${pkg.pricePerPerson.toInt()}/person", modifier = Modifier.align(Alignment.TopEnd).padding(12.dp).background(GoldAccent, RoundedCornerShape(50)).padding(horizontal = 10.dp, vertical = 4.dp), fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color.White)
                Column(modifier = Modifier.align(Alignment.BottomStart).padding(12.dp)) {
                    Text(pkg.name, fontWeight = FontWeight.Bold, color = Color.White, fontSize = 16.sp)
                    Text("⏱ ${pkg.durationDays} Day${if (pkg.durationDays > 1) "s" else ""}  ·  👥 Max ${pkg.maxGroupSize}", color = Color.White.copy(0.85f), fontSize = 12.sp)
                }
            }
            Column(modifier = Modifier.padding(14.dp)) {
                Text(pkg.description, fontSize = 13.sp, color = TextMuted, lineHeight = 20.sp, maxLines = 2, overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis)
                Spacer(Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    pkg.inclusions.take(3).forEach { inc ->
                        Text("✓ $inc", modifier = Modifier.background(NatureBg, RoundedCornerShape(50)).padding(horizontal = 8.dp, vertical = 3.dp), fontSize = 10.sp, color = NatureText, fontWeight = FontWeight.SemiBold)
                    }
                }
                Spacer(Modifier.height(8.dp))
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Text("🗓 Next: ${pkg.departureDates.firstOrNull() ?: "On Request"}", fontSize = 12.sp, color = TextMuted)
                    Text("Book Now →", color = PinkPrimary, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PackageDetailScreen(packageId: Int, onBack: () -> Unit, onBooked: () -> Unit) {
    val pkg = MOCK_PACKAGES.find { it.id == packageId }
    var selectedDate by remember { mutableStateOf(pkg?.departureDates?.firstOrNull() ?: "") }
    var travelers by remember { mutableStateOf(2) }
    var booked by remember { mutableStateOf(false) }
    var loading by remember { mutableStateOf(false) }

    if (pkg == null) { Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { CircularProgressIndicator() }; return }

    val total = pkg.pricePerPerson * travelers

    if (booked) {
        Column(modifier = Modifier.fillMaxSize().background(CreamBackground), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
            Text("🎒", fontSize = 72.sp); Spacer(Modifier.height(16.dp))
            Text("Package Booked!", fontSize = 26.sp, fontWeight = FontWeight.Bold, color = DeepRose)
            Text("${pkg.name} on $selectedDate for $travelers travelers", fontSize = 14.sp, color = TextMuted, modifier = Modifier.padding(16.dp), textAlign = androidx.compose.ui.text.style.TextAlign.Center)
            Spacer(Modifier.height(24.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedButton(onClick = onBooked) { Text("My Bookings") }
                Button(onClick = onBooked, colors = ButtonDefaults.buttonColors(containerColor = PinkPrimary)) { Text("Explore More") }
            }
        }
        return
    }

    Column(modifier = Modifier.fillMaxSize().background(CreamBackground)) {
        Box(modifier = Modifier.fillMaxWidth().height(240.dp)) {
            AsyncImage(model = pkg.thumbnail, contentDescription = pkg.name, contentScale = ContentScale.Crop, modifier = Modifier.fillMaxSize())
            Box(modifier = Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(Color.Black.copy(0.45f), Color.Black.copy(0.65f)))))
            IconButton(onClick = onBack, modifier = Modifier.align(Alignment.TopStart).padding(12.dp).background(SurfaceWhite.copy(0.9f), CircleShape).size(40.dp)) { Icon(Icons.Default.ArrowBack, null) }
            Column(modifier = Modifier.align(Alignment.BottomStart).padding(16.dp)) {
                Text(pkg.name, fontWeight = FontWeight.Bold, color = Color.White, fontSize = 22.sp)
                Text("⏱ ${pkg.durationDays} Days  ·  👥 Max ${pkg.maxGroupSize}", color = Color.White.copy(0.85f), fontSize = 13.sp)
            }
        }

        LazyColumn(modifier = Modifier.weight(1f), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            item { Text(pkg.description, fontSize = 14.sp, color = TextMuted, lineHeight = 22.sp) }
            item {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    // Inclusions
                    Card(modifier = Modifier.weight(1f), colors = CardDefaults.cardColors(containerColor = NatureBg), shape = RoundedCornerShape(14.dp)) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text("✅ Includes", fontWeight = FontWeight.Bold, color = NatureText, fontSize = 13.sp)
                            pkg.inclusions.forEach { Text("• $it", fontSize = 11.sp, color = TextDark, modifier = Modifier.padding(top = 3.dp)) }
                        }
                    }
                    // Exclusions
                    Card(modifier = Modifier.weight(1f), colors = CardDefaults.cardColors(containerColor = Color(0xFFFFEBEE)), shape = RoundedCornerShape(14.dp)) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text("❌ Excludes", fontWeight = FontWeight.Bold, color = ErrorRed, fontSize = 13.sp)
                            pkg.exclusions.forEach { Text("• $it", fontSize = 11.sp, color = TextDark, modifier = Modifier.padding(top = 3.dp)) }
                        }
                    }
                }
            }
            item {
                Text("📋 Itinerary", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                Spacer(Modifier.height(8.dp))
                pkg.itinerary.forEach { (day, activity) ->
                    Card(modifier = Modifier.fillMaxWidth().padding(bottom = 6.dp), shape = RoundedCornerShape(12.dp), colors = CardDefaults.cardColors(containerColor = SurfaceWhite)) {
                        Column {
                            Box(modifier = Modifier.fillMaxWidth().background(Brush.horizontalGradient(listOf(DeepRose, PinkPrimary)), RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp)).padding(10.dp)) { Text(day, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 13.sp) }
                            Text(activity, modifier = Modifier.padding(10.dp), fontSize = 13.sp, color = TextMuted, lineHeight = 20.sp)
                        }
                    }
                }
            }
            item {
                Card(colors = CardDefaults.cardColors(containerColor = SurfaceWhite), shape = RoundedCornerShape(16.dp)) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Text("🗓 Book Your Spot", fontWeight = FontWeight.Bold)
                        OutlinedTextField(value = selectedDate, onValueChange = { selectedDate = it }, label = { Text("Departure Date") }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(14.dp), trailingIcon = { Icon(Icons.Default.CalendarToday, null) })
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                            Text("Travelers", fontWeight = FontWeight.SemiBold)
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                                IconButton(onClick = { if (travelers > 1) travelers-- }, modifier = Modifier.size(36.dp).background(CreamDark, CircleShape)) { Icon(Icons.Default.Remove, null) }
                                Text("$travelers", fontWeight = FontWeight.Bold, fontSize = 20.sp)
                                IconButton(onClick = { if (travelers < pkg.maxGroupSize) travelers++ }, modifier = Modifier.size(36.dp).background(PinkLight, CircleShape)) { Icon(Icons.Default.Add, null, tint = PinkPrimary) }
                            }
                        }
                    }
                }
            }
            item {
                Card(colors = CardDefaults.cardColors(containerColor = SurfaceWhite), shape = RoundedCornerShape(16.dp)) {
                    Column {
                        Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 10.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("₹${pkg.pricePerPerson.toInt()} × $travelers travelers", color = TextMuted, fontSize = 14.sp)
                            Text("₹${total.toInt()}", fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                        }
                        Row(modifier = Modifier.fillMaxWidth().background(Brush.horizontalGradient(listOf(PinkPrimary, DeepRose)), RoundedCornerShape(bottomStart = 16.dp, bottomEnd = 16.dp)).padding(horizontal = 16.dp, vertical = 12.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("Total", fontWeight = FontWeight.Bold, color = Color.White, fontSize = 16.sp)
                            Text("₹${total.toInt()}", fontWeight = FontWeight.ExtraBold, color = Color.White, fontSize = 20.sp)
                        }
                    }
                }
            }
            item { Spacer(Modifier.height(80.dp)) }
        }
        Surface(shadowElevation = 8.dp) {
            Button(
                onClick = { loading = true; GlobalScope.launch { delay(2000); booked = true } },
                modifier = Modifier.fillMaxWidth().padding(16.dp).height(52.dp),
                enabled = !loading,
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(containerColor = PinkPrimary)
            ) {
                if (loading) { CircularProgressIndicator(color = Color.White, modifier = Modifier.size(20.dp)); Spacer(Modifier.width(10.dp)); Text("Booking...") }
                else Text("Confirm & Pay ₹${total.toInt()}", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            }
        }
    }
}
