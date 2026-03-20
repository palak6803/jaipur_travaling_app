package com.jaipur.tourism.presentation.explore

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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.jaipur.tourism.domain.model.Destination
import com.jaipur.tourism.domain.repository.DestinationRepository
import com.jaipur.tourism.ui.theme.*
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import javax.inject.Inject

@HiltViewModel
class DestinationDetailViewModel @Inject constructor(
    private val repo: DestinationRepository
) : ViewModel() {
    private val _dest = MutableStateFlow<Destination?>(null)
    val destination: StateFlow<Destination?> = _dest

    private val _bookmarked = MutableStateFlow(false)
    val bookmarked: StateFlow<Boolean> = _bookmarked

    fun load(id: Int) = viewModelScope.launch {
        _dest.value = repo.getDestination(id)
    }

    fun toggleBookmark(id: Int) = viewModelScope.launch {
        val success = repo.toggleBookmark(id)
        if (success) _bookmarked.value = !_bookmarked.value
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DestinationDetailScreen(
    destinationId: Int,
    onBack: () -> Unit,
    onHotelsClick: () -> Unit,
    onMapClick: () -> Unit,
    viewModel: DestinationDetailViewModel = hiltViewModel()
) {
    val destination by viewModel.destination.collectAsState()
    val bookmarked by viewModel.bookmarked.collectAsState()

    LaunchedEffect(destinationId) { viewModel.load(destinationId) }

    if (destination == null) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator(color = PinkPrimary)
        }
        return
    }

    val dest = destination!!

    Column(modifier = Modifier.fillMaxSize().background(CreamBackground).verticalScroll(rememberScrollState())) {
        // Hero Image + Controls
        Box(modifier = Modifier.fillMaxWidth().height(300.dp)) {
            AsyncImage(
                model = dest.imageUrl, contentDescription = dest.name,
                contentScale = ContentScale.Crop, modifier = Modifier.fillMaxSize()
            )
            Box(modifier = Modifier.fillMaxSize().background(Brush.verticalGradient(colors = listOf(Color.Black.copy(0.35f), Color.Transparent, Color.Black.copy(0.55f)))))

            // Back button
            IconButton(
                onClick = onBack,
                modifier = Modifier.align(Alignment.TopStart).padding(12.dp)
                    .background(SurfaceWhite.copy(alpha = 0.9f), CircleShape).size(40.dp)
            ) { Icon(Icons.Default.ArrowBack, "Back") }

            // Bookmark button
            IconButton(
                onClick = { viewModel.toggleBookmark(dest.id) },
                modifier = Modifier.align(Alignment.TopEnd).padding(12.dp)
                    .background(SurfaceWhite.copy(alpha = 0.9f), CircleShape).size(40.dp)
            ) {
                Icon(
                    if (bookmarked) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                    "Bookmark", tint = if (bookmarked) ErrorRed else TextDark
                )
            }

            // Category badge bottom-left
            AssistChip(
                onClick = {},
                label = { Text("${dest.category.emoji()} ${dest.category.displayName()}", fontSize = 11.sp, fontWeight = FontWeight.SemiBold) },
                modifier = Modifier.align(Alignment.BottomStart).padding(16.dp),
                colors = AssistChipDefaults.assistChipColors(containerColor = Color.White.copy(0.9f))
            )
        }

        Column(modifier = Modifier.padding(horizontal = 16.dp)) {
            Spacer(Modifier.height(16.dp))

            // Name + Rating
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.Top) {
                Text(dest.name, fontWeight = FontWeight.Bold, fontSize = 22.sp, color = DeepRose, modifier = Modifier.weight(1f), lineHeight = 28.sp)
                Column(horizontalAlignment = Alignment.End) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Star, null, tint = GoldAccent, modifier = Modifier.size(18.dp))
                        Text(" ${dest.rating}", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    }
                }
            }

            Spacer(Modifier.height(12.dp))

            // Info tiles
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                listOf(
                    Triple("🎫", "Entry Fee", if (dest.entryFee != null) "₹${dest.entryFee.toInt()}" else "Free"),
                    Triple("🕐", "Hours", dest.openingHours.ifBlank { "Dawn–Dusk" }),
                    dest.distanceKm?.let { Triple("📍", "Distance", "${it} km") }
                ).filterNotNull().forEach { (emoji, label, value) ->
                    Card(
                        modifier = Modifier.weight(1f),
                        colors = CardDefaults.cardColors(containerColor = CreamDark),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Column(modifier = Modifier.padding(10.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(emoji, fontSize = 18.sp)
                            Text(label, fontSize = 10.sp, color = TextMuted)
                            Text(value, fontWeight = FontWeight.Bold, fontSize = 12.sp, textAlign = androidx.compose.ui.text.style.TextAlign.Center, lineHeight = 16.sp)
                        }
                    }
                }
            }

            Spacer(Modifier.height(16.dp))

            // Description
            Text("About", fontWeight = FontWeight.Bold, fontSize = 15.sp, color = TextMuted)
            Spacer(Modifier.height(6.dp))
            Text(dest.description, fontSize = 14.sp, lineHeight = 22.sp, color = TextDark)

            Spacer(Modifier.height(20.dp))

            // Map preview tappable card
            Card(
                onClick = onMapClick,
                modifier = Modifier.fillMaxWidth().height(140.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = NatureBg)
            ) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("📍", fontSize = 36.sp)
                        Text("${dest.latitude}°N, ${dest.longitude}°E", fontSize = 13.sp, color = NatureText, fontWeight = FontWeight.SemiBold)
                        Text("Tap to view on Map →", fontSize = 12.sp, color = NatureText)
                    }
                }
            }

            Spacer(Modifier.height(16.dp))

            // Sample reviews
            Text("Reviews", fontWeight = FontWeight.Bold, fontSize = 15.sp, color = TextMuted)
            Spacer(Modifier.height(8.dp))
            listOf(
                Triple("Priya S.", 5, "Breathtaking architecture! Sunrise trek is worth it."),
                Triple("James T.", 4, "Amazing fort. Go early to beat the crowds."),
                Triple("Meera K.", 5, "Best place in Jaipur without a doubt!")
            ).forEach { (name, stars, text) ->
                Card(modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp), colors = CardDefaults.cardColors(containerColor = SurfaceWhite), shape = RoundedCornerShape(12.dp), elevation = CardDefaults.cardElevation(1.dp)) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                            Text(name, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                            Text("★".repeat(stars), color = GoldAccent, fontSize = 13.sp)
                        }
                        Spacer(Modifier.height(4.dp))
                        Text(text, fontSize = 13.sp, color = TextMuted, lineHeight = 20.sp)
                    }
                }
            }

            Spacer(Modifier.height(80.dp))
        }
    }

    // Fixed bottom CTA
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.BottomCenter) {
        Surface(shadowElevation = 8.dp) {
            Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 12.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedButton(onClick = onMapClick, modifier = Modifier.weight(1f).height(48.dp), shape = RoundedCornerShape(14.dp)) {
                    Icon(Icons.Default.Map, null, modifier = Modifier.size(17.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("Directions")
                }
                Button(onClick = onHotelsClick, modifier = Modifier.weight(2f).height(48.dp), shape = RoundedCornerShape(14.dp), colors = ButtonDefaults.buttonColors(containerColor = PinkPrimary)) {
                    Icon(Icons.Default.Hotel, null, modifier = Modifier.size(17.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("Book Hotel Nearby", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}
