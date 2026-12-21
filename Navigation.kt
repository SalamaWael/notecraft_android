package com.notecraft.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.notecraft.ui.screens.*

object NoteCraftRoutes {
    const val SPLASH = "splash"
    const val ONBOARDING = "onboarding"
    const val LOGIN = "login"
    const val SIGN_UP = "sign_up"
    const val HOME = "home"
    const val SMART_SEARCH = "smart_search"
    const val CALENDAR = "calendar"
    const val FAVORITES = "favorites"
    const val RICH_EDITOR = "rich_editor"
    const val CHECKLIST_EDITOR = "checklist_editor"
}

@Composable
fun NoteCraftNavGraph(
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = NoteCraftRoutes.SPLASH
    ) {
        composable(NoteCraftRoutes.SPLASH) {
            SplashScreen(
                onFinished = {
                    navController.navigate(NoteCraftRoutes.ONBOARDING) {
                        popUpTo(NoteCraftRoutes.SPLASH) { inclusive = true }
                    }
                }
            )
        }

        composable(NoteCraftRoutes.ONBOARDING) {
            OnboardingScreen(
                onSkip = { navController.navigate(NoteCraftRoutes.LOGIN) },
                onNext = { navController.navigate(NoteCraftRoutes.LOGIN) }
            )
        }

        composable(NoteCraftRoutes.LOGIN) {
            LoginScreen(
                onSignIn = {
                    navController.navigate(NoteCraftRoutes.HOME) {
                        popUpTo(NoteCraftRoutes.LOGIN) { inclusive = true }
                    }
                },
                onNavigateToSignUp = { navController.navigate(NoteCraftRoutes.SIGN_UP) }
            )
        }

        composable(NoteCraftRoutes.SIGN_UP) {
            SignUpScreen(
                onBack = { navController.popBackStack() },
                onSignUp = {
                    navController.navigate(NoteCraftRoutes.HOME) {
                        popUpTo(NoteCraftRoutes.SIGN_UP) { inclusive = true }
                    }
                },
                onNavigateToSignIn = { navController.popBackStack() }
            )
        }

        composable(NoteCraftRoutes.HOME) {
            HomeScreen(
                onSearchClick = { navController.navigate(NoteCraftRoutes.SMART_SEARCH) },
                onPinnedSeeAll = { navController.navigate(NoteCraftRoutes.FAVORITES) },
                onNoteClick = { noteId ->
                    if (noteId == "shopping-list") {
                        navController.navigate(NoteCraftRoutes.CHECKLIST_EDITOR)
                    } else {
                        navController.navigate(NoteCraftRoutes.RICH_EDITOR)
                    }
                },
                onCalendarTab = { navController.navigate(NoteCraftRoutes.CALENDAR) },
                onNewNote = { navController.navigate(NoteCraftRoutes.RICH_EDITOR) }
            )
        }

        composable(NoteCraftRoutes.SMART_SEARCH) {
            SmartSearchScreen(
                onBack = { navController.popBackStack() },
                onApplyFilters = { _, _, _, _ -> navController.popBackStack() }
            )
        }

        composable(NoteCraftRoutes.CALENDAR) {
            CalendarScreen(
                onBack = { navController.popBackStack() },
                onHomeTab = { navController.navigate(NoteCraftRoutes.HOME) },
                onNewNote = { navController.navigate(NoteCraftRoutes.RICH_EDITOR) }
            )
        }

        composable(NoteCraftRoutes.FAVORITES) {
            FavoritesPinnedScreen(
                onBack = { navController.popBackStack() },
                onNoteClick = { navController.navigate(NoteCraftRoutes.RICH_EDITOR) }
            )
        }

        composable(NoteCraftRoutes.RICH_EDITOR) {
            RichNoteEditorScreen(
                onBack = { navController.popBackStack() },
                onSave = { _, _ -> navController.popBackStack() },


                onOpenChecklist = { navController.navigate(NoteCraftRoutes.CHECKLIST_EDITOR) }
            )
        }

        composable(NoteCraftRoutes.CHECKLIST_EDITOR) {
            ChecklistEditorScreen(
                onBack = { navController.popBackStack() },
                onSave = { navController.popBackStack() }
            )
        }
    }
}
