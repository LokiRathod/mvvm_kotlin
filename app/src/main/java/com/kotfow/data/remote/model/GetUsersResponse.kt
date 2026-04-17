package com.kotfow.data.remote.model

data class GetUsersResponse(
    val users: List<RemoteUser>,
)

data class RemoteUser(
    val id: String,
    val name: String,
    val email: String,
    val avatarUrl: String,
)
