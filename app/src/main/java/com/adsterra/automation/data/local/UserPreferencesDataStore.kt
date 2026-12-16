package com.adsterra.automation.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.adsterra.automation.domain.model.ContentLanguage
import com.adsterra.automation.domain.model.UserPreferences
import com.adsterra.automation.domain.repository.PreferencesRepository
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import java.io.IOException
import javax.inject.Inject
import javax.inject.Singleton

private val Context.userPreferencesDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "adsterra_user_prefs"
)

@Singleton
class UserPreferencesDataStore @Inject constructor(
    @ApplicationContext private val context: Context
) : PreferencesRepository {

    private object Keys {
        val IS_DEMO_MODE = booleanPreferencesKey("is_demo_mode")
        val PUSH_NOTIFICATIONS = booleanPreferencesKey("push_notifications_enabled")
        val DEFAULT_AI_LANGUAGE = stringPreferencesKey("default_ai_language")
        val LAST_SYNC_TIMESTAMP = longPreferencesKey("last_sync_timestamp_millis")
    }

    override val userPreferences: Flow<UserPreferences> = context.userPreferencesDataStore.data
        .catch { exception ->
            if (exception is IOException) {
                emit(emptyPreferences())
            } else {
                throw exception
            }
        }
        .map { prefs ->
            val langName = prefs[Keys.DEFAULT_AI_LANGUAGE] ?: ContentLanguage.ENGLISH.name
            UserPreferences(
                isDemoMode = prefs[Keys.IS_DEMO_MODE] ?: true,
                pushNotificationsEnabled = prefs[Keys.PUSH_NOTIFICATIONS] ?: true,
                defaultAiLanguage = runCatching { ContentLanguage.valueOf(langName) }
                    .getOrDefault(ContentLanguage.ENGLISH),
                lastSyncTimestampMillis = prefs[Keys.LAST_SYNC_TIMESTAMP] ?: 0L
            )
        }

    override suspend fun setDemoMode(enabled: Boolean) {
        context.userPreferencesDataStore.edit { prefs ->
            prefs[Keys.IS_DEMO_MODE] = enabled
        }
    }

    override suspend fun setPushNotifications(enabled: Boolean) {
        context.userPreferencesDataStore.edit { prefs ->
            prefs[Keys.PUSH_NOTIFICATIONS] = enabled
        }
    }

    override suspend fun setDefaultAiLanguage(language: ContentLanguage) {
        context.userPreferencesDataStore.edit { prefs ->
            prefs[Keys.DEFAULT_AI_LANGUAGE] = language.name
        }
    }

    override suspend fun updateLastSyncTimestamp(epochMillis: Long) {
        context.userPreferencesDataStore.edit { prefs ->
            prefs[Keys.LAST_SYNC_TIMESTAMP] = epochMillis
        }
    }
}
