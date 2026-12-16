package com.adsterra.automation.ui.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Logout
import androidx.compose.material.icons.rounded.Analytics
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Campaign
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Dashboard
import androidx.compose.material.icons.rounded.Forum
import androidx.compose.material.icons.rounded.Hub
import androidx.compose.material.icons.rounded.MonetizationOn
import androidx.compose.material.icons.rounded.Notifications
import androidx.compose.material.icons.rounded.PushPin
import androidx.compose.material.icons.rounded.RocketLaunch
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Security
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.Terminal
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.adsterra.automation.ui.components.StatusBadge
import com.adsterra.automation.ui.screens.auth.LoginScreen
import com.adsterra.automation.ui.screens.auth.RegistrationScreen
import com.adsterra.automation.ui.screens.auth.SplashScreen
import com.adsterra.automation.ui.screens.automation.AiAutomationScreen
import com.adsterra.automation.ui.screens.automation.AiContentGeneratorScreen
import com.adsterra.automation.ui.screens.automation.CampaignManagementScreen
import com.adsterra.automation.ui.screens.dashboard.DashboardScreen
import com.adsterra.automation.ui.screens.integrations.AdsterraIntegrationScreen
import com.adsterra.automation.ui.screens.integrations.FacebookMarketingScreen
import com.adsterra.automation.ui.screens.integrations.PinterestMarketingScreen
import com.adsterra.automation.ui.screens.integrations.ThreadsMarketingScreen
import com.adsterra.automation.ui.screens.system.NotificationsScreen
import com.adsterra.automation.ui.screens.system.SecurityCenterScreen
import com.adsterra.automation.ui.screens.system.SettingsScreen
import com.adsterra.automation.ui.screens.workflow.AnalyticsScreen
import com.adsterra.automation.ui.screens.workflow.ApprovalCenterScreen
import com.adsterra.automation.ui.screens.workflow.LiveActivityConsoleScreen
import com.adsterra.automation.ui.screens.workflow.ScheduleManagerScreen
import com.adsterra.automation.ui.theme.AccentCyan
import com.adsterra.automation.ui.theme.AccentPurple
import com.adsterra.automation.ui.theme.AppGradients
import com.adsterra.automation.ui.theme.GlassBorder
import com.adsterra.automation.ui.theme.NavyBase
import com.adsterra.automation.ui.theme.NavyElevated
import com.adsterra.automation.ui.theme.NavySurface
import com.adsterra.automation.ui.theme.StatusGreen
import com.adsterra.automation.ui.theme.TextPrimary
import com.adsterra.automation.ui.theme.TextSecondary
import kotlinx.coroutines.launch

private data class DrawerNavItem(
    val label: String,
    val icon: ImageVector,
    val route: AppRoute
)

@Composable
fun AppNavHost() {
    val navController = rememberNavController()
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }

    var isDemoMode by rememberSaveable { mutableStateOf(true) }

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    val isAuthScreen = currentDestination?.hasRoute<AppRoute.Splash>() == true ||
        currentDestination?.hasRoute<AppRoute.Login>() == true ||
        currentDestination?.hasRoute<AppRoute.Register>() == true

    val showBottomBar = currentDestination?.hasRoute<AppRoute.Dashboard>() == true ||
        currentDestination?.hasRoute<AppRoute.AiAutomation>() == true ||
        currentDestination?.hasRoute<AppRoute.AiContentGenerator>() == true ||
        currentDestination?.hasRoute<AppRoute.ApprovalCenter>() == true ||
        currentDestination?.hasRoute<AppRoute.LiveActivityConsole>() == true

    fun showToast(message: String) {
        scope.launch {
            snackbarHostState.currentSnackbarData?.dismiss()
            snackbarHostState.showSnackbar(message)
        }
    }

    fun navigateTo(route: AppRoute) {
        scope.launch { drawerState.close() }
        navController.navigate(route) {
            launchSingleTop = true
        }
    }

    val drawerSections: List<Pair<String, List<DrawerNavItem>>> = listOf(
        "Core Workspace" to listOf(
            DrawerNavItem("Dashboard", Icons.Rounded.Dashboard, AppRoute.Dashboard),
            DrawerNavItem("AI Automation", Icons.Rounded.RocketLaunch, AppRoute.AiAutomation),
            DrawerNavItem("AI Content Generator", Icons.Rounded.AutoAwesome, AppRoute.AiContentGenerator),
            DrawerNavItem("Campaign Management", Icons.Rounded.Campaign, AppRoute.CampaignManagement)
        ),
        "Official Integrations" to listOf(
            DrawerNavItem("Adsterra Integration", Icons.Rounded.MonetizationOn, AppRoute.AdsterraIntegration),
            DrawerNavItem("Facebook Marketing", Icons.Rounded.Share, AppRoute.FacebookMarketing),
            DrawerNavItem("Pinterest Marketing", Icons.Rounded.PushPin, AppRoute.PinterestMarketing),
            DrawerNavItem("Threads Marketing", Icons.Rounded.Forum, AppRoute.ThreadsMarketing)
        ),
        "Workflow & Telemetry" to listOf(
            DrawerNavItem("Approval Center", Icons.Rounded.CheckCircle, AppRoute.ApprovalCenter),
            DrawerNavItem("Schedule Manager", Icons.Rounded.Schedule, AppRoute.ScheduleManager),
            DrawerNavItem("Analytics", Icons.Rounded.Analytics, AppRoute.Analytics),
            DrawerNavItem("Live Activity Console", Icons.Rounded.Terminal, AppRoute.LiveActivityConsole)
        ),
        "System & Security" to listOf(
            DrawerNavItem("Notifications", Icons.Rounded.Notifications, AppRoute.Notifications),
            DrawerNavItem("Settings", Icons.Rounded.Settings, AppRoute.Settings),
            DrawerNavItem("Security Center", Icons.Rounded.Security, AppRoute.SecurityCenter)
        )
    )

    ModalNavigationDrawer(
        drawerState = drawerState,
        gesturesEnabled = !isAuthScreen,
        drawerContent = {
            ModalDrawerSheet(
                drawerContainerColor = NavyBase,
                drawerContentColor = TextPrimary
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(16.dp)
                ) {
                    Text(
                        text = "Adsterra AI Suite",
                        style = MaterialTheme.typography.headlineSmall,
                        color = TextPrimary
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    StatusBadge(label = "v1.0 • SUITE WORKSPACE", color = StatusGreen)
                    Spacer(modifier = Modifier.height(16.dp))

                    drawerSections.forEach { (sectionTitle, items) ->
                        HorizontalDivider(color = GlassBorder)
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = sectionTitle,
                            style = MaterialTheme.typography.labelMedium,
                            color = AccentCyan,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                        )
                        items.forEach { item ->
                            NavigationDrawerItem(
                                label = { Text(item.label) },
                                icon = { Icon(item.icon, contentDescription = null) },
                                selected = false,
                                onClick = { navigateTo(item.route) },
                                colors = NavigationDrawerItemDefaults.colors(
                                    unselectedContainerColor = Color.Transparent,
                                    selectedContainerColor = NavyElevated,
                                    unselectedTextColor = TextSecondary,
                                    unselectedIconColor = TextSecondary
                                )
                            )
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                    }

                    HorizontalDivider(color = GlassBorder)
                    Spacer(modifier = Modifier.height(8.dp))
                    NavigationDrawerItem(
                        label = { Text("Sign Out (Preview)") },
                        icon = { Icon(Icons.AutoMirrored.Rounded.Logout, contentDescription = null) },
                        selected = false,
                        onClick = {
                            scope.launch { drawerState.close() }
                            navController.navigate(AppRoute.Login) {
                                popUpTo(navController.graph.id) { inclusive = true }
                            }
                        },
                        colors = NavigationDrawerItemDefaults.colors(
                            unselectedContainerColor = Color.Transparent,
                            unselectedTextColor = TextSecondary,
                            unselectedIconColor = TextSecondary
                        )
                    )
                }
            }
        }
    ) {
        Scaffold(
            containerColor = Color.Transparent,
            snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
            bottomBar = {
                if (showBottomBar) {
                    NavigationBar(containerColor = NavySurface) {
                        val bottomItems = listOf(
                            Triple("Home", Icons.Rounded.Dashboard, AppRoute.Dashboard),
                            Triple("Auto", Icons.Rounded.Hub, AppRoute.AiAutomation),
                            Triple("AI Gen", Icons.Rounded.AutoAwesome, AppRoute.AiContentGenerator),
                            Triple("Approve", Icons.Rounded.CheckCircle, AppRoute.ApprovalCenter),
                            Triple("Console", Icons.Rounded.Terminal, AppRoute.LiveActivityConsole)
                        )
                        bottomItems.forEach { (label, icon, route) ->
                            val selected = currentDestination?.hasRoute(route::class) == true
                            NavigationBarItem(
                                selected = selected,
                                onClick = { navigateTo(route) },
                                icon = { Icon(icon, contentDescription = label) },
                                label = { Text(label, style = MaterialTheme.typography.labelMedium) },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = AccentCyan,
                                    selectedTextColor = AccentCyan,
                                    indicatorColor = AccentPurple.copy(alpha = 0.25f),
                                    unselectedIconColor = TextSecondary,
                                    unselectedTextColor = TextSecondary
                                )
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(AppGradients.ScreenBackground)
                    .padding(bottom = innerPadding.calculateBottomPadding())
            ) {
                NavHost(
                    navController = navController,
                    startDestination = AppRoute.Splash
                ) {
                    composable<AppRoute.Splash> {
                        SplashScreen(
                            onFinished = {
                                navController.navigate(AppRoute.Login) {
                                    popUpTo<AppRoute.Splash> { inclusive = true }
                                }
                            }
                        )
                    }

                    composable<AppRoute.Login> {
                        LoginScreen(
                            onLoginSuccess = {
                                navController.navigate(AppRoute.Dashboard) {
                                    popUpTo<AppRoute.Login> { inclusive = true }
                                }
                            },
                            onNavigateToRegister = { navigateTo(AppRoute.Register) },
                            onShowMessage = ::showToast
                        )
                    }

                    composable<AppRoute.Register> {
                        RegistrationScreen(
                            onRegisterSuccess = {
                                navController.navigate(AppRoute.Dashboard) {
                                    popUpTo<AppRoute.Login> { inclusive = true }
                                }
                            },
                            onBackToLogin = { navController.popBackStack() },
                            onShowMessage = ::showToast
                        )
                    }

                    composable<AppRoute.Dashboard> {
                        DashboardScreen(
                            isDemoMode = isDemoMode,
                            onToggleDemoMode = { isDemoMode = !isDemoMode },
                            onOpenMenu = { scope.launch { drawerState.open() } },
                            onNavigate = ::navigateTo
                        )
                    }

                    composable<AppRoute.AiAutomation> {
                        AiAutomationScreen(
                            onOpenMenu = { scope.launch { drawerState.open() } },
                            onNavigate = ::navigateTo,
                            onShowMessage = ::showToast
                        )
                    }

                    composable<AppRoute.FacebookMarketing> {
                        FacebookMarketingScreen(
                            onBack = { navController.popBackStack() },
                            onNavigate = ::navigateTo,
                            onShowMessage = ::showToast
                        )
                    }

                    composable<AppRoute.PinterestMarketing> {
                        PinterestMarketingScreen(
                            onBack = { navController.popBackStack() },
                            onNavigate = ::navigateTo,
                            onShowMessage = ::showToast
                        )
                    }

                    composable<AppRoute.ThreadsMarketing> {
                        ThreadsMarketingScreen(
                            onBack = { navController.popBackStack() },
                            onNavigate = ::navigateTo,
                            onShowMessage = ::showToast
                        )
                    }

                    composable<AppRoute.AdsterraIntegration> {
                        AdsterraIntegrationScreen(
                            isDemoMode = isDemoMode,
                            onToggleDemoMode = { isDemoMode = !isDemoMode },
                            onBack = { navController.popBackStack() },
                            onShowMessage = ::showToast
                        )
                    }

                    composable<AppRoute.AiContentGenerator> {
                        AiContentGeneratorScreen(
                            onOpenMenu = { scope.launch { drawerState.open() } },
                            onNavigateToApprovals = { navigateTo(AppRoute.ApprovalCenter) },
                            onShowMessage = ::showToast
                        )
                    }

                    composable<AppRoute.CampaignManagement> {
                        CampaignManagementScreen(
                            onBack = { navController.popBackStack() },
                            onNavigate = ::navigateTo,
                            onShowMessage = ::showToast
                        )
                    }

                    composable<AppRoute.ApprovalCenter> {
                        ApprovalCenterScreen(
                            onOpenMenu = { scope.launch { drawerState.open() } },
                            onNavigate = ::navigateTo,
                            onShowMessage = ::showToast
                        )
                    }

                    composable<AppRoute.ScheduleManager> {
                        ScheduleManagerScreen(
                            onBack = { navController.popBackStack() },
                            onShowMessage = ::showToast
                        )
                    }

                    composable<AppRoute.Analytics> {
                        AnalyticsScreen(
                            isDemoMode = isDemoMode,
                            onToggleDemoMode = { isDemoMode = !isDemoMode },
                            onBack = { navController.popBackStack() },
                            onShowMessage = ::showToast
                        )
                    }

                    composable<AppRoute.LiveActivityConsole> {
                        LiveActivityConsoleScreen(
                            onOpenMenu = { scope.launch { drawerState.open() } },
                            onNavigateToNotifications = { navigateTo(AppRoute.Notifications) },
                            onShowMessage = ::showToast
                        )
                    }

                    composable<AppRoute.Notifications> {
                        NotificationsScreen(
                            onBack = { navController.popBackStack() },
                            onShowMessage = ::showToast
                        )
                    }

                    composable<AppRoute.Settings> {
                        SettingsScreen(
                            isDemoMode = isDemoMode,
                            onToggleDemoMode = { isDemoMode = !isDemoMode },
                            onBack = { navController.popBackStack() },
                            onNavigate = ::navigateTo,
                            onShowMessage = ::showToast
                        )
                    }

                    composable<AppRoute.SecurityCenter> {
                        SecurityCenterScreen(
                            onBack = { navController.popBackStack() },
                            onSignedOut = {
                                navController.navigate(AppRoute.Login) {
                                    popUpTo(navController.graph.id) { inclusive = true }
                                }
                            },
                            onShowMessage = ::showToast
                        )
                    }
                }
            }
        }
    }
}
