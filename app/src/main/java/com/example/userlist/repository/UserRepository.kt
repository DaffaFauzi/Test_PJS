package com.example.userlist.repository

import com.example.userlist.data.remote.RetrofitInstance

class UserRepository {
    suspend fun getUsers() = RetrofitInstance.api.getUsers()
}
