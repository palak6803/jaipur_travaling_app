package com.jaipur.tourism.presentation.explore

import androidx.compose.animation.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.lazy.grid.*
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
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.jaipur.tourism.domain.model.Destination
import com.jaipur.tourism.domain.model.DestinationCategory
import com.jaipur.tourism.ui.theme.*
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExploreScreen(
    onDestinationClick: (Int) -> Unit,
    onEmergencyClick: () -> Unit,
    onFoodClick: () -> Unit,
    onShoppingClick: () -> Unit,
    viewModel: ExploreViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    // Hero carousel auto-scroll
    val carouselState = rememberLazyListState()
    var carouselIndex by remember { mutableStateOf(0) }

    LaunchedEffect(uiState.featured) {
        if (uiState.featured.isNotEmpty()) {
            while (true) {
                delay(4000)
                carouselIndex = (carouselIndex + 1) % uiState.featured.size
                carouselState.animateScrollToItem(carouselIndex)
            }
        }
    }

    Column(
        modifier = Modifier.fillMaxSize().background(CreamBackground)
    ) {
        // ── Hero Carousel ─────────────────────────────────
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(260.dp)
                .clip(RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp))
        ) {
            if (uiState.featured.isNotEmpty()) {
                val heroDestination = uiState.featured[carouselIndex]
                AsyncImage(
                    model = heroDestination.imageUrl,
                    contentDescription = heroDestination.name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                // Gradient overlay
                Box(
                    modifier = Modifier.fillMaxSize()
                        .background(Brush.verticalGradient(
                            colors = listOf(Color.Transparent, Color(0xCC000000)),
                            startY = 100f
                        ))
                )
                // Top bar with app name + SOS
                Row(
                    modifier = Modifier.fillMaxWidth().align(Alignment.TopStart)
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("🏰 Jaipur", fontWeight = FontWeight.Bold, color = Color.White, fontSize = 18.sp)
                    OutlinedButton(
                        onClick = onEmergencyClick,
                        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.8f)),
                        colors = ButtonDefaults.outlinedButtonColors(containerColor = Color.White.copy(alpha = 0.15f)),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                        modifier = Modifier.height(32.dp)
                    ) {
                        Text("🆘 SOS", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    }
                }
                // Carousel content
                Column(
                    modifier = Modifier.align(Alignment.BottomStart).padding(16.dp)
                        .clickable { onDestinationClick(heroDestination.id) }
                ) {
                    AssistChip(
                        onClick = {},
                        label = { Text(heroDestination.category.displayName(), fontSize = 10.sp) },
                        colors = AssistChipDefaults.assistChipColors(containerColor = Color.White.copy(alpha = 0.2f), labelColor = Color.White),
                        modifier = Modifier.height(24.dp)
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(heroDestination.name, fontWeight = FontWeight.Bold, color = Color.White, fontSize = 20.sp, maxLines = 2)
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Star, null, tint = GoldAccent, modifier = Modifier.size(14.dp))
                        Text(" ${heroDestination.rating}", color = Color.White.copy(alpha = 0.9f), fontSize = 13.sp)
                        Text("  •  ", color = Color.White.copy(alpha = 0.6f), fontSize = 13.sp)
                        Text(if (heroDestination.entryFee != null) "₹${heroDestination.entryFee.toInt()}" else "Free entry", color = Color.White.copy(alpha = 0.9f), fontSize = 13.sp)
                    }
                }
                // Carousel dots
                Row(
                    modifier = Modifier.align(Alignment.BottomEnd).padding(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(5.dp)
                ) {
                    uiState.featured.forEachIndexed { i, _ ->
                        Box(modifier = Modifier
                            .height(6.dp)
                            .width(if (i == carouselIndex) 20.dp else 6.dp)
                            .clip(CircleShape)
                            .background(if (i == carouselIndex) Color.White else Color.White.copy(alpha = 0.5f))
                        )
                    }
                }
            } else {
                // Skeleton
                Box(modifier = Modifier.fillMaxSize().background(CreamDark))
                LinearProgressIndicator(modifier = Modifier.fillMaxWidth().align(Alignment.BottomCenter), color = PinkPrimary)
            }
        }

        LazyColumn(modifier = Modifier.fillMaxSize()) {
            // Offline banner
            if (uiState.isOffline) {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth().padding(16.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF8E1))
                    ) {
                        Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.WifiOff, null, tint = Color(0xFFE65100))
                            Spacer(Modifier.width(8.dp))
                            Text("Showing cached data • Connect to refresh", fontSize = 13.sp, color = Color(0xFFE65100))
                        }
                    }
                }
            }

            // Search bar
            item {
                OutlinedTextField(
                    value = uiState.searchQuery,
                    onValueChange = viewModel::onSearchQuery,
                    placeholder = { Text("Search Jaipur destinations...") },
                    leadingIcon = { Icon(Icons.Default.Search, null) },
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 12.dp),
                    shape = RoundedCornerShape(50),
                    singleLine = true
                )
            }

            // Category chips
            item {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(DestinationCategory.values()) { cat ->
                        val selected = uiState.selectedCategory == cat
                        FilterChip(
                            selected = selected,
                            onClick = { viewModel.selectCategory(cat) },
                            label = { Text("${cat.emoji()} ${cat.displayName()}", fontSize = 13.sp) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = PinkPrimary,
                                selectedLabelColor = Color.White
                            )
                        )
                    }
                }
                Spacer(Modifier.height(8.dp))
            }

            // Quick Links
            item {
                Row(modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("🍛 Food" to onFoodClick, "🛍️ Shopping" to onShoppingClick, "🆘 Emergency" to onEmergencyClick)
                        .forEach { (label, action) ->
                            OutlinedButton(onClick = action, contentPadding = PaddingValues(horizontal = 12.dp, vertical = 0.dp), modifier = Modifier.height(32.dp)) {
                                Text(label, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                            }
                        }
                }
                Spacer(Modifier.height(8.dp))
            }

            // Section header
            item {
                Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Text(if (uiState.selectedCategory == DestinationCategory.ALL) "All Destinations" else uiState.selectedCategory.displayName(), fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    Text("${uiState.destinations.size} places", color = TextMuted, fontSize = 13.sp)
                }
            }

            // Destination grid
            item {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 0.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.height(((uiState.destinations.size / 2 + 1) * 220).dp),
                    userScrollEnabled = false
                ) {
                    items(uiState.destinations) { dest ->
                        DestinationCard(dest, onClick = { onDestinationClick(dest.id) })
                    }
                }
                Spacer(Modifier.height(20.dp))
            }
        }
    }
}

@Composable
fun DestinationCard(destination: Destination, onClick: () -> Unit) {
    val categoryColor = when (destination.category) {
        DestinationCategory.HERITAGE -> HeritageText
        DestinationCategory.NATURE -> NatureText
        DestinationCategory.FOOD -> FoodText
        DestinationCategory.SHOPPING -> ShoppingText
        DestinationCategory.SPIRITUAL -> SpiritualText
        else -> PinkPrimary
    }
    val categoryBg = when (destination.category) {
        DestinationCategory.HERITAGE -> HeritageBg
        DestinationCategory.NATURE -> NatureBg
        DestinationCategory.FOOD -> FoodBg
        DestinationCategory.SHOPPING -> ShoppingBg
        DestinationCategory.SPIRITUAL -> SpiritualBg
        else -> PinkLight
    }

    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
        colors = CardDefaults.cardColors(containerColor = SurfaceWhite)
    ) {
        Column {
            AsyncImage(
                model = destination.imageUrl,
                contentDescription = destination.name,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxWidth().height(130.dp)
            )
            Column(modifier = Modifier.padding(10.dp)) {
                Text(destination.name, fontWeight = FontWeight.Bold, fontSize = 13.sp, maxLines = 2, overflow = TextOverflow.Ellipsis, lineHeight = 18.sp)
                Spacer(Modifier.height(4.dp))
                Text(
                    text = destination.category.displayName(),
                    fontSize = 10.sp, fontWeight = FontWeight.SemiBold, color = categoryColor,
                    modifier = Modifier.background(categoryBg, RoundedCornerShape(50)).padding(horizontal = 6.dp, vertical = 2.dp)
                )
                Row(modifier = Modifier.fillMaxWidth().padding(top = 6.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Star, null, tint = GoldAccent, modifier = Modifier.size(13.dp))
                        Text(" ${destination.rating}", fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                    }
                    Text(
                        text = if (destination.entryFee != null) "₹${destination.entryFee.toInt()}" else "Free",
                        fontSize = 12.sp, fontWeight = FontWeight.Bold,
                        color = if (destination.entryFee != null) DeepRose else SuccessGreen
                    )
                }
            }
        }
    }
}
