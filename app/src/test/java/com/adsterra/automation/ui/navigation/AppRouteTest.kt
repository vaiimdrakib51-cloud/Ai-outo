package com.adsterra.automation.ui.navigation

import com.google.common.truth.Truth.assertThat
import org.junit.Test

class AppRouteTest {

    @Test
    fun `all 18 required application routes are distinct`() {
        val routes = listOf(
            AppRoute.Splash,
            AppRoute.Login,
            AppRoute.Register,
            AppRoute.Dashboard,
            AppRoute.AiAutomation,
            AppRoute.FacebookMarketing,
            AppRoute.PinterestMarketing,
            AppRoute.ThreadsMarketing,
            AppRoute.AdsterraIntegration,
            AppRoute.AiContentGenerator,
            AppRoute.CampaignManagement,
            AppRoute.ApprovalCenter,
            AppRoute.ScheduleManager,
            AppRoute.Analytics,
            AppRoute.LiveActivityConsole,
            AppRoute.Notifications,
            AppRoute.Settings,
            AppRoute.SecurityCenter
        )

        assertThat(routes).hasSize(AppRoute.allScreenCount)
        assertThat(routes.toSet()).hasSize(18)
    }
}
