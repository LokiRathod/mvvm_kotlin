package com.kotfow.domain.repository

import com.kotfow.domain.model.Profile
import com.kotfow.domain.model.User
import kotlinx.coroutines.flow.Flow

interface UserRepository {
    suspend fun getUsersNetworkFirst(): List<User>
    fun observeCachedProfile(): Flow<Profile?>
}
