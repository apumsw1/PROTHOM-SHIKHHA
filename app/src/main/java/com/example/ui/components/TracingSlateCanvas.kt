package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Undo
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.BengaliFontFamily
import com.example.ui.theme.LeafGreen
import com.example.ui.theme.LotusPink
import com.example.ui.theme.SaffronPrimary
import com.example.ui.theme.SkyBlue
import com.example.ui.theme.StarGold

data class ChalkStroke(
    val points: List<Offset>,
    val color: Color,
    val widthPx: Float
)

@Composable
fun TracingSlateCanvas(
    guideGlyph: String,
    modifier: Modifier = Modifier,
    onCompletedPractice: () -> Unit = {}
) {
    val strokes = remember(guideGlyph) { mutableStateListOf<ChalkStroke>() }
    var currentPoints by remember(guideGlyph) { mutableStateOf<List<Offset>>(emptyList()) }
    var selectedColor by remember { mutableStateOf(SaffronPrimary) }
    var strokeWidth by remember { mutableStateOf(16f) }
    var completedFeedback by remember(guideGlyph) { mutableStateOf(false) }

    val palette = listOf(
        SaffronPrimary,
        SkyBlue,
        LeafGreen,
        LotusPink,
        StarGold
    )

    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(12.dp)) {
        // Slate surface with faint dotted guide glyph
        Surface(
            shape = RoundedCornerShape(28.dp),
            color = Color(0xFF1F3A34),
            border = BorderStroke(6.dp, Color(0xFFB87A4B)),
            shadowElevation = 6.dp,
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp)
                .testTag("tracing_slate_canvas")
        ) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(
                    text = guideGlyph,
                    fontFamily = BengaliFontFamily,
                    fontSize = 190.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White.copy(alpha = 0.16f)
                )

                Canvas(
                    modifier = Modifier
                        .fillMaxSize()
                        .pointerInput(guideGlyph, selectedColor, strokeWidth) {
                            detectDragGestures(
                                onDragStart = { offset ->
                                    currentPoints = listOf(offset)
                                },
                                onDrag = { change, _ ->
                                    change.consume()
                                    currentPoints = currentPoints + change.position
                                },
                                onDragEnd = {
                                    if (currentPoints.isNotEmpty()) {
                                        strokes.add(ChalkStroke(currentPoints, selectedColor, strokeWidth))
                                        currentPoints = emptyList()
                                    }
                                }
                            )
                        }
                ) {
                    // Subtle slate guide lines
                    val midY = size.height / 2f
                    drawLine(
                        color = Color.White.copy(alpha = 0.08f),
                        start = Offset(24f, midY),
                        end = Offset(size.width - 24f, midY),
                        strokeWidth = 2f
                    )

                    fun drawStrokeList(pts: List<Offset>, color: Color, width: Float) {
                        if (pts.size < 2) {
                            pts.firstOrNull()?.let { drawCircle(color, width / 2f, it) }
                            return
                        }
                        val path = Path().apply {
                            moveTo(pts.first().x, pts.first().y)
                            for (i in 1 until pts.size) {
                                val prev = pts[i - 1]
                                val curr = pts[i]
                                quadraticTo(prev.x, prev.y, (prev.x + curr.x) / 2f, (prev.y + curr.y) / 2f)
                            }
                            lineTo(pts.last().x, pts.last().y)
                        }
                        drawPath(
                            path = path,
                            color = color,
                            style = Stroke(width = width, cap = StrokeCap.Round, join = StrokeJoin.Round)
                        )
                    }

                    strokes.forEach { s -> drawStrokeList(s.points, s.color, s.widthPx) }
                    if (currentPoints.isNotEmpty()) {
                        drawStrokeList(currentPoints, selectedColor, strokeWidth)
                    }
                }
            }
        }

        // Chalk Color Palette & Controls
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.CenterVertically) {
                palette.forEach { color ->
                    val isSelected = color == selectedColor
                    Box(
                        modifier = Modifier
                            .size(if (isSelected) 38.dp else 32.dp)
                            .clip(CircleShape)
                            .background(color)
                            .clickable { selectedColor = color }
                    ) {
                        if (isSelected) {
                            Box(
                                modifier = Modifier
                                    .align(Alignment.Center)
                                    .size(12.dp)
                                    .clip(CircleShape)
                                    .background(Color.White)
                            )
                        }
                    }
                }
            }

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedButton(
                    onClick = { if (strokes.isNotEmpty()) strokes.removeAt(strokes.lastIndex) },
                    modifier = Modifier.testTag("slate_undo_button")
                ) {
                    Icon(Icons.AutoMirrored.Rounded.Undo, contentDescription = "Undo")
                }
                OutlinedButton(
                    onClick = {
                        strokes.clear()
                        currentPoints = emptyList()
                        completedFeedback = false
                    },
                    modifier = Modifier.testTag("slate_clear_button")
                ) {
                    Icon(Icons.Rounded.DeleteOutline, contentDescription = "Clear")
                }
            }
        }

        Button(
            onClick = {
                if (strokes.isNotEmpty()) {
                    completedFeedback = true
                    onCompletedPractice()
                }
            },
            enabled = strokes.isNotEmpty(),
            colors = ButtonDefaults.buttonColors(containerColor = LeafGreen),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("slate_done_button")
        ) {
            Icon(Icons.Rounded.CheckCircle, contentDescription = null)
            Spacer(Modifier.size(8.dp))
            Text(
                text = if (completedFeedback) "দারুণ হয়েছে! তারা পেয়েছ ★" else "হয়ে গেছে — তারা জিতি!",
                style = MaterialTheme.typography.titleMedium
            )
        }
    }
}
