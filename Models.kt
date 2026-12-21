package com.notecraft.model

import androidx.compose.ui.graphics.Color
import com.notecraft.ui.theme.AmberAccent
import com.notecraft.ui.theme.CoralAccent
import com.notecraft.ui.theme.LeafGreen
import com.notecraft.ui.theme.SkyAccent

enum class BottomNavTab(val label: String) {
    HOME("Home"),
    FOLDERS("Folders"),
    CALENDAR("Calendar"),
    PROFILE("Profile")
}

data class NotePreview(
    val id: String,
    val title: String,
    val snippet: String,
    val updatedAt: String,
    val accentColor: Color,
    val isPinned: Boolean = false,
    val isFavorite: Boolean = false,
    val hasChecklist: Boolean = false,
    val hasReminder: Boolean = false,
    val hasAttachment: Boolean = false
)

data class ChecklistItem(
    val id: String,
    val text: String,
    val isChecked: Boolean
)

data class CalendarNoteEvent(
    val dayOfMonth: Int,
    val title: String,
    val time: String,
    val dotColor: Color = AmberAccent
)

object SampleNotes {
    val pinnedNote = NotePreview(
        id = "project-plan",
        title = "Project Plan",
        snippet = "Finish the UI design...",
        updatedAt = "2 days ago",
        accentColor = CoralAccent,
        isPinned = true,
        isFavorite = true,
        hasAttachment = true
    )

    val recentNotes = listOf(
        NotePreview(
            id = "study-notes",
            title = "Study Notes",
            snippet = "Chapter 4 summary & diagrams",
            updatedAt = "2h ago",
            accentColor = LeafGreen
        ),
        NotePreview(
            id = "shopping-list",
            title = "Shopping List",
            snippet = "3 / 5 items completed",
            updatedAt = "3h ago",
            accentColor = AmberAccent,
            hasChecklist = true
        )
    )

    val favoritesList = listOf(
        NotePreview(
            id = "my-ideas",
            title = "My Ideas",
            snippet = "App concepts and voice notes",
            updatedAt = "Today",
            accentColor = AmberAccent,
            isFavorite = true
        ),
        NotePreview(
            id = "design-inspiration",
            title = "Design Inspiration",
            snippet = "Botanical teal palettes",
            updatedAt = "Yesterday",
            accentColor = SkyAccent,
            isFavorite = true,
            hasAttachment = true
        ),
        NotePreview(
            id = "project-plan-fav",
            title = "Project Plan",
            snippet = "Finish the UI design...",
            updatedAt = "2 days ago",
            accentColor = CoralAccent,
            isPinned = true,
            isFavorite = true
        )
    )

    val defaultChecklist = listOf(
        ChecklistItem("1", "Buy milk", true),
        ChecklistItem("2", "Get bread", true),
        ChecklistItem("3", "Buy fruits", false),
        ChecklistItem("4", "Buy water", false),
        ChecklistItem("5", "Buy snacks", false)
    )

    val novemberEvents = listOf(
        CalendarNoteEvent(dayOfMonth = 14, title = "Team Meeting", time = "10:00 AM", dotColor = AmberAccent),
        CalendarNoteEvent(dayOfMonth = 18, title = "UI Review", time = "2:30 PM", dotColor = LeafGreen),
        CalendarNoteEvent(dayOfMonth = 24, title = "Sprint Demo", time = "11:00 AM", dotColor = SkyAccent)
    )
}
