package com.kotfow.data.local

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import com.kotfow.domain.model.Profile
import com.kotfow.domain.model.User
import com.squareup.moshi.Moshi
import com.squareup.moshi.Types
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

class SessionDataStore @Inject constructor(
    private val dataStore: DataStore<Preferences>,
    private val moshi: Moshi,
) {
    private val profileAdapter = moshi.adapter(Profile::class.java)
    private val usersAdapter = moshi.adapter<List<User>>(
        Types.newParameterizedType(List::class.java, User::class.java),
    )

    val tokenFlow: Flow<String?> = dataStore.data.map { it[Keys.token] }

    val profileFlow: Flow<Profile?> = dataStore.data.map { prefs ->
        prefs[Keys.profileJson]?.let { profileAdapter.fromJson(it) }
    }

    suspend fun saveToken(token: String) {
        dataStore.edit { it[Keys.token] = token }
    }

    suspend fun saveProfile(profile: Profile) {
        val json = profileAdapter.toJson(profile)
        dataStore.edit { it[Keys.profileJson] = json }
    }

    suspend fun saveUsersCache(users: List<User>) {
        val json = usersAdapter.toJson(users)
        dataStore.edit { it[Keys.usersJson] = json }
    }

    suspend fun getCachedUsers(): List<User>? {
        val json = dataStore.data.first()[Keys.usersJson] ?: return null
        return usersAdapter.fromJson(json)
    }

    suspend fun clear() {
        dataStore.edit { prefs ->
            prefs.remove(Keys.token)
            prefs.remove(Keys.profileJson)
            prefs.remove(Keys.usersJson)
        }
    }

    private object Keys {
        val token = stringPreferencesKey("session_token")
        val profileJson = stringPreferencesKey("profile_json")
        val usersJson = stringPreferencesKey("users_json")
    }
}
