package com.jaipur.tourism.presentation.shopping

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.jaipur.tourism.ui.theme.*

data class BazaarItem(val id: Int, val name: String, val specialty: String, val description: String, val timings: String, val tip: String)

val BAZAARS = listOf(
    BazaarItem(1, "Johri Bazaar", "Gemstones & Jewellery", "Jaipur's oldest jewellery market. Kundan, Meenakari, and precious stones from reputed gem cutters.", "9 AM – 9 PM", "Get a GIA certificate for high-value gem purchases. Compare prices across 3+ shops."),
    BazaarItem(2, "MI Road (Mirza Ismail Road)", "Fashion & Everything", "The main commercial artery — from branded stores to street vendors and famous kachori stalls.", "10 AM – 10 PM", "Walk the full stretch before buying. Rawat Misthan is a must-stop."),
    BazaarItem(3, "Bapu Bazaar", "Textiles & Handicrafts", "Famous for Rajasthani prints, bandhani fabrics, mojari shoes, and marble handicrafts.", "9 AM – 8 PM", "Bargain hard! Start at 40% of the quoted price for textiles."),
    BazaarItem(4, "Tripolia Bazaar", "Lac Bangles & Brassware", "Iconic old bazaar known for colourful lac bangles and traditional brassware near City Palace.", "10 AM – 7 PM", "Bangle makers in workshops — buy directly from artisans for best prices."),
    BazaarItem(5, "Pink City Craft Village", "Curation of All Crafts", "Government-run emporium with fixed prices — great for authentic, GI-tagged Rajasthani crafts.", "11 AM – 7 PM", "No bargaining needed here — prices are fixed and quality is guaranteed."),
)

val SOUVENIR_PRICES = listOf(
    Pair("Mojri shoes (leather)", "₹500 – ₹1,500"),
    Pair("Block print dupatta", "₹300 – ₹2,000"),
    Pair("Silver bangles (pair)", "₹400 – ₹900"),
    Pair("Blue pottery item", "₹200 – ₹3,000"),
    Pair("Gemstone pendant", "₹800 – ₹5,000"),
    Pair("Miniature painting", "₹500 – ₹10,000"),
    Pair("Rajasthani puppet (kathputli)", "₹200 – ₹800"),
    Pair("Camel leather bag", "₹600 – ₹2,500"),
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShoppingGuideScreen(onBack: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize().background(CreamBackground)) {
        TopAppBar(title = { Text("🛍️ Shopping Guide") }, navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, null) } })

        LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            // Hero image
            item {
                Card(shape = RoundedCornerShape(20.dp), elevation = CardDefaults.cardElevation(3.dp)) {
                    Box {
                        AsyncImage(model = "https://images.unsplash.com/photo-1558618666-fcd25c85cd64?w=800&q=80", contentDescription = null, contentScale = ContentScale.Crop, modifier = Modifier.fillMaxWidth().height(160.dp))
                        Box(modifier = Modifier.fillMaxWidth().height(160.dp).background(Brush.verticalGradient(listOf(Color.Transparent, Color.Black.copy(0.6f)))))
                        Column(modifier = Modifier.align(Alignment.BottomStart).padding(16.dp)) {
                            Text("Jaipur Bazaars", fontWeight = FontWeight.Bold, color = Color.White, fontSize = 20.sp)
                            Text("From gemstones to block prints — world-class shopping", color = Color.White.copy(0.85f), fontSize = 13.sp)
                        }
                    }
                }
            }

            // Bazaar directory
            item { Text("🏪 Bazaar Directory", fontWeight = FontWeight.Bold, fontSize = 15.sp) }
            items(BAZAARS) { bazaar ->
                Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp), elevation = CardDefaults.cardElevation(2.dp), colors = CardDefaults.cardColors(containerColor = SurfaceWhite)) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(bazaar.name, fontWeight = FontWeight.ExtraBold, fontSize = 15.sp, color = DeepRose)
                                Box(modifier = Modifier.padding(top = 4.dp).background(ShoppingBg, RoundedCornerShape(50)).padding(horizontal = 8.dp, vertical = 2.dp)) { Text(bazaar.specialty, fontSize = 10.sp, fontWeight = FontWeight.Bold, color = ShoppingText) }
                            }
                            Text("🕐 ${bazaar.timings}", fontSize = 11.sp, color = TextMuted)
                        }
                        Spacer(Modifier.height(8.dp))
                        Text(bazaar.description, fontSize = 13.sp, color = TextMuted, lineHeight = 20.sp)
                        Spacer(Modifier.height(8.dp))
                        Card(colors = CardDefaults.cardColors(containerColor = FoodBg), shape = RoundedCornerShape(10.dp)) {
                            Row(modifier = Modifier.padding(10.dp), verticalAlignment = Alignment.Top) {
                                Text("💡", fontSize = 16.sp)
                                Spacer(Modifier.width(8.dp))
                                Column { Text("Tip:", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = FoodText); Text(bazaar.tip, fontSize = 12.sp, color = FoodText.copy(0.8f), lineHeight = 18.sp) }
                            }
                        }
                    }
                }
            }

            // GI Tag info
            item {
                Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp), colors = CardDefaults.cardColors(containerColor = Color.Transparent)) {
                    Box(modifier = Modifier.background(Brush.linearGradient(listOf(CreamDark, PinkLight))).padding(20.dp)) {
                        Column {
                            Text("🏷️ GI-Tagged Crafts", fontWeight = FontWeight.Bold, fontSize = 15.sp, color = DeepRose)
                            Spacer(Modifier.height(8.dp))
                            Text("Jaipur's blue pottery, Sanganeri block prints, and gemstones carry a Geographical Indication tag — a mark of authenticity and origin. Always look for the GI label when purchasing premium crafts.", fontSize = 13.sp, color = TextMuted, lineHeight = 21.sp)
                        }
                    }
                }
            }

            // Souvenir price guide
            item {
                Text("🎁 Souvenir Price Guide", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                Spacer(Modifier.height(8.dp))
                Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp), elevation = CardDefaults.cardElevation(1.dp), colors = CardDefaults.cardColors(containerColor = SurfaceWhite)) {
                    Column {
                        SOUVENIR_PRICES.forEachIndexed { i, (item, price) ->
                            Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 12.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text(item, fontSize = 13.sp, color = TextDark)
                                Text(price, fontWeight = FontWeight.Bold, fontSize = 13.sp, color = DeepRose)
                            }
                            if (i < SOUVENIR_PRICES.size - 1) HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp), color = Color(0xFFEEE0D6))
                        }
                    }
                }
                Spacer(Modifier.height(20.dp))
            }
        }
    }
}
