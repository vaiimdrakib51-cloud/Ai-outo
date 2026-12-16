package com.adsterra.automation.data.local

import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.RoomDatabase
import androidx.room.Upsert
import com.adsterra.automation.domain.model.ActivityLogEntry
import com.adsterra.automation.domain.model.Campaign
import com.adsterra.automation.domain.model.CampaignStatus
import com.adsterra.automation.domain.model.SocialPlatform
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "campaigns")
data class CachedCampaignEntity(
    @PrimaryKey val id: String,
    val uid: String,
    val name: String,
    val platform: String,
    val status: String,
    val landingUrl: String,
    val targetAudience: String,
    val updatedAtMillis: Long
) {
    fun toDomain(): Campaign = Campaign(
        id = id,
        uid = uid,
        name = name,
        platform = runCatching { SocialPlatform.valueOf(platform) }.getOrDefault(SocialPlatform.FACEBOOK),
        status = runCatching { CampaignStatus.valueOf(status) }.getOrDefault(CampaignStatus.DRAFT),
        landingUrl = landingUrl,
        targetAudience = targetAudience,
        updatedAtMillis = updatedAtMillis
    )

    companion object {
        fun fromDomain(campaign: Campaign): CachedCampaignEntity = CachedCampaignEntity(
            id = campaign.id,
            uid = campaign.uid,
            name = campaign.name,
            platform = campaign.platform.name,
            status = campaign.status.name,
            landingUrl = campaign.landingUrl,
            targetAudience = campaign.targetAudience,
            updatedAtMillis = campaign.updatedAtMillis
        )
    }
}

@Entity(tableName = "activity_logs")
data class CachedActivityLogEntity(
    @PrimaryKey val id: String,
    val uid: String,
    val platform: String,
    val taskName: String,
    val status: String,
    val details: String,
    val campaignId: String?,
    val timestampMillis: Long
) {
    fun toDomain(): ActivityLogEntry = ActivityLogEntry(
        id = id,
        uid = uid,
        platform = platform,
        taskName = taskName,
        status = status,
        details = details,
        campaignId = campaignId,
        timestampMillis = timestampMillis
    )
}

@Dao
interface CampaignDao {
    @Query("SELECT * FROM campaigns WHERE uid = :uid ORDER BY updatedAtMillis DESC")
    fun observeByUid(uid: String): Flow<List<CachedCampaignEntity>>

    @Upsert
    suspend fun upsertAll(items: List<CachedCampaignEntity>)

    @Upsert
    suspend fun upsert(item: CachedCampaignEntity)

    @Query("DELETE FROM campaigns WHERE uid = :uid AND id = :id")
    suspend fun deleteById(uid: String, id: String)

    @Query("DELETE FROM campaigns WHERE uid = :uid")
    suspend fun clearForUid(uid: String)
}

@Dao
interface ActivityLogDao {
    @Query("SELECT * FROM activity_logs WHERE uid = :uid ORDER BY timestampMillis DESC LIMIT :limit")
    fun observeByUid(uid: String, limit: Int = 100): Flow<List<CachedActivityLogEntity>>

    @Upsert
    suspend fun upsertAll(items: List<CachedActivityLogEntity>)

    @Query("DELETE FROM activity_logs WHERE uid = :uid")
    suspend fun clearForUid(uid: String)
}

@Database(
    entities = [CachedCampaignEntity::class, CachedActivityLogEntity::class],
    version = 1,
    exportSchema = true
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun campaignDao(): CampaignDao
    abstract fun activityLogDao(): ActivityLogDao
}
