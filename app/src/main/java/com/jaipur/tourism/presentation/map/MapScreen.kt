package com.jaipur.tourism.presentation.map


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import com.jaipur.tourism.ui.theme.*
import org.osmdroid.config.Configuration
import org.osmdroid.tileprovider.tilesource.TileSourceFactory
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.Marker

data class MapPin(
    val name: String, val lat: Double, val lng: Double, val emoji: String, val category: String
)

val JAIPUR_PINS = listOf(
    MapPin("Amber Fort", 26.9855, 75.8513, "🏰", "Heritage"),
    MapPin("City Palace", 26.9260, 75.8235, "🏛️", "Heritage"),
    MapPin("Hawa Mahal", 26.9239, 75.8267, "🏛️", "Heritage"),
    MapPin("Jantar Mantar", 26.9249, 75.8245, "🔭", "Heritage"),
    MapPin("Nahargarh Fort", 26.9373, 75.8155, "🏰", "Heritage"),
    MapPin("Jal Mahal", 26.9534, 75.8460, "🌊", "Heritage"),
    MapPin("Albert Hall Museum", 26.9118, 75.8189, "🏛️", "Heritage"),
    MapPin("Oberoi Rajvilas", 26.8875, 75.8346, "🏨", "Hotels"),
    MapPin("Rambagh Palace", 26.8985, 75.8028, "🏨", "Hotels"),
    MapPin("Chokhi Dhani", 26.7950, 75.7740, "🍛", "Food"),
    MapPin("Rawat Misthan", 26.9170, 75.8099, "🍛", "Food"),
    MapPin("SMS Hospital", 26.9093, 75.7942, "🏥", "Medical"),
    MapPin("Santokba Hospital", 26.8992, 75.7610, "🏥", "Medical"),
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MapScreen(onBack: () -> Unit) {
    var selectedFilter by remember { mutableStateOf("All") }
    val filters = listOf("All", "Heritage", "Hotels", "Food", "Medical")
    val context = LocalContext.current

    val filteredPins = JAIPUR_PINS.filter { selectedFilter == "All" || it.category == selectedFilter }

    // Configure OSMDroid
    LaunchedEffect(Unit) {
        Configuration.getInstance().apply {
            userAgentValue = context.packageName
            osmdroidTileCache = context.cacheDir
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        // OSMDroid MapView
        AndroidView(
            factory = { ctx ->
                MapView(ctx).apply {
                    setTileSource(TileSourceFactory.MAPNIK)
                    setMultiTouchControls(true)
                    controller.setZoom(12.5)
                    controller.setCenter(GeoPoint(26.9124, 75.7873))
                    minZoomLevel = 10.0
                    maxZoomLevel = 19.0
                }
            },
            update = { mapView ->
                mapView.overlays.clear()
                filteredPins.forEach { pin ->
                    val marker = Marker(mapView).apply {
                        position = GeoPoint(pin.lat, pin.lng)
                        setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM)
                        title = pin.name
                        snippet = "${pin.emoji} ${pin.category}"
                    }
                    mapView.overlays.add(marker)
                }
                mapView.invalidate()
            },
            modifier = Modifier.fillMaxSize()
        )

        // Top bar overlay
        Column {
            Surface(shadowElevation = 4.dp) {
                Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, "Back") }
                    Text("📍 Jaipur Map", fontWeight = FontWeight.Bold, fontSize = 17.sp, modifier = Modifier.weight(1f))
                    Text("${filteredPins.size} pins", fontSize = 12.sp, color = TextMuted)
                }
            }
            Surface(shadowElevation = 2.dp) {
                Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 8.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    filters.forEach { filter ->
                        FilterChip(
                            selected = selectedFilter == filter, onClick = { selectedFilter = filter },
                            label = { Text(filter, fontSize = 12.sp) },
                            colors = FilterChipDefaults.filterChipColors(selectedContainerColor = PinkPrimary, selectedLabelColor = Color.White)
                        )
                    }
                }
            }
        }

        // Legend card bottom-left
        Card(
            modifier = Modifier.align(Alignment.BottomStart).padding(16.dp, 80.dp),
            shape = RoundedCornerShape(12.dp), colors = CardDefaults.cardColors(containerColor = SurfaceWhite.copy(0.95f)),
            elevation = CardDefaults.cardElevation(4.dp)
        ) {
            Column(modifier = Modifier.padding(10.dp)) {
                Text("Legend", fontWeight = FontWeight.Bold, fontSize = 11.sp, color = TextMuted)
                listOf("🏰 Heritage", "🏨 Hotels", "🍛 Food", "🏥 Medical").forEach {
                    Text(it, fontSize = 11.sp)
                }
            }
        }
    }
}
