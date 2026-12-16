package com.adsterra.automation.domain.repository

import com.adsterra.automation.core.common.AppResult
import com.adsterra.automation.domain.model.AuthSession
import com.adsterra.automation.domain.model.Campaign
import com.adsterra.automation.domain.model.ContentLanguage
import com.adsterra.automation.domain.model.UserPreferences
import com.adsterra.automation.domain.model.UserSettings
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    val authState: Flow<AuthSession?>
    val currentSession: AuthSession?

    suspend fun signIn(email: String, password: String): AppResult<AuthSession>
    suspend fun register(fullName: String, email: String, password: String): AppResult<AuthSession>
    suspend fun sendPasswordReset(email: String): AppResult<Unit>
    suspend fun signOut(): AppResult<Unit>
}

interface PreferencesRepository {
    val userPreferences: Flow<UserPreferences>

    suspend fun setDemoMode(enabled: Boolean)
    suspend fun setPushNotifications(enabled: Boolean)
    suspend fun setDefaultAiLanguage(language: ContentLanguage)
    suspend fun updateLastSyncTimestamp(epochMillis: Long)
}

interface CampaignRepository {
    fun observeCampaigns(uid: String): Flow<List<Campaign>>
    suspend fun syncCampaigns(uid: String): AppResult<Unit>
    suspend fun saveCampaign(campaign: Campaign): AppResult<Campaign>
    suspend fun deleteCampaign(uid: String, campaignId: String): AppResult<Unit>

    fun observeUserSettings(uid: String): Flow<UserSettings>
    suspend fun saveUserSettings(settings: UserSettings): AppResult<Unit>
}
