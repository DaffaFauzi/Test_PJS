package com.example.userlist.data.remote

import com.example.userlist.data.model.UserResponse
import retrofit2.http.GET

interface ApiService {
    @GET("users")
    suspend fun getUsers(): UserResponse
}
