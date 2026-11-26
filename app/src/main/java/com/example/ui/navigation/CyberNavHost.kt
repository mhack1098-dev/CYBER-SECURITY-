package com.example.ui.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Build
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.School
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.core.tr
import com.example.data.content.AcademyCurriculum
import com.example.data.content.ScamAndLabCurriculum
import com.example.ui.screens.AboutUsScreen
import com.example.ui.screens.AcademyDetailScreen
import com.example.ui.screens.AcademyScreen
import com.example.ui.screens.AiAssistantScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.IpInfoScreen
import com.example.ui.screens.LinkCheckerScreen
import com.example.ui.screens.LocationDemoScreen
import com.example.ui.screens.PracticeLabScreen
import com.example.ui.screens.QrScannerScreen
import com.example.ui.screens.ScamAwarenessScreen
import com.example.ui.screens.SettingsScreen
import com.example.ui.screens.ToolsHubScreen
import com.example.ui.viewmodel.CyberViewModel

object Routes {
    const val HOME = "home"
    const val TOOLS = "tools"
    const val ACADEMY = "academy"
    const val AI_ASSISTANT = "ai_assistant"
    const val SETTINGS = "settings"

    const val LINK_CHECKER = "link_checker"
    const val SCAM_AWARENESS = "scam_awareness"
    const val QR_SCANNER = "qr_scanner"
    const val IP_INFO = "ip_info"
    const val LOCATION_DEMO = "location_demo"
    const val ACADEMY_DETAIL = "academy_detail"
    const val PRACTICE_LAB = "practice_lab"
    const val ABOUT_US = "about_us"
}

private data class TopNavItem(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)

@Composable
fun CyberSurakshaApp(
    viewModel: CyberViewModel,
    navController: NavHostController = rememberNavController()
) {
    val settings by viewModel.settings.collectAsStateWithLifecycle()
    val academyProgress by viewModel.academyProgress.collectAsStateWithLifecycle()
    val labProgress by viewModel.labProgress.collectAsStateWithLifecycle()
    val recentScans by viewModel.recentScans.collectAsStateWithLifecycle()
    val chatMessages by viewModel.chatMessages.collectAsStateWithLifecycle()

    val urlInput by viewModel.urlInput.collectAsStateWithLifecycle()
    val isAnalyzingUrl by viewModel.isAnalyzingUrl.collectAsStateWithLifecycle()
    val urlAnalysis by viewModel.urlAnalysis.collectAsStateWithLifecycle()
    val localInterfaces by viewModel.localInterfaces.collectAsStateWithLifecycle()
    val publicIpState by viewModel.publicIpState.collectAsStateWithLifecycle()
    val aiChatState by viewModel.aiChatState.collectAsStateWithLifecycle()
    val statusBanner by viewModel.statusBanner.collectAsStateWithLifecycle()

    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(statusBanner) {
        val message = statusBanner
        if (message != null) {
            snackbarHostState.showSnackbar(message)
            viewModel.dismissStatusBanner()
        }
    }

    val language = settings.language
    val topNavItems = remember(language) {
        listOf(
            TopNavItem(
                route = Routes.HOME,
                label = tr(language, "Home", "Home", "होम"),
                selectedIcon = Icons.Filled.Home,
                unselectedIcon = Icons.Outlined.Home
            ),
            TopNavItem(
                route = Routes.TOOLS,
                label = tr(language, "Tools", "Tools", "टूल्स"),
                selectedIcon = Icons.Filled.Build,
                unselectedIcon = Icons.Outlined.Build
            ),
            TopNavItem(
                route = Routes.ACADEMY,
                label = tr(language, "Academy", "Academy", "अकादमी"),
                selectedIcon = Icons.Filled.School,
                unselectedIcon = Icons.Outlined.School
            ),
            TopNavItem(
                route = Routes.AI_ASSISTANT,
                label = tr(language, "AI Chat", "AI Chat", "AI चैट"),
                selectedIcon = Icons.Filled.AutoAwesome,
                unselectedIcon = Icons.Outlined.AutoAwesome
            ),
            TopNavItem(
                route = Routes.SETTINGS,
                label = tr(language, "Settings", "Settings", "सेटिंग्स"),
                selectedIcon = Icons.Filled.Settings,
                unselectedIcon = Icons.Outlined.Settings
            )
        )
    }

    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val showTopLevelNav = currentRoute in setOf(
        Routes.HOME, Routes.TOOLS, Routes.ACADEMY, Routes.AI_ASSISTANT, Routes.SETTINGS
    )

    fun navigateTopLevel(route: String) {
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useNavRail = maxWidth >= 720.dp

        Scaffold(
            contentWindowInsets = WindowInsets.safeDrawing,
            snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
            bottomBar = {
                if (showTopLevelNav && !useNavRail) {
                    NavigationBar(
                        containerColor = MaterialTheme.colorScheme.surface,
                        tonalElevation = 4.dp
                    ) {
                        topNavItems.forEach { item ->
                            val selected = currentRoute == item.route
                            NavigationBarItem(
                                selected = selected,
                                onClick = { navigateTopLevel(item.route) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                        contentDescription = item.label
                                    )
                                },
                                label = { Text(item.label, maxLines = 1) },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = MaterialTheme.colorScheme.primary,
                                    selectedTextColor = MaterialTheme.colorScheme.primary,
                                    indicatorColor = MaterialTheme.colorScheme.primaryContainer
                                ),
                                modifier = Modifier.testTag("nav_bar_${item.route}")
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (showTopLevelNav && useNavRail) {
                    NavigationRail(
                        containerColor = MaterialTheme.colorScheme.surface
                    ) {
                        topNavItems.forEach { item ->
                            val selected = currentRoute == item.route
                            NavigationRailItem(
                                selected = selected,
                                onClick = { navigateTopLevel(item.route) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                        contentDescription = item.label
                                    )
                                },
                                label = { Text(item.label, maxLines = 1) },
                                colors = NavigationRailItemDefaults.colors(
                                    selectedIconColor = MaterialTheme.colorScheme.primary,
                                    selectedTextColor = MaterialTheme.colorScheme.primary,
                                    indicatorColor = MaterialTheme.colorScheme.primaryContainer
                                ),
                                modifier = Modifier.testTag("nav_rail_${item.route}")
                            )
                        }
                    }
                }

                Box(modifier = Modifier.weight(1f)) {
                    NavHost(
                        navController = navController,
                        startDestination = Routes.HOME
                    ) {
                        composable(Routes.HOME) {
                            val totalModules = remember(language) { AcademyCurriculum.getModules(language).size }
                            val totalChallenges = remember(language) { ScamAndLabCurriculum.getPracticeChallenges(language).size }
                            val completedModules = academyProgress.count { it.completed }
                            val solvedChallenges = labProgress.count { it.solved }
                            val totalXp = labProgress.sumOf { it.xpEarned }

                            HomeScreen(
                                language = language,
                                completedModulesCount = completedModules,
                                totalModulesCount = totalModules,
                                solvedChallengesCount = solvedChallenges,
                                totalChallengesCount = totalChallenges,
                                totalXp = totalXp,
                                onNavigate = { route ->
                                    if (route in setOf(Routes.TOOLS, Routes.ACADEMY, Routes.AI_ASSISTANT, Routes.SETTINGS)) {
                                        navigateTopLevel(route)
                                    } else {
                                        navController.navigate(route)
                                    }
                                }
                            )
                        }

                        composable(Routes.TOOLS) {
                            ToolsHubScreen(
                                language = language,
                                onNavigate = { route -> navController.navigate(route) }
                            )
                        }

                        composable(Routes.ACADEMY) {
                            AcademyScreen(
                                language = language,
                                progressList = academyProgress,
                                onOpenModule = { moduleId ->
                                    navController.navigate("${Routes.ACADEMY_DETAIL}/$moduleId")
                                },
                                onOpenPracticeLab = {
                                    navController.navigate(Routes.PRACTICE_LAB)
                                }
                            )
                        }

                        composable(
                            route = "${Routes.ACADEMY_DETAIL}/{moduleId}",
                            arguments = listOf(navArgument("moduleId") { type = NavType.StringType })
                        ) { entry ->
                            val moduleId = entry.arguments?.getString("moduleId").orEmpty()
                            val isDone = academyProgress.any { it.moduleId == moduleId && it.completed }
                            AcademyDetailScreen(
                                moduleId = moduleId,
                                language = language,
                                isAlreadyCompleted = isDone,
                                onMarkCompleted = { id, quizPassed ->
                                    viewModel.markAcademyModuleCompleted(id, quizPassed)
                                },
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable(Routes.PRACTICE_LAB) {
                            PracticeLabScreen(
                                language = language,
                                labProgress = labProgress,
                                onMarkSolved = { id, xp, hints ->
                                    viewModel.markChallengeSolved(id, xp, hints)
                                },
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable(Routes.LINK_CHECKER) {
                            LinkCheckerScreen(
                                language = language,
                                urlInput = urlInput,
                                isAnalyzing = isAnalyzingUrl,
                                analysisResult = urlAnalysis,
                                recentScans = recentScans,
                                onUrlChange = viewModel::updateUrlInput,
                                onAnalyze = { url -> viewModel.analyzeUrl(url, "LINK_CHECKER") },
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable(Routes.SCAM_AWARENESS) {
                            ScamAwarenessScreen(
                                language = language,
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable(Routes.QR_SCANNER) {
                            QrScannerScreen(
                                language = language,
                                onAnalyzePayload = viewModel::analyzeUrlQuick,
                                onRecordQrScan = viewModel::recordQrScan,
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable(Routes.IP_INFO) {
                            IpInfoScreen(
                                language = language,
                                localInterfaces = localInterfaces,
                                publicIpState = publicIpState,
                                onRefreshLocal = viewModel::refreshLocalInterfaces,
                                onLookupPublicIp = viewModel::lookupConsentedPublicIp,
                                onClearPublicIp = viewModel::clearPublicIpResult,
                                onOpenLocationDemo = { navController.navigate(Routes.LOCATION_DEMO) },
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable(Routes.LOCATION_DEMO) {
                            LocationDemoScreen(
                                language = language,
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable(Routes.AI_ASSISTANT) {
                            AiAssistantScreen(
                                language = language,
                                messages = chatMessages,
                                chatState = aiChatState,
                                onSendMessage = viewModel::sendAiMessage,
                                onClearChat = viewModel::clearChatHistory
                            )
                        }

                        composable(Routes.ABOUT_US) {
                            AboutUsScreen(
                                language = language,
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable(Routes.SETTINGS) {
                            SettingsScreen(
                                language = language,
                                darkTheme = settings.darkTheme,
                                onSelectLanguage = viewModel::setLanguage,
                                onToggleDarkTheme = viewModel::setDarkTheme,
                                onOpenAboutUs = { navController.navigate(Routes.ABOUT_US) },
                                onClearAppData = viewModel::clearAllAppData
                            )
                        }
                    }
                }
            }
        }
    }
}
