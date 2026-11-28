package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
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
import com.example.audio.VoiceUiState
import com.example.data.content.WorldVocabularyData
import com.example.domain.model.WorldCategory
import com.example.ui.components.ProthomTopBar
import com.example.ui.components.StorybookIllustration
import com.example.ui.theme.LeafGreen
import com.example.ui.theme.PeacockTeal
import com.example.ui.theme.SaffronPrimary
import com.example.ui.theme.WarmButtercup
import com.example.ui.viewmodel.MainAppUiState

@Composable
fun WorldExplorerScreen(
    initialCategoryId: String,
    uiState: MainAppUiState,
    voiceState: VoiceUiState,
    onBack: () -> Unit,
    onSpeakItem: (id: String, text: String, isEnglish: Boolean) -> Unit,
    onMarkLearned: (id: String) -> Unit
) {
    var selectedCategory by remember(initialCategoryId) {
        mutableStateOf(WorldCategory.entries.find { it.id == initialCategoryId } ?: WorldCategory.COLORS)
    }

    val filteredItems = remember(selectedCategory) {
        WorldVocabularyData.items.filter { it.category == selectedCategory }
    }

    Scaffold(
        topBar = {
            ProthomTopBar(
                titleBn = "${selectedCategory.titleBn} • পরিচিতি",
                subtitleEn = if (uiState.language.showEnglish()) selectedCategory.titleEn else null,
                onBack = onBack,
                starsCount = uiState.totalStars
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = innerPadding.calculateTopPadding())
                .testTag("world_explorer_screen")
        ) {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(WorldCategory.entries) { cat ->
                    FilterChip(
                        selected = selectedCategory == cat,
                        onClick = { selectedCategory = cat },
                        label = { Text(cat.titleBn) },
                        modifier = Modifier.testTag("world_cat_${cat.id}")
                    )
                }
            }

            LazyVerticalGrid(
                columns = GridCells.Adaptive(minSize = 162.dp),
                contentPadding = PaddingValues(
                    start = 16.dp,
                    end = 16.dp,
                    top = 6.dp,
                    bottom = innerPadding.calculateBottomPadding() + 24.dp
                ),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.weight(1f)
            ) {
                items(filteredItems, key = { it.id }) { item ->
                    val isSpeaking = voiceState.activeElementId == item.id
                    val isLearned = item.id in uiState.learnedItemIds
                    Surface(
                        shape = RoundedCornerShape(22.dp),
                        color = if (isSpeaking) SaffronPrimary.copy(alpha = 0.14f) else MaterialTheme.colorScheme.surface,
                        border = BorderStroke(
                            if (isSpeaking) 2.dp else 1.dp,
                            if (isSpeaking) SaffronPrimary else MaterialTheme.colorScheme.outline
                        ),
                        modifier = Modifier
                            .clip(RoundedCornerShape(22.dp))
                            .clickable {
                                onSpeakItem(item.id, "${item.nameBn}। ${item.explanationBn}", false)
                                onMarkLearned(item.id)
                            }
                            .testTag("world_item_${item.id}")
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.Top
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(16.dp),
                                    color = WarmButtercup,
                                    modifier = Modifier.size(64.dp)
                                ) {
                                    StorybookIllustration(
                                        visualKey = item.visualKey,
                                        swatchColor = item.colorValue,
                                        modifier = Modifier.fillMaxSize().padding(8.dp),
                                        contentDescription = item.nameBn
                                    )
                                }
                                if (isLearned) {
                                    Icon(Icons.Rounded.CheckCircle, contentDescription = "Learned", tint = LeafGreen, modifier = Modifier.size(20.dp))
                                } else {
                                    Icon(Icons.AutoMirrored.Rounded.VolumeUp, contentDescription = "Speak", tint = PeacockTeal, modifier = Modifier.size(20.dp))
                                }
                            }

                            Text(item.nameBn, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                            if (uiState.language.showEnglish()) {
                                Text(item.nameEn, style = MaterialTheme.typography.labelLarge, color = PeacockTeal)
                            }
                            Text(
                                text = item.explanationBn,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                minLines = 2
                            )
                        }
                    }
                }
            }
        }
    }
}
