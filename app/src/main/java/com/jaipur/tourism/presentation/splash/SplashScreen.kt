package com.jaipur.tourism.presentation.splash

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.jaipur.tourism.ui.theme.*
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(
    onNavigateToExplore: () -> Unit,
    onNavigateToLogin: () -> Unit
) {
    val infiniteTransition = rememberInfiniteTransition(label = "pulse")
    val logoScale by infiniteTransition.animateFloat(
        initialValue = 1f, targetValue = 1.05f,
        animationSpec = infiniteRepeatable(
            animation = tween(1200, easing = EaseInOutSine),
            repeatMode = RepeatMode.Reverse
        ), label = "logoScale"
    )

    LaunchedEffect(Unit) {
        delay(2800)
        onNavigateToExplore()
    }

    Box(modifier = Modifier.fillMaxSize()) {
        // Background Jaipur skyline image
        AsyncImage(
            model = "https://images.unsplash.com/photo-1590050752117-238cb0fb12b1?w=800",
            contentDescription = "Jaipur Skyline",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        // Pink gradient overlay
        Box(
            modifier = Modifier.fillMaxSize().background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xCC8B1A3A), // DeepRose with alpha
                        Color(0xAAE2738E), // PinkPrimary with alpha
                        Color(0xBBC9A84C), // GoldAccent with alpha
                    )
                )
            )
        )

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxSize().padding(40.dp)
        ) {
            Text(
                text = "🏰", fontSize = 96.sp,
                modifier = Modifier.scale(logoScale)
            )
            Spacer(modifier = Modifier.height(24.dp))
            Text(
                text = "Jaipur Tourism",
                fontSize = 42.sp, fontWeight = FontWeight.Bold,
                color = SurfaceWhite, letterSpacing = 2.sp
            )
            Text(
                text = "Companion",
                fontSize = 18.sp, fontWeight = FontWeight.Normal,
                color = SurfaceWhite.copy(alpha = 0.9f), letterSpacing = 1.sp
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "The Pink City — Your Digital Travel Partner",
                fontSize = 13.sp, color = SurfaceWhite.copy(alpha = 0.75f),
                textAlign = TextAlign.Center, lineHeight = 20.sp
            )
            Spacer(modifier = Modifier.height(80.dp))
            Text(
                text = "PADHARO MHARE DES",
                fontSize = 13.sp, letterSpacing = 4.sp,
                color = PinkLight.copy(alpha = 0.9f),
                fontWeight = FontWeight.Bold
            )
        }
    }
}
