package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AirplanemodeActive
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.DirectionsBoat
import androidx.compose.material.icons.rounded.DirectionsBus
import androidx.compose.material.icons.rounded.Eco
import androidx.compose.material.icons.rounded.EmojiNature
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Hearing
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.Pets
import androidx.compose.material.icons.rounded.SelfImprovement
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.Umbrella
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material.icons.rounded.Water
import androidx.compose.material.icons.rounded.WbSunny
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import com.example.ui.theme.AmberWarm
import com.example.ui.theme.BerryPurple
import com.example.ui.theme.GentleCoral
import com.example.ui.theme.LeafGreen
import com.example.ui.theme.LotusPink
import com.example.ui.theme.MarigoldGold
import com.example.ui.theme.PeacockTeal
import com.example.ui.theme.RoyalIndigo
import com.example.ui.theme.SaffronPrimary
import com.example.ui.theme.SkyBlue
import com.example.ui.theme.StarGold

/**
 * Renders crisp, colorful, child-friendly Canvas illustrations & symbolic art
 * matching the exact visualKey of every letter, number, word, shape, and story.
 */
@Composable
fun StorybookIllustration(
    visualKey: String,
    modifier: Modifier = Modifier,
    swatchColor: Color? = null,
    contentDescription: String? = null
) {
    Box(modifier = modifier, contentAlignment = Alignment.Center) {
        when (visualKey) {
            "color_swatch" -> {
                val fill = swatchColor ?: SaffronPrimary
                Canvas(modifier = Modifier.fillMaxSize().padding(6.dp)) {
                    drawCircle(color = fill.copy(alpha = 0.22f), radius = size.minDimension * 0.48f)
                    drawCircle(color = fill, radius = size.minDimension * 0.36f)
                    drawCircle(
                        color = Color.White.copy(alpha = 0.45f),
                        radius = size.minDimension * 0.1f,
                        center = Offset(size.width * 0.38f, size.height * 0.38f)
                    )
                }
            }
            "shape_circle", "circle" -> {
                Canvas(modifier = Modifier.fillMaxSize().padding(8.dp)) {
                    drawCircle(
                        brush = Brush.radialGradient(listOf(StarGold, SaffronPrimary)),
                        radius = size.minDimension * 0.4f
                    )
                }
            }
            "shape_square" -> {
                Canvas(modifier = Modifier.fillMaxSize().padding(10.dp)) {
                    val side = size.minDimension * 0.76f
                    drawRoundRect(
                        color = PeacockTeal,
                        topLeft = Offset((size.width - side) / 2f, (size.height - side) / 2f),
                        size = Size(side, side),
                        cornerRadius = CornerRadius(14f, 14f)
                    )
                }
            }
            "shape_rectangle" -> {
                Canvas(modifier = Modifier.fillMaxSize().padding(10.dp)) {
                    val w = size.width * 0.85f
                    val h = size.height * 0.54f
                    drawRoundRect(
                        color = RoyalIndigo,
                        topLeft = Offset((size.width - w) / 2f, (size.height - h) / 2f),
                        size = Size(w, h),
                        cornerRadius = CornerRadius(14f, 14f)
                    )
                }
            }
            "shape_triangle", "mountain" -> {
                Canvas(modifier = Modifier.fillMaxSize().padding(10.dp)) {
                    val path = Path().apply {
                        moveTo(size.width / 2f, size.height * 0.12f)
                        lineTo(size.width * 0.88f, size.height * 0.86f)
                        lineTo(size.width * 0.12f, size.height * 0.86f)
                        close()
                    }
                    drawPath(path, color = if (visualKey == "mountain") LeafGreen else AmberWarm)
                }
            }
            "shape_oval" -> {
                Canvas(modifier = Modifier.fillMaxSize().padding(10.dp)) {
                    drawOval(
                        color = BerryPurple,
                        topLeft = Offset(size.width * 0.16f, size.height * 0.08f),
                        size = Size(size.width * 0.68f, size.height * 0.84f)
                    )
                }
            }
            "shape_heart" -> {
                Icon(Icons.Rounded.Favorite, contentDescription = contentDescription, tint = LotusPink, modifier = Modifier.fillMaxSize(0.75f))
            }
            "mango" -> {
                Canvas(modifier = Modifier.fillMaxSize().padding(8.dp)) {
                    val cx = size.width * 0.5f
                    val cy = size.height * 0.55f
                    drawOval(
                        brush = Brush.verticalGradient(listOf(MarigoldGold, SaffronPrimary)),
                        topLeft = Offset(cx - size.minDimension * 0.28f, cy - size.minDimension * 0.34f),
                        size = Size(size.minDimension * 0.56f, size.minDimension * 0.68f)
                    )
                    drawOval(
                        color = LeafGreen,
                        topLeft = Offset(cx + 2f, size.height * 0.1f),
                        size = Size(size.minDimension * 0.26f, size.minDimension * 0.15f)
                    )
                }
            }
            "apple", "fruit", "watermelon", "ball" -> {
                Canvas(modifier = Modifier.fillMaxSize().padding(8.dp)) {
                    val c = when (visualKey) {
                        "watermelon" -> LeafGreen
                        "fruit" -> AmberWarm
                        "ball" -> SkyBlue
                        else -> GentleCoral
                    }
                    drawCircle(color = c, radius = size.minDimension * 0.36f, center = Offset(size.width / 2f, size.height * 0.56f))
                    if (visualKey != "ball") {
                        drawOval(
                            color = LeafGreen,
                            topLeft = Offset(size.width * 0.52f, size.height * 0.14f),
                            size = Size(size.minDimension * 0.24f, size.minDimension * 0.14f)
                        )
                    } else {
                        drawLine(Color.White, Offset(size.width * 0.24f, size.height * 0.45f), Offset(size.width * 0.76f, size.height * 0.65f), strokeWidth = 6f)
                    }
                }
            }
            "moon" -> {
                Canvas(modifier = Modifier.fillMaxSize().padding(8.dp)) {
                    drawCircle(color = StarGold, radius = size.minDimension * 0.36f)
                    drawCircle(
                        color = Color(0xFFFFF6E0),
                        radius = size.minDimension * 0.28f,
                        center = Offset(size.width * 0.62f, size.height * 0.42f)
                    )
                }
            }
            "rainbow" -> {
                Canvas(modifier = Modifier.fillMaxSize().padding(8.dp)) {
                    val colors = listOf(GentleCoral, AmberWarm, MarigoldGold, LeafGreen, SkyBlue, BerryPurple)
                    colors.forEachIndexed { idx, col ->
                        val inset = idx * (size.minDimension * 0.06f)
                        drawArc(
                            color = col,
                            startAngle = 180f,
                            sweepAngle = 180f,
                            useCenter = false,
                            topLeft = Offset(inset, size.height * 0.25f + inset),
                            size = Size((size.width - inset * 2).coerceAtLeast(10f), (size.height - inset * 2).coerceAtLeast(10f)),
                            style = Stroke(width = 8f, cap = StrokeCap.Round)
                        )
                    }
                }
            }
            "flower" -> {
                Canvas(modifier = Modifier.fillMaxSize().padding(8.dp)) {
                    val r = size.minDimension * 0.16f
                    val dist = size.minDimension * 0.22f
                    val cx = size.width / 2f
                    val cy = size.height / 2f
                    for (angle in 0 until 360 step 60) {
                        val rad = Math.toRadians(angle.toDouble())
                        drawCircle(
                            color = LotusPink.copy(alpha = 0.85f),
                            radius = r,
                            center = Offset((cx + dist * kotlin.math.cos(rad)).toFloat(), (cy + dist * kotlin.math.sin(rad)).toFloat())
                        )
                    }
                    drawCircle(color = StarGold, radius = r * 0.9f, center = Offset(cx, cy))
                }
            }
            "fish" -> {
                Canvas(modifier = Modifier.fillMaxSize().padding(8.dp)) {
                    val cy = size.height / 2f
                    drawOval(color = SkyBlue, topLeft = Offset(size.width * 0.24f, cy - size.height * 0.22f), size = Size(size.width * 0.56f, size.height * 0.44f))
                    val tail = Path().apply {
                        moveTo(size.width * 0.26f, cy)
                        lineTo(size.width * 0.08f, cy - size.height * 0.18f)
                        lineTo(size.width * 0.08f, cy + size.height * 0.18f)
                        close()
                    }
                    drawPath(tail, color = PeacockTeal)
                    drawCircle(Color.White, radius = 6f, center = Offset(size.width * 0.66f, cy - 6f))
                }
            }
            "star" -> Icon(Icons.Rounded.Star, contentDescription, tint = StarGold, modifier = Modifier.fillMaxSize(0.75f))
            "sun" -> Icon(Icons.Rounded.WbSunny, contentDescription, tint = MarigoldGold, modifier = Modifier.fillMaxSize(0.75f))
            "book" -> Icon(Icons.Rounded.AutoStories, contentDescription, tint = RoyalIndigo, modifier = Modifier.fillMaxSize(0.72f))
            "flute" -> Icon(Icons.Rounded.MusicNote, contentDescription, tint = PeacockTeal, modifier = Modifier.fillMaxSize(0.72f))
            "umbrella" -> Icon(Icons.Rounded.Umbrella, contentDescription, tint = BerryPurple, modifier = Modifier.fillMaxSize(0.72f))
            "boat" -> Icon(Icons.Rounded.DirectionsBoat, contentDescription, tint = SkyBlue, modifier = Modifier.fillMaxSize(0.72f))
            "vehicle" -> Icon(Icons.Rounded.DirectionsBus, contentDescription, tint = SaffronPrimary, modifier = Modifier.fillMaxSize(0.72f))
            "airplane" -> Icon(Icons.Rounded.AirplanemodeActive, contentDescription, tint = SkyBlue, modifier = Modifier.fillMaxSize(0.72f))
            "butterfly", "bee" -> Icon(Icons.Rounded.EmojiNature, contentDescription, tint = AmberWarm, modifier = Modifier.fillMaxSize(0.72f))
            "bird", "peacock" -> Icon(Icons.Rounded.EmojiNature, contentDescription, tint = PeacockTeal, modifier = Modifier.fillMaxSize(0.72f))
            "tiger", "elephant", "deer", "rabbit", "cat", "animal" -> Icon(Icons.Rounded.Pets, contentDescription, tint = SaffronPrimary, modifier = Modifier.fillMaxSize(0.72f))
            "sage" -> Icon(Icons.Rounded.SelfImprovement, contentDescription, tint = SaffronPrimary, modifier = Modifier.fillMaxSize(0.72f))
            "lamp" -> Icon(Icons.Rounded.Lightbulb, contentDescription, tint = StarGold, modifier = Modifier.fillMaxSize(0.72f))
            "leaf", "vegetable", "carrot" -> Icon(Icons.Rounded.Eco, contentDescription, tint = LeafGreen, modifier = Modifier.fillMaxSize(0.72f))
            "river", "rain", "cloud" -> Icon(Icons.Rounded.Water, contentDescription, tint = SkyBlue, modifier = Modifier.fillMaxSize(0.72f))
            "house" -> Icon(Icons.Rounded.Home, contentDescription, tint = AmberWarm, modifier = Modifier.fillMaxSize(0.72f))
            "eye" -> Icon(Icons.Rounded.Visibility, contentDescription, tint = RoyalIndigo, modifier = Modifier.fillMaxSize(0.72f))
            "ear" -> Icon(Icons.Rounded.Hearing, contentDescription, tint = PeacockTeal, modifier = Modifier.fillMaxSize(0.72f))
            "hand", "leg" -> Icon(Icons.Rounded.Favorite, contentDescription, tint = SaffronPrimary, modifier = Modifier.fillMaxSize(0.72f))
            "bow_arrow", "kite", "crown" -> Icon(Icons.Rounded.Star, contentDescription, tint = SaffronPrimary, modifier = Modifier.fillMaxSize(0.72f))
            else -> Icon(Icons.Rounded.AutoStories, contentDescription, tint = SaffronPrimary, modifier = Modifier.size(36.dp))
        }
    }
}
