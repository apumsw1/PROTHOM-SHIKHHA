package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.content.BengaliAlphabetData
import com.example.data.content.EnglishAlphabetData
import com.example.ui.components.ProthomTopBar
import com.example.ui.theme.LeafGreen
import com.example.ui.theme.MarigoldContainer
import com.example.ui.theme.PeacockTeal
import com.example.ui.theme.RoyalIndigo
import com.example.ui.theme.SaffronPrimary
import com.example.ui.theme.StarGold
import com.example.ui.viewmodel.MainAppUiState

@Composable
fun ProgressScreen(
    uiState: MainAppUiState,
    onBack: () -> Unit
) {
    val learnedBn = uiState.progressList.count { it.category == "bengali" }
    val totalBn = BengaliAlphabetData.allLetters.size
    val learnedEn = uiState.progressList.count { it.category == "english" }
    val totalEn = EnglishAlphabetData.letters.size
    val learnedNum = uiState.progressList.count { it.category == "numbers" }
    val learnedWorld = uiState.progressList.count { it.category == "world" }

    Scaffold(
        topBar = {
            ProthomTopBar(
                titleBn = "আমার শেখার অগ্রগতি",
                subtitleEn = "My Learning Progress & Achievements",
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
            verticalArrangement = Arrangement.spacedBy(14.dp),
            modifier = Modifier
                .fillMaxSize()
                .testTag("progress_screen")
        ) {
            // Certificate / Milestone Banner
            item {
                Surface(
                    shape = RoundedCornerShape(26.dp),
                    color = MarigoldContainer.copy(alpha = 0.78f),
                    border = BorderStroke(1.5.dp, StarGold),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(18.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Icon(Icons.Rounded.EmojiEvents, contentDescription = null, tint = StarGold, modifier = Modifier.size(56.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text("প্রথম শিক্ষা প্রশংসাপত্র ★", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                            Text(
                                text = "মোট অর্জিত তারা: ${uiState.totalStars} ★ • বয়স: ${uiState.ageGroup.bengaliLabel}",
                                style = MaterialTheme.typography.titleMedium,
                                color = SaffronPrimary
                            )
                            val milestone = when {
                                uiState.totalStars >= 30 -> "চ্যাম্পিয়ন শিক্ষার্থী!"
                                uiState.totalStars >= 10 -> "চমৎকার এগিয়ে চলেছ!"
                                else -> "আনন্দের সাথে নতুন কিছু শিখি!"
                            }
                            Text(milestone, style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            }

            // Category Mastery Bars
            item {
                Surface(
                    shape = RoundedCornerShape(22.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                        Text("বিষয়ভিত্তিক অগ্রগতি", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)

                        ProgressRow("বাংলা বর্ণমালা", learnedBn, totalBn, SaffronPrimary)
                        ProgressRow("English Alphabet (A–Z)", learnedEn, totalEn, RoyalIndigo)
                        ProgressRow("সংখ্যা শিক্ষা (১–১০০)", learnedNum, 100, PeacockTeal)
                        ProgressRow("রং, প্রাণী ও বিশ্ব পরিচিতি", learnedWorld, 48, LeafGreen)
                    }
                }
            }

            // Recent Quiz Attempts
            item {
                Text("কুইজের ফলাফল (${uiState.quizAttempts.size})", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            }

            if (uiState.quizAttempts.isEmpty()) {
                item {
                    Surface(shape = RoundedCornerShape(18.dp), color = MaterialTheme.colorScheme.surface, modifier = Modifier.fillMaxWidth()) {
                        Text(
                            text = "এখনও কোনো কুইজ খেলা হয়নি। মজার কুইজ খেলে তারা জিতো!",
                            style = MaterialTheme.typography.bodyLarge,
                            modifier = Modifier.padding(16.dp)
                        )
                    }
                }
            } else {
                items(uiState.quizAttempts.take(5)) { attempt ->
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text("কুইজ (${attempt.ageGroupId} বছর)", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                                Text("সঠিক উত্তর: ${attempt.score} / ${attempt.totalQuestions}", style = MaterialTheme.typography.bodyMedium)
                            }
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Rounded.Star, contentDescription = null, tint = StarGold, modifier = Modifier.size(20.dp))
                                Spacer(Modifier.width(4.dp))
                                Text("${attempt.starsEarned}", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }

            // Bookmarks summary
            if (uiState.bookmarks.isNotEmpty()) {
                item {
                    Text("সংরক্ষিত বুকমার্ক (${uiState.bookmarks.size})", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                }
                items(uiState.bookmarks.take(5)) { bm ->
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.surface,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Rounded.Bookmark, contentDescription = null, tint = SaffronPrimary)
                            Spacer(Modifier.width(8.dp))
                            Text("${bm.pageTitleBn} (পৃষ্ঠা ${bm.pageIndex + 1})", style = MaterialTheme.typography.bodyLarge)
                        }
                    }
                }
            }

            item {
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(top = 8.dp)) {
                    Icon(Icons.Rounded.Verified, contentDescription = null, tint = LeafGreen, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("সব তথ্য অফলাইনে এই ফোনেই সুরক্ষিতভাবে সংরক্ষিত।", style = MaterialTheme.typography.labelMedium)
                }
            }
        }
    }
}

@Composable
private fun ProgressRow(
    label: String,
    done: Int,
    total: Int,
    color: androidx.compose.ui.graphics.Color
) {
    val fraction = (done.toFloat() / total.coerceAtLeast(1).toFloat()).coerceIn(0f, 1f)
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(label, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Medium)
            Text("$done / $total", style = MaterialTheme.typography.labelLarge, color = color)
        }
        LinearProgressIndicator(
            progress = { fraction },
            modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(4.dp)),
            color = color
        )
    }
}
