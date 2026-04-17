package com.kotfow.data.repository

import com.kotfow.data.local.SessionDataStore
import com.kotfow.data.remote.api.KotFowApi
import com.kotfow.domain.model.Profile
import com.kotfow.domain.model.User
import com.kotfow.domain.repository.UserRepository
import com.kotfow.utils.retryNetwork
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first

class UserRepositoryImpl @Inject constructor(
    private val api: KotFowApi,
    private val sessionDataStore: SessionDataStore,
) : UserRepository {
    override suspend fun getUsersNetworkFirst(): List<User> {
        val token = sessionDataStore.tokenFlow.first()
            ?: throw IllegalStateException("Not logged in")

        return try {
            val response = retryNetwork { api.getUsers(bearerToken = "Bearer $token") }
            val users = response.users.map {
                User(
                    id = it.id,
                    name = it.name,
                    email = it.email,
                    avatarUrl = it.avatarUrl,
                )
            }
            sessionDataStore.saveUsersCache(users)
            users
        } catch (t: Throwable) {
            sessionDataStore.getCachedUsers()?.takeIf { it.isNotEmpty() } ?: throw t
        }
    }

    override fun observeCachedProfile(): Flow<Profile?> {
        return sessionDataStore.profileFlow
    }
}
