package com.jaipur.tourism.presentation.food

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jaipur.tourism.ui.theme.*

data class FoodItem(val id: Int, val name: String, val emoji: String, val description: String, val where: String, val priceRange: String, val type: String)
data class RestaurantItem(val id: Int, val name: String, val cuisine: String, val rating: Double, val type: String, val address: String, val isVeg: Boolean)

val FOOD_ITEMS = listOf(
    FoodItem(1,"Dal Baati Churma","🥘","Rajasthan's signature dish — baked wheat balls dunked in ghee-laden dal.","Tourist restaurants citywide","₹150–₹350","Traditional Main"),
    FoodItem(2,"Pyaaz Kachori","🥟","Flaky pastry stuffed with spiced onion filling. Jaipur's #1 street snack.","Rawat Misthan, MI Road","₹20–₹30","Street Food"),
    FoodItem(3,"Laal Maas","🍖","Fiery mutton curry with Mathania chillies. A true Rajput delicacy.","Traditional restaurants","₹350–₹600","Non-Veg"),
    FoodItem(4,"Ghevar","🍰","Disc-shaped sweet dessert made with flour and topped with rabri. Seasonal.","Old City sweets shops","₹80–₹200","Sweet"),
    FoodItem(5,"Mirchi Bada","🌶️","Giant green chilli fritter dipped in batter. Best eaten hot.","Niro's Café & street stalls","₹30–₹50","Street Food"),
    FoodItem(6,"Rajasthani Thali","🍛","An unlimited all-inclusive feast — try it at Chokhi Dhani village resort.","Chokhi Dhani & hotels","₹500–₹1500","Traditional Full Meal"),
)

val RESTAURANTS = listOf(
    RestaurantItem(1, "Chokhi Dhani", "Rajasthani Buffet", 4.7, "Fine Dining", "Tonk Road, Gandhinagar", true),
    RestaurantItem(2, "Niro's Restaurant", "Multi-Cuisine", 4.5, "Fine Dining", "MI Road, Centre", true),
    RestaurantItem(3, "Rawat Misthan Bhandar", "Street Food/Sweets", 4.6, "Street Food", "Station Road", true),
    RestaurantItem(4, "Peacock Rooftop", "Rajasthani", 4.4, "Rooftop", "Near Hawa Mahal", true),
    RestaurantItem(5, "Bar Palladio", "Italian-Indian Fusion", 4.5, "Fine Dining", "Narain Niwas", true),
    RestaurantItem(6, "Laxmi Misthan Bhandar (LMB)", "Rajasthani Sweets", 4.4, "Traditional", "Johari Bazaar", true),
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FoodGuideScreen(onBack: () -> Unit) {
    var filter by remember { mutableStateOf("All") }
    val filters = listOf("All", "Veg Only", "Street Food", "Fine Dining", "Sweet")

    val restaurants = RESTAURANTS.filter {
        when (filter) {
            "Veg Only" -> it.isVeg
            "Street Food" -> it.type == "Street Food"
            "Fine Dining" -> it.type == "Fine Dining"
            "Sweet" -> it.type == "Traditional" && it.name.contains("MBH", true) || it.cuisine.contains("Sweet")
            else -> true
        }
    }

    Column(modifier = Modifier.fillMaxSize().background(CreamBackground)) {
        TopAppBar(title = { Text("🍛 Food Guide") }, navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, null) } })

        LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            // Hero
            item {
                Box(modifier = Modifier.fillMaxWidth().height(100.dp).background(Brush.linearGradient(listOf(Color(0xFFE65100), Color(0xFFFF8F00))), RoundedCornerShape(20.dp)), contentAlignment = Alignment.CenterStart) {
                    Text("🍛", fontSize = 56.sp, modifier = Modifier.align(Alignment.CenterEnd).padding(end = 20.dp).alpha(0.25f))
                    Column(modifier = Modifier.padding(20.dp)) {
                        Text("Flavours of Rajasthan", fontWeight = FontWeight.Bold, color = Color.White, fontSize = 17.sp)
                        Text("Discover the soul of Indian cuisine", color = Color.White.copy(0.85f), fontSize = 13.sp)
                    }
                }
            }

            // Must-try dishes
            item { Text("🌟 Must-Try Dishes", fontWeight = FontWeight.Bold, fontSize = 15.sp) }
            items(FOOD_ITEMS) { item ->
                Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(14.dp), elevation = CardDefaults.cardElevation(2.dp), colors = CardDefaults.cardColors(containerColor = SurfaceWhite)) {
                    Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                        Box(modifier = Modifier.size(56.dp).background(FoodBg, RoundedCornerShape(12.dp)), contentAlignment = Alignment.Center) { Text(item.emoji, fontSize = 28.sp) }
                        Spacer(Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(item.name, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                                Spacer(Modifier.width(6.dp))
                                Box(modifier = Modifier.background(HeritageBg, RoundedCornerShape(50)).padding(horizontal = 6.dp, vertical = 2.dp)) { Text(item.type, fontSize = 9.sp, fontWeight = FontWeight.SemiBold, color = HeritageText) }
                            }
                            Text(item.description, fontSize = 12.sp, color = TextMuted, lineHeight = 18.sp, modifier = Modifier.padding(vertical = 4.dp))
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text("📍 ${item.where}", fontSize = 10.sp, color = TextLight)
                                Text(item.priceRange, fontWeight = FontWeight.Bold, fontSize = 12.sp, color = DeepRose)
                            }
                        }
                    }
                }
            }

            // Restaurant section
            item {
                Spacer(Modifier.height(4.dp))
                Text("🍽️ Where to Eat", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                Spacer(Modifier.height(8.dp))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(filters) { f ->
                        FilterChip(selected = filter == f, onClick = { filter = f }, label = { Text(f, fontSize = 12.sp) }, colors = FilterChipDefaults.filterChipColors(selectedContainerColor = Color(0xFFE65100), selectedLabelColor = Color.White))
                    }
                }
            }
            items(restaurants) { r ->
                Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(14.dp), elevation = CardDefaults.cardElevation(1.dp), colors = CardDefaults.cardColors(containerColor = SurfaceWhite)) {
                    Row(modifier = Modifier.padding(14.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                        Column(modifier = Modifier.weight(1f)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(r.name, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                                if (r.isVeg) { Spacer(Modifier.width(6.dp)); Box(modifier = Modifier.background(NatureBg, RoundedCornerShape(50)).padding(horizontal = 6.dp, vertical = 2.dp)) { Text("🌿 Veg", fontSize = 9.sp, color = NatureText, fontWeight = FontWeight.SemiBold) } }
                            }
                            Text(r.cuisine, fontSize = 12.sp, color = TextMuted)
                            Text("📍 ${r.address}", fontSize = 11.sp, color = TextLight)
                            Box(modifier = Modifier.padding(top = 4.dp).background(if (r.type == "Fine Dining") FoodBg else CreamDark, RoundedCornerShape(50)).padding(horizontal = 8.dp, vertical = 2.dp)) { Text(r.type, fontSize = 10.sp, fontWeight = FontWeight.SemiBold, color = if (r.type == "Fine Dining") FoodText else TextMuted) }
                        }
                        Card(colors = CardDefaults.cardColors(containerColor = SuccessGreen), shape = RoundedCornerShape(8.dp)) {
                            Text("⭐ ${r.rating}", modifier = Modifier.padding(6.dp), color = Color.White, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                        }
                    }
                }
            }
            item { Spacer(Modifier.height(20.dp)) }
        }
    }
}
