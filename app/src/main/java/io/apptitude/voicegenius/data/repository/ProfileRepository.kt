package io.apptitude.voicegenius.data.repository

import android.content.Context
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton
import timber.log.Timber

@Serializable
data class UserProfile(
    val first_name: String = "",
    val last_name: String = "",
    val member_id: String = "",
    val plan_id: String = "",
    val group_id: String = "",
    val er_visit_copay: String = "",
    val max_out_of_pocket: String = ""
)

@Singleton
class ProfileRepository @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private var cachedProfile: UserProfile? = null

    fun getProfile(): UserProfile {
        if (cachedProfile != null) return cachedProfile!!

        return try {
            val jsonString = context.assets.open("profile.json").bufferedReader().use { it.readText() }
            val profile = Json { ignoreUnknownKeys = true }.decodeFromString<UserProfile>(jsonString)
            cachedProfile = profile
            profile
        } catch (e: Exception) {
            Timber.e(e, "Failed to load profile.json")
            UserProfile() // Return empty profile on failure
        }
    }
}
