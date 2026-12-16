package com.adsterra.automation.ui.navigation

import kotlinx.serialization.Serializable

sealed interface AppRoute {
    @Serializable data object Splash : AppRoute
    @Serializable data object Login : AppRoute
    @Serializable data object Register : AppRoute
    @Serializable data object Dashboard : AppRoute
    @Serializable data object AiAutomation : AppRoute
    @Serializable data object FacebookMarketing : AppRoute
    @Serializable data object PinterestMarketing : AppRoute
    @Serializable data object ThreadsMarketing : AppRoute
    @Serializable data object AdsterraIntegration : AppRoute
    @Serializable data object AiContentGenerator : AppRoute
    @Serializable data object CampaignManagement : AppRoute
    @Serializable data object ApprovalCenter : AppRoute
    @Serializable data object ScheduleManager : AppRoute
    @Serializable data object Analytics : AppRoute
    @Serializable data object LiveActivityConsole : AppRoute
    @Serializable data object Notifications : AppRoute
    @Serializable data object Settings : AppRoute
    @Serializable data object SecurityCenter : AppRoute

    companion object {
        val allScreenCount: Int = 18
    }
}
