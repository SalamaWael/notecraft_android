package com.notecraft.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.notecraft.model.BottomNavTab
import com.notecraft.model.SampleNotes
import com.notecraft.ui.components.MountainPreviewArtwork
import com.notecraft.ui.components.NoteCraftBottomBar
import com.notecraft.ui.theme.*

@Composable
fun HomeScreen(
    userName: String = "Khaled",
    onSearchClick: () -> Unit = {},
    onPinnedSeeAll: () -> Unit = {},
    onRecentSeeAll: () -> Unit = {},
    onNoteClick: (String) -> Unit = {},
    onCalendarTab: () -> Unit = {},
    onNewNote: () -> Unit = {}
) {
    var selectedTab by remember { mutableStateOf(BottomNavTab.HOME) }
    val pinned = SampleNotes.pinnedNote

    Scaffold(
        containerColor = CanvasSoft,
        bottomBar = {
            NoteCraftBottomBar(
                selectedTab = selectedTab,
                onTabSelected = { tab ->
                    selectedTab = tab
                    if (tab == BottomNavTab.CALENDAR) onCalendarTab()
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = onNewNote,
                shape = CircleShape,
                containerColor = TealPrimary,
                contentColor = SurfaceWhite,
                modifier = Modifier.size(56.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.Add,
                    contentDescription = "New note",
                    modifier = Modifier.size(28.dp)
                )
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
        ) {
            Spacer(modifier = Modifier.height(10.dp))

            // Top row with back chevron and notification bell
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Rounded.ChevronLeft,
                    contentDescription = "Back",
                    tint = InkDark,
                    modifier = Modifier.size(28.dp)
                )
                IconButton(onClick = {}) {
                    Icon(
                        imageVector = Icons.Outlined.Notifications,
                        contentDescription = "Notifications",
                        tint = TealDark
                    )
                }
            }

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "Hello, $userName 👋",
                style = MaterialTheme.typography.headlineLarge.copy(fontSize = 25.sp)
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = "Keep noting, keep going!",
                style = MaterialTheme.typography.bodyMedium
            )

            Spacer(modifier = Modifier.height(18.dp))

            // Search bar trigger
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(SurfaceWhite)
                    .border(1.dp, BorderSoft, RoundedCornerShape(14.dp))
                    .clickable { onSearchClick() }
                    .padding(horizontal = 14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Rounded.Search,
                    contentDescription = null,
                    tint = InkMuted,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    text = "Search notes...",
                    style = MaterialTheme.typography.bodyLarge.copy(color = InkMuted)
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            SectionHeader(title = "Pinned Notes", onSeeAll = onPinnedSeeAll)
            Spacer(modifier = Modifier.height(12.dp))

            // Featured Pinned Card
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onNoteClick(pinned.id) },
                shape = RoundedCornerShape(18.dp),
                color = SurfaceWhite,
                shadowElevation = 2.dp,
                border = androidx.compose.foundation.BorderStroke(1.dp, BorderSoft)
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.PushPin,
                            contentDescription = null,
                            tint = AmberAccent,
                            modifier = Modifier.size(18.dp)
                        )
                        MountainPreviewArtwork(
                            modifier = Modifier
                                .size(52.dp)
                                .clip(RoundedCornerShape(12.dp))
                        )
                    }
                    Spacer(modifier = Modifier.width(14.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = pinned.title,
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold
                            )
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = pinned.snippet,
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            SectionHeader(title = "Recent Notes", onSeeAll = onRecentSeeAll)
            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                RecentNoteCard(
                    title = "Study Notes",
                    time = "2h ago",
                    icon = Icons.Rounded.MenuBook,
                    iconColor = LeafGreen,
                    iconBg = Color(0xFFE7F5F0),
                    modifier = Modifier.weight(1f),
                    onClick = { onNoteClick("study-notes") }
                )
                RecentNoteCard(
                    title = "Shopping List",
                    time = "3h ago",
                    icon = Icons.Rounded.ShoppingCart,
                    iconColor = AmberAccent,
                    iconBg = AmberSoft,
                    modifier = Modifier.weight(1f),
                    onClick = { onNoteClick("shopping-list") }
                )
            }

            Spacer(modifier = Modifier.height(92.dp))
        }
    }
}

@Composable
private fun SectionHeader(
    title: String,
    onSeeAll: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleLarge.copy(fontSize = 17.sp)
        )
        Text(
            text = "See all >",
            style = MaterialTheme.typography.bodyMedium.copy(
                color = TealPrimary,
                fontWeight = FontWeight.SemiBold
            ),
            modifier = Modifier
                .clip(RoundedCornerShape(8.dp))
                .clickable { onSeeAll() }
                .padding(horizontal = 4.dp, vertical = 2.dp)
        )
    }
}

@Composable
private fun RecentNoteCard(
    title: String,
    time: String,
    icon: ImageVector,
    iconColor: Color,
    iconBg: Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Surface(
        modifier = modifier.clickable { onClick() },
        shape = RoundedCornerShape(18.dp),
        color = SurfaceWhite,
        shadowElevation = 2.dp,
        border = androidx.compose.foundation.BorderStroke(1.dp, BorderSoft)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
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
                    tint = iconColor,
                    modifier = Modifier.size(24.dp)
                )
            }
            Spacer(modifier = Modifier.height(14.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = time,
                style = MaterialTheme.typography.labelSmall
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun HomeScreenPreview() {
    NoteCraftTheme {
        HomeScreen()
    }
}
