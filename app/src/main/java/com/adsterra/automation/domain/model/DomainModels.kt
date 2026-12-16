package com.adsterra.automation.domain.model

enum class SocialPlatform(val displayName: String) {
    FACEBOOK("Facebook"),
    PINTEREST("Pinterest"),
    THREADS("Threads")
}

enum class ContentLanguage(val displayName: String) {
    ENGLISH("English"),
    BENGALI("বাংলা")
}

enum class CampaignStatus {
    DRAFT,
    READY,
    SCHEDULED,
    PAUSED,
    COMPLETED
}

enum class AutomationMode {
    APPROVAL,
    AUTO_PILOT
}

enum class ApprovalStatus {
    PENDING,
    APPROVED,
    REJECTED
}

data class AuthSession(
    val uid: String,
    val email: String,
    val displayName: String
)

data class UserProfile(
    val uid: String,
    val email: String,
    val displayName: String,
    val createdAtMillis: Long = 0L
)

data class UserPreferences(
    val isDemoMode: Boolean = true,
    val pushNotificationsEnabled: Boolean = true,
    val defaultAiLanguage: ContentLanguage = ContentLanguage.ENGLISH,
    val lastSyncTimestampMillis: Long = 0L
)

data class UserSettings(
    val uid: String,
    val automationMode: AutomationMode = AutomationMode.APPROVAL,
    val masterAutomationEnabled: Boolean = false,
    val emergencyStopActive: Boolean = false,
    val dailyTaskLimit: Int = 5,
    val facebookEnabled: Boolean = true,
    val pinterestEnabled: Boolean = true,
    val threadsEnabled: Boolean = false,
    val duplicatePreventionEnabled: Boolean = true
)

data class Campaign(
    val id: String,
    val uid: String,
    val name: String,
    val platform: SocialPlatform,
    val status: CampaignStatus,
    val landingUrl: String,
    val targetAudience: String,
    val updatedAtMillis: Long
)

data class ActivityLogEntry(
    val id: String,
    val uid: String,
    val platform: String,
    val taskName: String,
    val status: String,
    val details: String,
    val campaignId: String? = null,
    val timestampMillis: Long
)
