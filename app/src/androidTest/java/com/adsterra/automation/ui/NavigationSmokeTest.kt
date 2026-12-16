package com.adsterra.automation.ui

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import com.adsterra.automation.ui.navigation.AppNavHost
import com.adsterra.automation.ui.theme.AdsterraTheme
import org.junit.Rule
import org.junit.Test

class NavigationSmokeTest {

    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun appNavHost_rendersSplashTitleOnLaunch() {
        composeRule.setContent {
            AdsterraTheme {
                AppNavHost()
            }
        }

        composeRule.onNodeWithText("Adsterra AI Automation Suite").assertIsDisplayed()
    }
}
