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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.Brush
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.audio.VoiceUiState
import com.example.data.content.BengaliAlphabetData
import com.example.domain.model.BengaliLetterItem
import com.example.domain.model.BengaliSection
import com.example.ui.components.LearnedStatusBadge
import com.example.ui.components.ProthomTopBar
import com.example.ui.components.StorybookIllustration
import com.example.ui.components.TouchToSpeakChip
import com.example.ui.theme.BengaliFontFamily
import com.example.ui.theme.LeafGreen
import com.example.ui.theme.PeacockTeal
import com.example.ui.theme.SaffronContainer
import com.example.ui.theme.SaffronPrimary
import com.example.ui.theme.WarmButtercup
import com.example.ui.viewmodel.MainAppUiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BengaliAlphabetScreen(
    uiState: MainAppUiState,
    voiceState: VoiceUiState,
    onBack: () -> Unit,
    onSpeakItem: (id: String, text: String, audioId: String) -> Unit,
    onMarkLearned: (itemId: String) -> Unit,
    onOpenTracing: (glyph: String) -> Unit,
    onOpenQuiz: () -> Unit
) {
    var selectedSection by remember { mutableStateOf(BengaliSection.VOWELS) }
    var activeLetter by remember { mutableStateOf<BengaliLetterItem?>(null) }

    val items = remember(selectedSection) {
        when (selectedSection) {
            BengaliSection.VOWELS -> BengaliAlphabetData.vowels
            BengaliSection.CONSONANTS -> BengaliAlphabetData.consonants
            BengaliSection.EXTRA_SIGNS -> BengaliAlphabetData.extraSigns
            BengaliSection.VOWEL_SIGNS -> BengaliAlphabetData.vowelSigns
            BengaliSection.PHONETIC_COMBOS -> BengaliAlphabetData.phoneticCombos
        }
    }

    Scaffold(
        topBar = {
            ProthomTopBar(
                titleBn = "বাংলা শিক্ষা • বর্ণমালা",
                subtitleEn = if (uiState.language.showEnglish()) "Bengali Alphabet & Phonetics" else null,
                onBack = onBack,
                starsCount = uiState.totalStars
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = innerPadding.calculateTopPadding())
                .testTag("bengali_alphabet_screen")
        ) {
            // Section tabs
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(BengaliSection.entries) { section ->
                    FilterChip(
                        selected = selectedSection == section,
                        onClick = { selectedSection = section },
                        label = { Text(section.titleBn) },
                        modifier = Modifier.testTag("bn_tab_${section.name}")
                    )
                }
            }

            LazyVerticalGrid(
                columns = GridCells.Adaptive(minSize = 104.dp),
                contentPadding = PaddingValues(
                    start = 16.dp,
                    end = 16.dp,
                    top = 6.dp,
                    bottom = innerPadding.calculateBottomPadding() + 24.dp
                ),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.weight(1f)
            ) {
                items(items, key = { it.id }) { item ->
                    val isLearned = item.id in uiState.learnedItemIds
                    Surface(
                        shape = RoundedCornerShape(22.dp),
                        color = if (isLearned) LeafGreen.copy(alpha = 0.12f) else MaterialTheme.colorScheme.surface,
                        border = BorderStroke(
                            width = if (isLearned) 1.5.dp else 1.dp,
                            color = if (isLearned) LeafGreen else MaterialTheme.colorScheme.outline
                        ),
                        modifier = Modifier
                            .height(124.dp)
                            .clip(RoundedCornerShape(22.dp))
                            .clickable {
                                activeLetter = item
                                onSpeakItem(item.id, item.character, item.audioId)
                            }
                            .testTag("bn_letter_${item.id}")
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
                                    text = item.character,
                                    fontFamily = BengaliFontFamily,
                                    fontSize = 36.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = SaffronPrimary
                                )
                                Spacer(Modifier.height(4.dp))
                                Text(
                                    text = item.exampleWordBn.substringBefore(" /"),
                                    style = MaterialTheme.typography.labelMedium,
                                    maxLines = 1
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    // Detail sheet with individual touch-to-speak, tracing, and quiz!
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
                            color = SaffronContainer,
                            modifier = Modifier
                                .size(86.dp)
                                .clip(RoundedCornerShape(24.dp))
                                .clickable { onSpeakItem("${letter.id}_char", letter.character, letter.audioId) }
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    text = letter.character,
                                    fontFamily = BengaliFontFamily,
                                    fontSize = 48.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = SaffronPrimary
                                )
                            }
                        }
                        Column {
                            Text(letter.pronunciationBn, style = MaterialTheme.typography.headlineMedium)
                            if (uiState.language.showEnglish()) {
                                Text("Phonetics: ${letter.phoneticsEn}", style = MaterialTheme.typography.labelLarge, color = PeacockTeal)
                            }
                            Spacer(Modifier.height(4.dp))
                            LearnedStatusBadge(isLearned = isLearned)
                        }
                    }

                    Surface(
                        shape = CircleShape,
                        color = WarmButtercup,
                        modifier = Modifier.size(68.dp)
                    ) {
                        StorybookIllustration(
                            visualKey = letter.visualKey,
                            modifier = Modifier.fillMaxSize().padding(10.dp),
                            contentDescription = letter.exampleWordBn
                        )
                    }
                }

                // Touch-to-speak chips (word + sentence)
                TouchToSpeakChip(
                    text = letter.exampleWordBn,
                    subtext = if (uiState.language.showEnglish()) letter.exampleMeaningEn else null,
                    isSpeakingThis = voiceState.activeElementId == "${letter.id}_word",
                    onClick = { onSpeakItem("${letter.id}_word", letter.exampleWordBn, letter.audioId) },
                    modifier = Modifier.fillMaxWidth()
                )

                TouchToSpeakChip(
                    text = letter.explanationBn,
                    isSpeakingThis = voiceState.activeElementId == "${letter.id}_exp",
                    onClick = { onSpeakItem("${letter.id}_exp", letter.explanationBn, letter.audioId) },
                    accentColor = PeacockTeal,
                    modifier = Modifier.fillMaxWidth()
                )

                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                    OutlinedButton(
                        onClick = {
                            val target = letter.character
                            activeLetter = null
                            onOpenTracing(target)
                        },
                        modifier = Modifier.weight(1f).testTag("bn_trace_button")
                    ) {
                        Icon(Icons.Rounded.Brush, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("হাতেখড়ি (লিখো)")
                    }

                    Button(
                        onClick = { onMarkLearned(letter.id) },
                        colors = ButtonDefaults.buttonColors(containerColor = if (isLearned) LeafGreen else SaffronPrimary),
                        modifier = Modifier.weight(1f).testTag("bn_learned_button")
                    ) {
                        Icon(Icons.Rounded.CheckCircle, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text(if (isLearned) "শেখা হয়েছে ★" else "শিখেছি!")
                    }
                }

                OutlinedButton(
                    onClick = {
                        activeLetter = null
                        onOpenQuiz()
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(Icons.Rounded.Quiz, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(8.dp))
                    Text("বর্ণ শনাক্তকরণ কুইজ খেলি")
                }

                Spacer(Modifier.height(16.dp))
            }
        }
    }
}
