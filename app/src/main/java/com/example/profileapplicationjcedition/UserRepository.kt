package com.example.profileapplicationjcedition

import com.example.profileapplicationjcedition.R
import com.example.profileapplicationjcedition.User
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class UserRepository {
    private val api: UserApiService = Retrofit.Builder()
        .baseUrl("https://jsonplaceholder.typicode.com/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(UserApiService::class.java)

    suspend fun fetchRemoteUsers(): List<User> {
        val originals = listOf(
            User(
                id = 0,
                name = "Klein Moretti",
                bio = "The Fool",
                imageRes = R.drawable.klein_moretti
            ),
            User(
                id = 1,
                name = "Audrey Hall",
                bio = "Justice",
                imageRes = R.drawable.audrey_hall
            ),
            User(
                id = 2,
                name = "Alger Wilson",
                bio = "The Hanged Man",
                imageRes = R.drawable.alger_wilson
            )
        )

        val response = api.fetchUsers()
        val remoteUsers = response.map { networkUser ->
            User(
                id = networkUser.id,
                name = networkUser.name,
                bio = networkUser.company.catchPhrase,
                imageRes = R.drawable.ic_launcher_foreground
            )
        }

        return originals + remoteUsers
    }
}