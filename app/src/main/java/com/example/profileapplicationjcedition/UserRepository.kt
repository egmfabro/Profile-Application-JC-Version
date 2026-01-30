package com.example.profileapplicationjcedition

class UserRepository {
    fun getUsers(): List<User> {
        return listOf(
            User(1, "Klein Moretti", "The Fool", R.drawable.klein_moretti),
            User(2, "Audrey Hall", "Justice", R.drawable.audrey_hall),
            User(3, "Alger Wilson", "The Hanged Man", R.drawable.alger_wilson),
)
    }
}