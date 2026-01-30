package com.example.profileapplicationjcedition

import retrofit2.http.GET

data class UserNetworkResponse(
    val id: Int,
    val name: String,
    val email: String,
    val company: NetworkCompany
)

data class NetworkCompany(
    val catchPhrase: String
)

interface UserApiService {
    @GET("users")
    suspend fun fetchUsers(): List<UserNetworkResponse>
}