package com.jaipur.tourism.presentation.tourguide

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.jaipur.tourism.ui.theme.*

data class TourGuide(
    val id: Int, val name: String, val photo: String, val languages: List<String>,
    val experienceYears: Int, val pricePerDay: Int, val rating: Double,
    val speciality: String, val bio: String, val phone: String
)

val MOCK_GUIDES = listOf(
    TourGuide(1, "Rajesh Sharma", "https://images.unsplash.com/photo-1507003211169-0a1dd7228f2d?w=200",
        listOf("Hindi", "English"), 12, 1500, 4.9, "Heritage Specialist",
        "Expert in Rajasthani fort architecture and Mughal-era history. Certified by Rajasthan Tourism Board.", "9876500001"),
    TourGuide(2, "Priya Meena", "https://images.unsplash.com/photo-1494790108755-2616b612b786?w=200",
        listOf("Hindi", "English", "French"), 8, 1200, 4.7, "Food & Culture",
        "Culinary storyteller. Combines food walks with deep dives into Rajasthani traditions.", "9876500002"),
    TourGuide(3, "Arjun Singh", "https://images.unsplash.com/photo-1472099645785-5658abf4ff4e?w=200",
        listOf("Hindi", "English", "German"), 15, 2000, 4.8, "Royal Palaces Expert",
        "Descendant of a Rajput noble family. Unmatched insight into Jaipur's royal heritage.", "9876500003"),
    TourGuide(4, "Sunita Rathore", "https://images.unsplash.com/photo-1438761681033-6461ffad8d80?w=200",
        listOf("Hindi", "English"), 5, 900, 4.5, "Nature & Parks",
        "Wildlife enthusiast covering Nahargarh, Jhalana leopard park, and Sisodia gardens.", "9876500004"),
    TourGuide(5, "Mohammed Hussain", "https://images.unsplash.com/photo-1500648767791-00dcc994a43e?w=200",
        listOf("Hindi", "English", "Arabic"), 10, 1400, 4.6, "Old City Bazaars",
        "Born in Johri Bazaar. Knows every gem dealer, kachori stall, and hidden alley by name.", "9876500005"),
    TourGuide(6, "Kavita Joshi", "https://images.unsplash.com/photo-1487412720507-e7ab37603c6f?w=200",
        listOf("Hindi", "English"), 7, 1100, 4.8, "Spiritual & Temples",
        "Specializes in Birla Mandir, Govind Dev Ji, and Galtaji temple circuits.", "9876500006"),
    TourGuide(7, "Vikram Patel", "https://images.unsplash.com/photo-1560250097-0b93528c311a?w=200",
        listOf("Hindi", "English", "Japanese"), 20, 2500, 5.0, "All Jaipur Expert",
        "Jaipur's most experienced guide. Has led 10,000+ tours including VVIP delegations.", "9876500007"),
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TourGuideScreen() {
    var filter by remember { mutableStateOf("All") }
    var showBookDialog by remember { mutableStateOf<TourGuide?>(null) }
    val filters = listOf("All", "Heritage", "Food", "Nature", "Spiritual", "Bazaars")

    val guides = MOCK_GUIDES.filter {
        filter == "All" || it.speciality.contains(filter, ignoreCase = true)
    }

    if (showBookDialog != null) {
        val g = showBookDialog!!
        AlertDialog(
            onDismissRequest = { showBookDialog = null },
            icon = { Text("📞", fontSize = 32.sp) },
            title = { Text("Book ${g.name}", fontWeight = FontWeight.Bold) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Call or WhatsApp to book this guide:")
                    Card(colors = CardDefaults.cardColors(containerColor = PinkLight), shape = RoundedCornerShape(12.dp)) {
                        Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                            Text("📱", fontSize = 20.sp)
                            Spacer(Modifier.width(8.dp))
                            Text("+91 ${g.phone}", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = DeepRose)
                        }
                    }
                    Text("₹${g.pricePerDay}/day · ${g.speciality}", fontSize = 13.sp, color = TextMuted)
                }
            },
            confirmButton = { Button(onClick = { showBookDialog = null }, colors = ButtonDefaults.buttonColors(containerColor = PinkPrimary)) { Text("Close") } }
        )
    }

    Column(modifier = Modifier.fillMaxSize().background(CreamBackground)) {
        // Hero
        Box(modifier = Modifier.fillMaxWidth().height(130.dp).background(Brush.linearGradient(listOf(DeepRose, PinkPrimary, GoldAccent)), RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp))) {
            Column(modifier = Modifier.align(Alignment.CenterStart).padding(20.dp)) {
                Text("🧑‍🏫 Tour Guides", fontWeight = FontWeight.Bold, color = Color.White, fontSize = 22.sp)
                Text("Licensed, multilingual experts for Jaipur", color = Color.White.copy(0.85f), fontSize = 13.sp)
                Text("${guides.size} guides available", color = Color.White.copy(0.7f), fontSize = 12.sp)
            }
        }

        // Filter chips
        LazyRow(contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(filters) { f ->
                FilterChip(selected = filter == f, onClick = { filter = f }, label = { Text(f, fontSize = 12.sp) },
                    colors = FilterChipDefaults.filterChipColors(selectedContainerColor = PinkPrimary, selectedLabelColor = Color.White))
            }
        }

        LazyColumn(contentPadding = PaddingValues(horizontal = 16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(guides) { guide ->
                Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(18.dp), elevation = CardDefaults.cardElevation(3.dp), colors = CardDefaults.cardColors(containerColor = SurfaceWhite)) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            AsyncImage(model = guide.photo, contentDescription = guide.name, contentScale = ContentScale.Crop,
                                modifier = Modifier.size(72.dp).clip(CircleShape).background(PinkLight))
                            Spacer(Modifier.width(14.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(guide.name, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Box(modifier = Modifier.background(HeritageBg, RoundedCornerShape(50)).padding(horizontal = 8.dp, vertical = 2.dp)) {
                                        Text(guide.speciality, fontSize = 10.sp, fontWeight = FontWeight.Bold, color = HeritageText)
                                    }
                                    Spacer(Modifier.width(6.dp))
                                    Text("⭐ ${guide.rating}", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                                }
                                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(top = 4.dp)) {
                                    Box(modifier = Modifier.background(NatureBg, RoundedCornerShape(50)).padding(horizontal = 6.dp, vertical = 2.dp)) {
                                        Text("${guide.experienceYears} yrs exp", fontSize = 10.sp, color = NatureText, fontWeight = FontWeight.SemiBold)
                                    }
                                    Spacer(Modifier.width(6.dp))
                                    Text("₹${guide.pricePerDay}/day", fontWeight = FontWeight.ExtraBold, fontSize = 14.sp, color = DeepRose)
                                }
                            }
                        }
                        Spacer(Modifier.height(10.dp))
                        Text(guide.bio, fontSize = 12.sp, color = TextMuted, lineHeight = 18.sp)
                        Spacer(Modifier.height(8.dp))
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                            Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                guide.languages.forEach { lang ->
                                    Text(lang, modifier = Modifier.background(CreamDark, RoundedCornerShape(50)).padding(horizontal = 8.dp, vertical = 3.dp), fontSize = 10.sp, fontWeight = FontWeight.SemiBold, color = TextMuted)
                                }
                            }
                            Button(onClick = { showBookDialog = guide }, shape = RoundedCornerShape(12.dp), colors = ButtonDefaults.buttonColors(containerColor = PinkPrimary), contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp)) {
                                Icon(Icons.Default.Phone, null, modifier = Modifier.size(14.dp))
                                Spacer(Modifier.width(4.dp))
                                Text("Book Guide", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }
            item { Spacer(Modifier.height(80.dp)) }
        }
    }
}
