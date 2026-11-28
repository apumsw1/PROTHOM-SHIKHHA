package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CloudDone
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Replay
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.content.BookLibraryCatalog
import com.example.data.local.DownloadRecordEntity
import com.example.domain.model.VideoLessonItem
import com.example.ui.components.ProthomTopBar
import com.example.ui.components.StorybookIllustration
import com.example.ui.theme.BengaliFontFamily
import com.example.ui.theme.LeafGreen
import com.example.ui.theme.PeacockTeal
import com.example.ui.theme.SaffronPrimary
import com.example.ui.theme.WarmButtercup
import com.example.ui.viewmodel.MainAppUiState
import kotlinx.coroutines.delay

@Composable
fun VideosScreen(
    uiState: MainAppUiState,
    onBack: () -> Unit,
    onSpeakScene: (id: String, text: String, isEnglish: Boolean) -> Unit,
    onStopVoice: () -> Unit,
    onDownloadVideoPack: (DownloadRecordEntity) -> Unit,
    onMarkWatched: (videoId: String) -> Unit
) {
    val videos = BookLibraryCatalog.videoLessons
    val downloadMap = uiState.downloads.associateBy { it.packId }
    var activeVideo by remember { mutableStateOf<VideoLessonItem?>(null) }

    DisposableEffect(Unit) {
        onDispose { onStopVoice() }
    }

    if (activeVideo != null) {
        val video = activeVideo!!
        var sceneIndex by remember(video.id) { mutableIntStateOf(0) }
        var isPlaying by remember(video.id) { mutableStateOf(true) }

        LaunchedEffect(video.id, sceneIndex, isPlaying) {
            if (isPlaying) {
                val scene = video.scenes[sceneIndex]
                onSpeakScene("vid_${video.id}_$sceneIndex", scene.narrationText, scene.isEnglish)
                delay(4200L)
                if (sceneIndex < video.scenes.lastIndex) {
                    sceneIndex++
                } else {
                    isPlaying = false
                    onMarkWatched(video.id)
                }
            }
        }

        val currentScene = video.scenes[sceneIndex]

        Scaffold(
            topBar = {
                ProthomTopBar(
                    titleBn = video.titleBn,
                    subtitleEn = "অ্যানিমেটেড পাঠ (${sceneIndex + 1}/${video.scenes.size})",
                    onBack = {
                        onStopVoice()
                        activeVideo = null
                    }
                )
            }
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Animated Theater Stage
                Surface(
                    shape = RoundedCornerShape(28.dp),
                    shadowElevation = 6.dp,
                    modifier = Modifier.fillMaxWidth().height(320.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(Brush.verticalGradient(listOf(WarmButtercup, Color(0xFFFFE0B2))))
                            .padding(24.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        AnimatedContent(
                            targetState = currentScene,
                            transitionSpec = { fadeIn(tween(350)) togetherWith fadeOut(tween(250)) },
                            label = "video_scene"
                        ) { scene ->
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(14.dp)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(20.dp)
                                ) {
                                    Text(
                                        text = scene.highlightSymbol,
                                        fontFamily = BengaliFontFamily,
                                        fontSize = 68.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = SaffronPrimary
                                    )
                                    StorybookIllustration(
                                        visualKey = scene.visualKey,
                                        modifier = Modifier.size(110.dp)
                                    )
                                }
                                Text(
                                    text = scene.titleBn,
                                    style = MaterialTheme.typography.headlineMedium,
                                    fontWeight = FontWeight.Bold,
                                    textAlign = TextAlign.Center
                                )
                                Text(
                                    text = scene.captionBn,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = PeacockTeal,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }
                }

                LinearProgressIndicator(
                    progress = { (sceneIndex + 1).toFloat() / video.scenes.size.toFloat() },
                    modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(4.dp)),
                    color = SaffronPrimary
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = {
                            sceneIndex = 0
                            isPlaying = true
                        }
                    ) {
                        Icon(Icons.Rounded.Replay, contentDescription = "Restart")
                    }
                    Spacer(Modifier.width(12.dp))
                    Button(
                        onClick = {
                            isPlaying = !isPlaying
                            if (!isPlaying) onStopVoice()
                        },
                        shape = CircleShape,
                        colors = ButtonDefaults.buttonColors(containerColor = SaffronPrimary),
                        modifier = Modifier.size(64.dp)
                    ) {
                        Icon(
                            imageVector = if (isPlaying) Icons.Rounded.Pause else Icons.Rounded.PlayArrow,
                            contentDescription = if (isPlaying) "Pause" else "Play",
                            modifier = Modifier.size(30.dp)
                        )
                    }
                    Spacer(Modifier.width(12.dp))
                    OutlinedButton(
                        onClick = {
                            sceneIndex = (sceneIndex + 1) % video.scenes.size
                            isPlaying = true
                        }
                    ) {
                        Text("পরের দৃশ্য →")
                    }
                }
            }
        }
        return
    }

    Scaffold(
        topBar = {
            ProthomTopBar(
                titleBn = "শিক্ষামূলক ভিডিও",
                subtitleEn = "Animated Offline Learning Theater",
                onBack = onBack,
                starsCount = uiState.totalStars
            )
        }
    ) { innerPadding ->
        LazyColumn(
            contentPadding = PaddingValues(
                start = 16.dp,
                end = 16.dp,
                top = innerPadding.calculateTopPadding() + 8.dp,
                bottom = innerPadding.calculateBottomPadding() + 24.dp
            ),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxSize().testTag("videos_screen")
        ) {
            items(videos, key = { it.id }) { vid ->
                val record = downloadMap[vid.packId]
                val isDownloaded = record?.status == "COMPLETED"
                Surface(
                    shape = RoundedCornerShape(22.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                    modifier = Modifier.fillMaxWidth().testTag("video_card_${vid.id}")
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
                            Surface(shape = RoundedCornerShape(16.dp), color = WarmButtercup, modifier = Modifier.size(74.dp)) {
                                StorybookIllustration(
                                    visualKey = vid.scenes.first().visualKey,
                                    modifier = Modifier.fillMaxSize().padding(10.dp)
                                )
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text("${vid.categoryTitleBn} • ${vid.durationSeconds} সেকেন্ড", style = MaterialTheme.typography.labelMedium, color = PeacockTeal)
                                Text(vid.titleBn, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                                Text(vid.descriptionBn, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }

                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                            Button(
                                onClick = { activeVideo = vid },
                                colors = ButtonDefaults.buttonColors(containerColor = SaffronPrimary),
                                modifier = Modifier.weight(1f)
                            ) {
                                Icon(Icons.Rounded.PlayArrow, contentDescription = null)
                                Spacer(Modifier.width(6.dp))
                                Text("ভিডিও চালাও")
                            }

                            if (!isDownloaded && record != null) {
                                OutlinedButton(onClick = { onDownloadVideoPack(record) }) {
                                    Icon(Icons.Rounded.Download, contentDescription = "Download")
                                    Spacer(Modifier.width(4.dp))
                                    Text("অফলাইন")
                                }
                            } else {
                                Surface(shape = RoundedCornerShape(12.dp), color = LeafGreen.copy(alpha = 0.14f)) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 10.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Icon(Icons.Rounded.CloudDone, contentDescription = null, tint = LeafGreen, modifier = Modifier.size(16.dp))
                                        Spacer(Modifier.width(4.dp))
                                        Text("Offline", style = MaterialTheme.typography.labelMedium, color = LeafGreen)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
