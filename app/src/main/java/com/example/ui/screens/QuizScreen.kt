package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.content.QuizData
import com.example.ui.components.ProthomTopBar
import com.example.ui.components.StorybookIllustration
import com.example.ui.theme.LeafGreen
import com.example.ui.theme.PeacockTeal
import com.example.ui.theme.SaffronPrimary
import com.example.ui.theme.StarGold
import com.example.ui.theme.WarmButtercup
import com.example.ui.viewmodel.MainAppUiState

@Composable
fun QuizScreen(
    uiState: MainAppUiState,
    onBack: () -> Unit,
    onSpeakText: (id: String, text: String, isEnglish: Boolean) -> Unit,
    onRecordQuizAttempt: (category: String, score: Int, total: Int) -> Unit
) {
    val questions = remember(uiState.ageGroup) { QuizData.questionsForAge(uiState.ageGroup) }
    var currentIndex by remember { mutableIntStateOf(0) }
    var score by remember { mutableIntStateOf(0) }
    var selectedOptionId by remember(currentIndex) { mutableStateOf<String?>(null) }
    var quizFinished by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            ProthomTopBar(
                titleBn = "মজার কুইজ • Quiz",
                subtitleEn = "${uiState.ageGroup.bengaliLabel} (${uiState.ageGroup.englishLabel})",
                onBack = onBack,
                starsCount = uiState.totalStars
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(innerPadding)
                .padding(16.dp)
                .testTag("quiz_screen"),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            if (quizFinished) {
                Surface(
                    shape = RoundedCornerShape(28.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                    modifier = Modifier.fillMaxWidth().testTag("quiz_summary_card")
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Icon(Icons.Rounded.EmojiEvents, contentDescription = null, tint = StarGold, modifier = Modifier.size(64.dp))
                        Text("দারুণ চেষ্টা! কুইজ সম্পন্ন হয়েছে", style = MaterialTheme.typography.headlineMedium, textAlign = TextAlign.Center)
                        Text(
                            text = "তোমার স্কোর: $score / ${questions.size}",
                            style = MaterialTheme.typography.headlineLarge,
                            color = SaffronPrimary
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            val stars = when {
                                score == questions.size -> 3
                                score >= (questions.size + 1) / 2 -> 2
                                score > 0 -> 1
                                else -> 0
                            }
                            repeat(3) { idx ->
                                Icon(
                                    imageVector = Icons.Rounded.Star,
                                    contentDescription = null,
                                    tint = if (idx < stars) StarGold else MaterialTheme.colorScheme.outline,
                                    modifier = Modifier.size(36.dp)
                                )
                            }
                        }
                        Text(
                            text = "প্রতিদিন একটু একটু অনুশীলন করলে তুমি আরও ভালো করবে!",
                            style = MaterialTheme.typography.bodyLarge,
                            textAlign = TextAlign.Center,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                            OutlinedButton(
                                onClick = {
                                    currentIndex = 0
                                    score = 0
                                    selectedOptionId = null
                                    quizFinished = false
                                },
                                modifier = Modifier.weight(1f)
                            ) {
                                Icon(Icons.Rounded.Refresh, contentDescription = null)
                                Spacer(Modifier.width(6.dp))
                                Text("আবার খেলি")
                            }
                            Button(
                                onClick = onBack,
                                colors = ButtonDefaults.buttonColors(containerColor = PeacockTeal),
                                modifier = Modifier.weight(1f)
                            ) {
                                Text("সম্পন্ন")
                            }
                        }
                    }
                }
                return@Column
            }

            val q = questions[currentIndex]
            LinearProgressIndicator(
                progress = { (currentIndex + 1).toFloat() / questions.size.toFloat() },
                modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(4.dp)),
                color = SaffronPrimary
            )
            Text(
                text = "প্রশ্ন ${currentIndex + 1} / ${questions.size}",
                style = MaterialTheme.typography.labelLarge,
                color = PeacockTeal
            )

            Surface(
                shape = RoundedCornerShape(24.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    Text(q.promptBn, style = MaterialTheme.typography.headlineMedium)
                    if (uiState.language.showEnglish()) {
                        Text(q.promptEn, style = MaterialTheme.typography.bodyMedium, color = PeacockTeal)
                    }

                    if (!q.audioCueText.isNullOrBlank()) {
                        OutlinedButton(
                            onClick = { onSpeakText("quiz_cue_${q.id}", q.audioCueText, q.audioIsEnglish) },
                            shape = RoundedCornerShape(16.dp)
                        ) {
                            Icon(Icons.AutoMirrored.Rounded.VolumeUp, contentDescription = null)
                            Spacer(Modifier.width(8.dp))
                            Text("প্রশ্ন / ধ্বনি শোনো")
                        }
                    }

                    q.options.forEach { opt ->
                        val isSelected = selectedOptionId == opt.id
                        val isCorrect = opt.id == q.correctOptionId
                        val bgColor = when {
                            selectedOptionId == null -> WarmButtercup
                            isSelected && isCorrect -> LeafGreen
                            isSelected && !isCorrect -> Color(0xFFE53935)
                            isCorrect -> LeafGreen.copy(alpha = 0.72f)
                            else -> MaterialTheme.colorScheme.surfaceVariant
                        }

                        Button(
                            onClick = {
                                if (selectedOptionId == null) {
                                    selectedOptionId = opt.id
                                    if (isCorrect) {
                                        score++
                                        onSpeakText("quiz_ok", "সঠিক উত্তর!", false)
                                    } else {
                                        onSpeakText("quiz_exp", q.explanationBn, false)
                                    }
                                }
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = bgColor,
                                contentColor = if (selectedOptionId != null && (isSelected || isCorrect)) Color.White else MaterialTheme.colorScheme.onBackground
                            ),
                            shape = RoundedCornerShape(18.dp),
                            modifier = Modifier.fillMaxWidth().testTag("quiz_option_${opt.id}")
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                if (opt.visualKey != null) {
                                    Surface(shape = RoundedCornerShape(10.dp), color = Color.White, modifier = Modifier.size(40.dp)) {
                                        StorybookIllustration(opt.visualKey, Modifier.fillMaxSize().padding(4.dp))
                                    }
                                }
                                Text(
                                    text = if (uiState.language.showEnglish() && opt.labelEn != opt.labelBn) "${opt.labelBn} (${opt.labelEn})" else opt.labelBn,
                                    style = MaterialTheme.typography.titleMedium
                                )
                            }
                        }
                    }

                    if (selectedOptionId != null) {
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = if (selectedOptionId == q.correctOptionId) LeafGreen.copy(alpha = 0.14f) else WarmButtercup,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = q.explanationBn,
                                style = MaterialTheme.typography.bodyLarge,
                                modifier = Modifier.padding(12.dp)
                            )
                        }

                        Button(
                            onClick = {
                                if (currentIndex < questions.lastIndex) {
                                    currentIndex++
                                } else {
                                    onRecordQuizAttempt("general_${uiState.ageGroup.id}", score, questions.size)
                                    quizFinished = true
                                }
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = SaffronPrimary),
                            modifier = Modifier.fillMaxWidth().testTag("quiz_next_button")
                        ) {
                            Text(if (currentIndex < questions.lastIndex) "পরের প্রশ্ন →" else "ফলাফল দেখি")
                        }
                    }
                }
            }
        }
    }
}
