package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AccessibilityNew
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.Calculate
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Extension
import androidx.compose.material.icons.rounded.FormatListNumbered
import androidx.compose.material.icons.rounded.LocalFlorist
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.Pets
import androidx.compose.material.icons.rounded.PlayCircle
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Spellcheck
import androidx.compose.material.icons.rounded.Translate
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.components.ProthomTopBar
import com.example.ui.theme.AmberSoft
import com.example.ui.theme.AmberWarm
import com.example.ui.theme.BerryPurple
import com.example.ui.theme.BerryPurpleSoft
import com.example.ui.theme.LeafGreen
import com.example.ui.theme.LeafGreenSoft
import com.example.ui.theme.LotusPink
import com.example.ui.theme.LotusPinkSoft
import com.example.ui.theme.MarigoldContainer
import com.example.ui.theme.MarigoldGold
import com.example.ui.theme.PeacockLight
import com.example.ui.theme.PeacockTeal
import com.example.ui.theme.RoyalIndigo
import com.example.ui.theme.RoyalIndigoSoft
import com.example.ui.theme.SaffronContainer
import com.example.ui.theme.SaffronPrimary
import com.example.ui.theme.SkyBlue
import com.example.ui.theme.SkyBlueSoft
import com.example.ui.viewmodel.MainAppUiState

data class HomeDashboardModule(
    val id: String,
    val titleBn: String,
    val titleEn: String,
    val badgeText: String,
    val icon: ImageVector,
    val accent: Color,
    val containerColor: Color,
    val route: String
)

@Composable
fun HomeScreen(
    uiState: MainAppUiState,
    onNavigate: (String) -> Unit,
    onOpenParentMode: () -> Unit
) {
    val modules = listOf(
        HomeDashboardModule("bengali", "বাংলা শিক্ষা", "Bengali Alphabet", "অ–ঔ • ক–ঁ", Icons.Rounded.Translate, SaffronPrimary, SaffronContainer, "bengali_alphabet"),
        HomeDashboardModule("english", "English Learning", "A–Z Alphabet", "A–Z + বাংলা অর্থ", Icons.Rounded.Spellcheck, RoyalIndigo, RoyalIndigoSoft, "english_alphabet"),
        HomeDashboardModule("numbers", "সংখ্যা শিক্ষা", "Numbers 1–100", "১–১০০ ও 1–100", Icons.Rounded.FormatListNumbered, PeacockTeal, PeacockLight, "numbers"),
        HomeDashboardModule("math", "গণিত", "Basic Math", "যোগ • বিয়োগ • ধাঁধা", Icons.Rounded.Calculate, AmberWarm, AmberSoft, "math"),
        HomeDashboardModule("colors_shapes", "রং ও আকৃতি", "Colors & Shapes", "লাল • বৃত্ত • তারা", Icons.Rounded.Palette, LotusPink, LotusPinkSoft, "world/colors"),
        HomeDashboardModule("fruits_flowers", "ফল ও ফুল", "Fruits & Flowers", "আম • পদ্ম • সবজি", Icons.Rounded.LocalFlorist, LeafGreen, LeafGreenSoft, "world/fruits"),
        HomeDashboardModule("animals_birds", "প্রাণী ও পাখি", "Animals & Birds", "বাঘ • ময়ূর • পাখি", Icons.Rounded.Pets, SkyBlue, SkyBlueSoft, "world/animals"),
        HomeDashboardModule("body_parts", "শরীরের অঙ্গ", "Body & World", "চোখ • হাত • প্রকৃতি", Icons.Rounded.AccessibilityNew, BerryPurple, BerryPurpleSoft, "world/body"),
        HomeDashboardModule("stories", "গল্পের বই", "Cultural Stories", "রামায়ণ • গীতা • নীতি", Icons.Rounded.AutoStories, SaffronPrimary, MarigoldContainer, "stories"),
        HomeDashboardModule("poems", "কবিতা", "Poems & Rhymes", "ছড়া • Line Audio", Icons.Rounded.MusicNote, PeacockTeal, PeacockLight, "poems"),
        HomeDashboardModule("videos", "শিক্ষামূলক ভিডিও", "Learning Videos", "অ্যানিমেটেড পাঠ", Icons.Rounded.PlayCircle, LotusPink, LotusPinkSoft, "videos"),
        HomeDashboardModule("games", "Learning Games", "১২টি মজার খেলা", "Tracing • Puzzle", Icons.Rounded.Extension, LeafGreen, LeafGreenSoft, "games"),
        HomeDashboardModule("quiz", "Quiz", "মজার কুইজ", "${uiState.ageGroup.bengaliLabel}", Icons.Rounded.Quiz, RoyalIndigo, RoyalIndigoSoft, "quiz"),
        HomeDashboardModule("progress", "My Learning Progress", "আমার অগ্রগতি", "${uiState.totalStars} ★ তারা", Icons.Rounded.EmojiEvents, MarigoldGold, MarigoldContainer, "progress")
    )

    Scaffold(
        topBar = {
            ProthomTopBar(
                titleBn = "প্রথম শিক্ষা",
                subtitleEn = "${uiState.ageGroup.bengaliLabel} • ${uiState.language.labelBn}",
                starsCount = uiState.totalStars,
                onParentClick = onOpenParentMode
            )
        }
    ) { innerPadding ->
        LazyVerticalGrid(
            columns = GridCells.Adaptive(minSize = 160.dp),
            contentPadding = PaddingValues(
                start = 16.dp,
                end = 16.dp,
                top = innerPadding.calculateTopPadding() + 8.dp,
                bottom = innerPadding.calculateBottomPadding() + 24.dp
            ),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier
                .fillMaxSize()
                .testTag("home_screen")
        ) {
            // Digital Library Spotlight Banner (Full Span)
            item(span = { GridItemSpan(maxLineSpan) }) {
                Card(
                    shape = RoundedCornerShape(26.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.Transparent),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onNavigate("library") }
                        .testTag("open_library_banner")
                ) {
                    Box(
                        modifier = Modifier
                            .background(
                                Brush.horizontalGradient(
                                    listOf(SaffronPrimary, Color(0xFFFF8F00))
                                )
                            )
                            .padding(18.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Image(
                                painter = painterResource(id = R.drawable.img_app_logo),
                                contentDescription = null,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .size(72.dp)
                                    .clip(RoundedCornerShape(18.dp))
                            )
                            Spacer(Modifier.width(14.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Surface(
                                    shape = CircleShape,
                                    color = Color.White.copy(alpha = 0.22f)
                                ) {
                                    Text(
                                        text = "অফলাইন সচিত্র গ্রন্থাগার • Book Library",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = Color.White,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                    )
                                }
                                Spacer(Modifier.height(6.dp))
                                Text(
                                    text = "ডিজিটাল বইয়ের তাক খুলি",
                                    style = MaterialTheme.typography.headlineMedium,
                                    color = Color.White
                                )
                                Text(
                                    text = "পাতা উল্টে পড়ো ও স্পর্শ করে শোনো",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = Color.White.copy(alpha = 0.92f)
                                )
                            }
                            Icon(
                                imageVector = Icons.Rounded.MenuBook,
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier.size(32.dp)
                            )
                        }
                    }
                }
            }

            // All 14 Main Learning Modules
            items(modules, key = { it.id }) { module ->
                Surface(
                    shape = RoundedCornerShape(24.dp),
                    color = module.containerColor.copy(alpha = 0.7f),
                    border = BorderStroke(1.dp, module.accent.copy(alpha = 0.28f)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(148.dp)
                        .clip(RoundedCornerShape(24.dp))
                        .clickable { onNavigate(module.route) }
                        .testTag("home_card_${module.id}")
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(14.dp),
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                shape = CircleShape,
                                color = module.accent,
                                modifier = Modifier.size(44.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        imageVector = module.icon,
                                        contentDescription = module.titleBn,
                                        tint = Color.White,
                                        modifier = Modifier.size(24.dp)
                                    )
                                }
                            }

                            Surface(
                                shape = RoundedCornerShape(50),
                                color = Color.White.copy(alpha = 0.78f)
                            ) {
                                Text(
                                    text = module.badgeText,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = module.accent,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }
                        }

                        Column {
                            Text(
                                text = module.titleBn,
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                color = MaterialTheme.colorScheme.onBackground
                            )
                            if (uiState.language.showEnglish()) {
                                Text(
                                    text = module.titleEn,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
