package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Brush
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.audio.VoiceUiState
import com.example.data.content.EnglishAlphabetData
import com.example.domain.model.EnglishLetterItem
import com.example.ui.components.LearnedStatusBadge
import com.example.ui.components.ProthomTopBar
import com.example.ui.components.StorybookIllustration
import com.example.ui.components.TouchToSpeakChip
import com.example.ui.theme.DisplayFontFamily
import com.example.ui.theme.LeafGreen
import com.example.ui.theme.PeacockTeal
import com.example.ui.theme.RoyalIndigo
import com.example.ui.theme.RoyalIndigoSoft
import com.example.ui.theme.WarmButtercup
import com.example.ui.viewmodel.MainAppUiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EnglishAlphabetScreen(
    uiState: MainAppUiState,
    voiceState: VoiceUiState,
    onBack: () -> Unit,
    onSpeakItem: (id: String, text: String, isEnglish: Boolean, audioId: String) -> Unit,
    onMarkLearned: (itemId: String) -> Unit,
    onOpenTracing: (glyph: String) -> Unit
) {
    var activeLetter by remember { mutableStateOf<EnglishLetterItem?>(null) }

    Scaffold(
        topBar = {
            ProthomTopBar(
                titleBn = "English Learning • A–Z",
                subtitleEn = "ইংরেজি বর্ণমালা ও বাংলা ব্যাখ্যা",
                onBack = onBack,
                starsCount = uiState.totalStars
            )
        }
    ) { innerPadding ->
        LazyVerticalGrid(
            columns = GridCells.Adaptive(minSize = 108.dp),
            contentPadding = PaddingValues(
                start = 16.dp,
                end = 16.dp,
                top = innerPadding.calculateTopPadding() + 8.dp,
                bottom = innerPadding.calculateBottomPadding() + 24.dp
            ),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier
                .fillMaxSize()
                .testTag("english_alphabet_screen")
        ) {
            items(EnglishAlphabetData.letters, key = { it.id }) { letter ->
                val isLearned = letter.id in uiState.learnedItemIds
                Surface(
                    shape = RoundedCornerShape(22.dp),
                    color = if (isLearned) LeafGreen.copy(alpha = 0.12f) else MaterialTheme.colorScheme.surface,
                    border = BorderStroke(
                        width = if (isLearned) 1.5.dp else 1.dp,
                        color = if (isLearned) LeafGreen else MaterialTheme.colorScheme.outline
                    ),
                    modifier = Modifier
                        .height(126.dp)
                        .clip(RoundedCornerShape(22.dp))
                        .clickable {
                            activeLetter = letter
                            onSpeakItem(letter.id, letter.capital, true, letter.audioEnId)
                        }
                        .testTag("en_letter_${letter.capital}")
                ) {
                    Box(modifier = Modifier.fillMaxSize().padding(10.dp)) {
                        if (isLearned) {
                            Icon(
                                imageVector = Icons.Rounded.CheckCircle,
                                contentDescription = "Learned",
                                tint = LeafGreen,
                                modifier = Modifier.align(Alignment.TopEnd).size(18.dp)
                            )
                        }
                        Column(
                            modifier = Modifier.align(Alignment.Center),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "${letter.capital} ${letter.small}",
                                fontFamily = DisplayFontFamily,
                                fontSize = 32.sp,
                                fontWeight = FontWeight.Bold,
                                color = RoyalIndigo
                            )
                            Spacer(Modifier.height(4.dp))
                            Text(
                                text = letter.exampleWordEn.substringBefore(" ("),
                                style = MaterialTheme.typography.labelMedium,
                                maxLines = 1
                            )
                        }
                    }
                }
            }
        }
    }

    activeLetter?.let { letter ->
        val isLearned = letter.id in uiState.learnedItemIds
        ModalBottomSheet(onDismissRequest = { activeLetter = null }) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                        Surface(
                            shape = RoundedCornerShape(24.dp),
                            color = RoyalIndigoSoft,
                            modifier = Modifier
                                .size(86.dp)
                                .clip(RoundedCornerShape(24.dp))
                                .clickable { onSpeakItem("${letter.id}_en", letter.capital, true, letter.audioEnId) }
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    text = "${letter.capital}${letter.small}",
                                    fontFamily = DisplayFontFamily,
                                    fontSize = 40.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = RoyalIndigo
                                )
                            }
                        }
                        Column {
                            Text("English: ${letter.pronunciationEn}", style = MaterialTheme.typography.titleLarge, color = RoyalIndigo)
                            Text("বাংলা উচ্চারণ: ${letter.pronunciationBn}", style = MaterialTheme.typography.titleMedium)
                            Spacer(Modifier.height(4.dp))
                            LearnedStatusBadge(isLearned = isLearned)
                        }
                    }

                    Surface(shape = CircleShape, color = WarmButtercup, modifier = Modifier.size(68.dp)) {
                        StorybookIllustration(visualKey = letter.visualKey, modifier = Modifier.fillMaxSize().padding(10.dp))
                    }
                }

                // English Word Audio
                TouchToSpeakChip(
                    text = letter.exampleWordEn,
                    subtext = "Tap to hear English pronunciation",
                    isSpeakingThis = voiceState.activeElementId == "${letter.id}_word_en",
                    onClick = {
                        onSpeakItem("${letter.id}_word_en", letter.exampleWordEn.substringBefore(" ("), true, letter.audioEnId)
                    },
                    accentColor = RoyalIndigo,
                    modifier = Modifier.fillMaxWidth()
                )

                // Bengali Explanation Audio
                TouchToSpeakChip(
                    text = letter.explanationBn,
                    subtext = letter.exampleWordBn,
                    isSpeakingThis = voiceState.activeElementId == "${letter.id}_exp_bn",
                    onClick = { onSpeakItem("${letter.id}_exp_bn", letter.explanationBn, false, letter.audioBnId) },
                    accentColor = PeacockTeal,
                    modifier = Modifier.fillMaxWidth()
                )

                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                    OutlinedButton(
                        onClick = {
                            val glyph = letter.capital
                            activeLetter = null
                            onOpenTracing(glyph)
                        },
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(Icons.Rounded.Brush, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Trace ${letter.capital}")
                    }
                    Button(
                        onClick = { onMarkLearned(letter.id) },
                        colors = ButtonDefaults.buttonColors(containerColor = if (isLearned) LeafGreen else RoyalIndigo),
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(Icons.Rounded.CheckCircle, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text(if (isLearned) "শেখা হয়েছে ★" else "শিখেছি!")
                    }
                }

                Spacer(Modifier.height(16.dp))
            }
        }
    }
}
