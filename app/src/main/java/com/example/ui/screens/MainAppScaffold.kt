package com.example.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.PersonOutline
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.credentials.CredentialManager
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.data.auth.signOutWithCleanup
import com.example.data.curriculum.LessonCatalog
import com.example.data.localization.AppStrings
import com.example.data.model.Lesson
import com.example.data.model.UiState
import com.example.service.CrashReporter
import com.example.service.rememberPronunciationPlayer
import com.example.service.rememberSpeechPracticeManager
import com.example.ui.components.LanguagePickerSheet
import com.example.ui.components.PremiumPlanSheet
import com.example.ui.navigation.E5mRoutes
import com.example.ui.viewmodel.E5mViewModel

private enum class AppTab(
    val routeId: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
) {
    HOME(E5mRoutes.ROUTE_HOME, Icons.Rounded.Home, Icons.Outlined.Home),
    LESSONS(E5mRoutes.ROUTE_LESSONS, Icons.Rounded.MenuBook, Icons.Outlined.MenuBook),
    WORDBOOK(E5mRoutes.ROUTE_WORDBOOK, Icons.Rounded.Bookmark, Icons.Outlined.BookmarkBorder),
    PROFILE(E5mRoutes.ROUTE_PROFILE, Icons.Rounded.Person, Icons.Outlined.PersonOutline)
}

@Composable
fun MainAppScaffold(
    viewModel: E5mViewModel,
    userEmail: String?
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val navController = rememberNavController()
    val credentialManager = remember(context) { CredentialManager.create(context) }
    val player = rememberPronunciationPlayer()
    val speechManager = rememberSpeechPracticeManager()
    val snackbarHostState = remember { SnackbarHostState() }

    val activeLanguage by viewModel.activeLanguage.collectAsStateWithLifecycle()
    val profileState by viewModel.profileState.collectAsStateWithLifecycle()
    val progressState by viewModel.progressState.collectAsStateWithLifecycle()
    val savedPhrasesState by viewModel.savedPhrasesState.collectAsStateWithLifecycle()
    val lastCompletion by viewModel.lastCompletion.collectAsStateWithLifecycle()
    val snackbarMessage by viewModel.snackbarMessage.collectAsStateWithLifecycle()

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route ?: E5mRoutes.ROUTE_HOME
    val isLessonRoute = currentRoute.startsWith("lesson/")

    var showLanguageSheet by remember { mutableStateOf(false) }
    var showPremiumSheet by remember { mutableStateOf(false) }
    var previewLessonForSheet by remember { mutableStateOf<Lesson?>(null) }

    val strings = AppStrings.forLanguage(activeLanguage)

    DisposableEffect(navController) {
        val listener = NavController.OnDestinationChangedListener { _, destination, _ ->
            destination.route?.let { route ->
                CrashReporter.setCustomContext("screen", route)
                CrashReporter.logBreadcrumb("Navigated to $route")
            }
        }
        navController.addOnDestinationChangedListener(listener)
        onDispose { navController.removeOnDestinationChangedListener(listener) }
    }

    LaunchedEffect(snackbarMessage) {
        snackbarMessage?.let { msg ->
            snackbarHostState.showSnackbar(msg)
            viewModel.consumeSnackbar()
        }
    }

    val profile = (profileState as? UiState.Success)?.data
    val progressMap = (progressState as? UiState.Success)?.data ?: emptyMap()
    val savedPhrases = (savedPhrasesState as? UiState.Success)?.data ?: emptyList()

    val navigateToTab: (AppTab) -> Unit = { tab ->
        navController.navigate(tab.routeId) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    val openLessonHandler: (Lesson) -> Unit = { lesson ->
        if (lesson.premiumOnly && profile?.hasPremiumAccess != true) {
            previewLessonForSheet = lesson
            showPremiumSheet = true
        } else {
            viewModel.clearLastCompletion()
            speechManager.reset()
            navController.navigate(E5mRoutes.lessonPlayer(lesson.lessonId))
        }
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useRail = maxWidth >= 600.dp && !isLessonRoute

        Scaffold(
            containerColor = MaterialTheme.colorScheme.background,
            snackbarHost = { SnackbarHost(snackbarHostState) },
            contentWindowInsets = WindowInsets.safeDrawing,
            bottomBar = {
                if (!useRail && !isLessonRoute) {
                    NavigationBar(
                        containerColor = MaterialTheme.colorScheme.surface,
                        tonalElevation = 2.dp,
                        windowInsets = WindowInsets.navigationBars
                    ) {
                        AppTab.entries.forEach { tab ->
                            val selected = currentRoute == tab.routeId
                            val label = when (tab) {
                                AppTab.HOME -> strings.navHome
                                AppTab.LESSONS -> strings.navLessons
                                AppTab.WORDBOOK -> strings.navWordbook
                                AppTab.PROFILE -> strings.navProfile
                            }
                            NavigationBarItem(
                                selected = selected,
                                onClick = { navigateToTab(tab) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = label
                                    )
                                },
                                label = { Text(label, maxLines = 1) },
                                modifier = Modifier.testTag("nav_${tab.routeId}")
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(if (isLessonRoute) androidx.compose.foundation.layout.PaddingValues(0.dp) else innerPadding)
            ) {
                if (useRail) {
                    NavigationRail(
                        containerColor = MaterialTheme.colorScheme.surface,
                        modifier = Modifier.fillMaxHeight()
                    ) {
                        AppTab.entries.forEach { tab ->
                            val selected = currentRoute == tab.routeId
                            val label = when (tab) {
                                AppTab.HOME -> strings.navHome
                                AppTab.LESSONS -> strings.navLessons
                                AppTab.WORDBOOK -> strings.navWordbook
                                AppTab.PROFILE -> strings.navProfile
                            }
                            NavigationRailItem(
                                selected = selected,
                                onClick = { navigateToTab(tab) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = label
                                    )
                                },
                                label = { Text(label, maxLines = 1) },
                                modifier = Modifier.testTag("rail_${tab.routeId}")
                            )
                        }
                    }
                }

                Box(modifier = Modifier.weight(1f).fillMaxHeight()) {
                    if (profileState is UiState.Loading) {
                        CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                    } else {
                        NavHost(
                            navController = navController,
                            startDestination = E5mRoutes.ROUTE_HOME
                        ) {
                            composable(E5mRoutes.ROUTE_HOME) {
                                HomeScreen(
                                    profile = profile,
                                    language = activeLanguage,
                                    lessons = viewModel.lessons,
                                    progressMap = progressMap,
                                    savedPhrases = savedPhrases,
                                    player = player,
                                    onOpenLanguagePicker = { showLanguageSheet = true },
                                    onOpenLesson = openLessonHandler,
                                    onSeeAllLessons = { navigateToTab(AppTab.LESSONS) },
                                    onToggleSavePhrase = viewModel::toggleSavePhrase,
                                    onOpenPremiumSheet = {
                                        previewLessonForSheet = null
                                        showPremiumSheet = true
                                    }
                                )
                            }

                            composable(E5mRoutes.ROUTE_LESSONS) {
                                LessonsScreen(
                                    language = activeLanguage,
                                    lessons = viewModel.lessons,
                                    progressMap = progressMap,
                                    hasPremium = profile?.hasPremiumAccess == true,
                                    onOpenLanguagePicker = { showLanguageSheet = true },
                                    onOpenLesson = openLessonHandler
                                )
                            }

                            composable(E5mRoutes.ROUTE_WORDBOOK) {
                                WordbookScreen(
                                    language = activeLanguage,
                                    savedPhrases = savedPhrases,
                                    player = player,
                                    onUpdateMastery = viewModel::updatePhraseMastery,
                                    onDeletePhrase = viewModel::deleteSavedPhrase,
                                    onExploreLessons = { navigateToTab(AppTab.LESSONS) }
                                )
                            }

                            composable(E5mRoutes.ROUTE_PROFILE) {
                                ProfileScreen(
                                    profile = profile,
                                    userEmail = userEmail,
                                    language = activeLanguage,
                                    completedLessonsCount = progressMap.values.count { it.completed },
                                    savedPhrasesCount = savedPhrases.size,
                                    onOpenLanguagePicker = { showLanguageSheet = true },
                                    onSelectLevel = viewModel::selectProficiency,
                                    onSelectDailyGoal = viewModel::selectDailyGoal,
                                    onUpdateDisplayName = viewModel::updateDisplayName,
                                    onOpenPremiumSheet = {
                                        previewLessonForSheet = null
                                        showPremiumSheet = true
                                    },
                                    onSignOut = {
                                        player.stop()
                                        speechManager.destroyRecognizer()
                                        signOutWithCleanup(credentialManager, scope)
                                    }
                                )
                            }

                            composable(
                                route = E5mRoutes.ROUTE_LESSON_PLAYER,
                                arguments = listOf(
                                    navArgument(E5mRoutes.ARG_LESSON_ID) { type = NavType.StringType }
                                )
                            ) { backStackEntry ->
                                val lessonId = backStackEntry.arguments?.getString(E5mRoutes.ARG_LESSON_ID).orEmpty()
                                val lesson = LessonCatalog.findLesson(lessonId) ?: viewModel.lessons.first()
                                LessonPlayerScreen(
                                    lesson = lesson,
                                    language = activeLanguage,
                                    savedPhrases = savedPhrases,
                                    player = player,
                                    speechManager = speechManager,
                                    completionResult = lastCompletion,
                                    onToggleSavePhrase = viewModel::toggleSavePhrase,
                                    onCompleteLesson = viewModel::completeLesson,
                                    onExit = {
                                        player.stop()
                                        speechManager.reset()
                                        viewModel.clearLastCompletion()
                                        navController.popBackStack()
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    if (showLanguageSheet) {
        LanguagePickerSheet(
            selectedLanguage = activeLanguage,
            onSelect = viewModel::selectLanguage,
            onDismiss = { showLanguageSheet = false }
        )
    }

    if (showPremiumSheet) {
        PremiumPlanSheet(
            language = activeLanguage,
            previewLesson = previewLessonForSheet,
            player = player,
            onDismiss = { showPremiumSheet = false }
        )
    }
}
