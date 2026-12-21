package com.notecraft.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.notecraft.model.NotePreview
import com.notecraft.model.SampleNotes
import com.notecraft.ui.components.NoteCraftTopBar
import com.notecraft.ui.components.OrganicWaveBackground
import com.notecraft.ui.theme.*

@Composable
fun FavoritesPinnedScreen(
    onBack: () -> Unit = {},
    onNoteClick: (NotePreview) -> Unit = {}
) {
    var selectedTabIndex by remember { mutableIntStateOf(0) }
    val tabs = listOf("Favorites", "Pinned")

    val displayedNotes = remember(selectedTabIndex) {
        if (selectedTabIndex == 0) {
            SampleNotes.favoritesList.filter { it.isFavorite }
        } else {
            SampleNotes.favoritesList.filter { it.isPinned }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(SurfaceWhite)
    ) {
        OrganicWaveBackground(
            showTopWave = false,
            showBottomWave = true,
            darkBottomWave = true
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
        ) {
            NoteCraftTopBar(title = "Favorites & Pinned", onBackClick = onBack)

            TabRow(
                selectedTabIndex = selectedTabIndex,
                containerColor = SurfaceWhite,
                contentColor = TealPrimary,
                indicator = { tabPositions ->
                    TabRowDefaults.SecondaryIndicator(
                        modifier = Modifier.tabIndicatorOffset(tabPositions[selectedTabIndex]),
                        height = 2.5.dp,
                        color = TealPrimary
                    )
                },
                divider = { HorizontalDivider(color = BorderSoft) }
            ) {
                tabs.forEachIndexed { index, title ->
                    Tab(
                        selected = selectedTabIndex == index,
                        onClick = { selectedTabIndex = index },
                        text = {
                            Text(
                                text = title,
                                fontWeight = if (selectedTabIndex == index) {
                                    FontWeight.Bold
                                } else {
                                    FontWeight.Medium
                                },
                                color = if (selectedTabIndex == index) TealDark else InkMuted
                            )
                        }
                    )
                }
            }

            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 14.dp)
            ) {
                itemsIndexed(displayedNotes) { index, note ->
                    val (icon, bgColor) = when {
                        note.title.contains("Ideas") -> Icons.Rounded.Star to AmberSoft
                        note.title.contains("Design") -> Icons.Rounded.Image to SkySoft
                        else -> Icons.Rounded.PushPin to CoralSoft
                    }

                    FavoriteNoteRow(
                        note = note,
                        icon = icon,
                        iconBg = bgColor,
                        onClick = { onNoteClick(note) }
                    )

                    if (index < displayedNotes.lastIndex) {
                        HorizontalDivider(color = BorderSoft, modifier = Modifier.padding(start = 58.dp))
                    }
                }
            }
        }
    }
}

@Composable
private fun FavoriteNoteRow(
    note: NotePreview,
    icon: ImageVector,
    iconBg: Color,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(44.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(iconBg),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = note.accentColor,
                modifier = Modifier.size(22.dp)
            )
        }
        Spacer(modifier = Modifier.width(14.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = note.title,
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = note.updatedAt,
                style = MaterialTheme.typography.labelSmall
            )
        }
        IconButton(onClick = {}) {
            Icon(
                imageVector = Icons.Rounded.MoreVert,
                contentDescription = "More options",
                tint = InkMuted
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun FavoritesPinnedScreenPreview() {
    NoteCraftTheme {
        FavoritesPinnedScreen()
    }
}
