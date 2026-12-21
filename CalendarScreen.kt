package com.notecraft.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.rounded.ChevronLeft
import androidx.compose.material.icons.rounded.ChevronRight
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.notecraft.model.BottomNavTab
import com.notecraft.model.SampleNotes
import com.notecraft.ui.components.NoteCraftBottomBar
import com.notecraft.ui.components.NoteCraftTopBar
import com.notecraft.ui.theme.*

private val weekdays = listOf("Su", "Mo", "Tu", "We", "Th", "Fr", "Sa")

@Composable
fun CalendarScreen(
    onBack: () -> Unit = {},
    onHomeTab: () -> Unit = {},
    onNewNote: () -> Unit = {}
) {
    var selectedDay by remember { mutableIntStateOf(14) }
    var selectedTab by remember { mutableStateOf(BottomNavTab.CALENDAR) }

    // November 2026 starts on Sunday (30 days)
    val days = (1..30).toList() + listOf(-1, -2, -3, -4, -5) // trailing muted December days
    val eventsForSelectedDay = SampleNotes.novemberEvents.filter { it.dayOfMonth == selectedDay }

    Scaffold(
        containerColor = SurfaceWhite,
        bottomBar = {
            NoteCraftBottomBar(
                selectedTab = selectedTab,
                showCenterAddButton = true,
                onCenterAddClick = onNewNote,
                onTabSelected = { tab ->
                    selectedTab = tab
                    if (tab == BottomNavTab.HOME) onHomeTab()
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(SurfaceWhite)
        ) {
            NoteCraftTopBar(
                title = "Calendar",
                onBackClick = onBack,
                trailingAction = {
                    IconButton(onClick = {}) {
                        Icon(
                            imageVector = Icons.Outlined.Notifications,
                            contentDescription = "Notifications",
                            tint = InkDark
                        )
                    }
                }
            )

            // Month switcher
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = {}) {
                    Icon(Icons.Rounded.ChevronLeft, "Previous month", tint = InkDark)
                }
                Text(
                    text = "November 2026",
                    style = MaterialTheme.typography.titleLarge.copy(fontSize = 17.sp)
                )
                IconButton(onClick = {}) {
                    Icon(Icons.Rounded.ChevronRight, "Next month", tint = InkDark)
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            // Weekday labels
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            ) {
                weekdays.forEach { day ->
                    Text(
                        text = day,
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = InkMuted,
                            fontSize = 12.sp
                        ),
                        textAlign = TextAlign.Center,
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Calendar Grid (5 weeks)
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                days.chunked(7).forEach { week ->
                    Row(modifier = Modifier.fillMaxWidth()) {
                        week.forEach { day ->
                            val isCurrentMonth = day > 0
                            val displayDay = if (isCurrentMonth) day else -day
                            val isSelected = isCurrentMonth && day == selectedDay
                            val hasEvent = isCurrentMonth &&
                                SampleNotes.novemberEvents.any { it.dayOfMonth == day }

                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .aspectRatio(1f)
                                    .padding(3.dp)
                                    .clip(CircleShape)
                                    .background(if (isSelected) TealPrimary else SurfaceWhite)
                                    .clickable(enabled = isCurrentMonth) { selectedDay = day },
                                contentAlignment = Alignment.Center
                            ) {
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Text(
                                        text = displayDay.toString(),
                                        style = MaterialTheme.typography.bodyMedium.copy(
                                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                            color = when {
                                                isSelected -> SurfaceWhite
                                                isCurrentMonth -> InkDark
                                                else -> InkSubtle
                                            }
                                        )
                                    )
                                    if (hasEvent && !isSelected) {
                                        Box(
                                            modifier = Modifier
                                                .padding(top = 2.dp)
                                                .size(4.dp)
                                                .clip(CircleShape)
                                                .background(AmberAccent)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(22.dp))

            Column(modifier = Modifier.padding(horizontal = 20.dp)) {
                Text(
                    text = "Notes on Nov $selectedDay",
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                )
                Spacer(modifier = Modifier.height(12.dp))

                if (eventsForSelectedDay.isEmpty()) {
                    Text(
                        text = "No notes scheduled for this date.",
                        style = MaterialTheme.typography.bodyMedium
                    )
                } else {
                    eventsForSelectedDay.forEach { event ->
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 10.dp),
                            shape = RoundedCornerShape(16.dp),
                            color = FieldFill,
                            border = androidx.compose.foundation.BorderStroke(1.dp, BorderSoft)
                        ) {
                            Row(
                                modifier = Modifier.padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(12.dp)
                                        .clip(CircleShape)
                                        .background(event.dotColor)
                                )
                                Spacer(modifier = Modifier.width(12.dp))
                                Column {
                                    Text(
                                        text = event.title,
                                        style = MaterialTheme.typography.titleMedium.copy(
                                            fontWeight = FontWeight.Bold
                                        )
                                    )
                                    Text(
                                        text = event.time,
                                        style = MaterialTheme.typography.labelSmall
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun CalendarScreenPreview() {
    NoteCraftTheme {
        CalendarScreen()
    }
}
