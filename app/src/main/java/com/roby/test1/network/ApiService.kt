package com.roby.test1.network

import com.roby.test1.model.User
import retrofit2.http.GET
interface ApiService {
    @GET("users")
    suspend fun getUsers() : List<User>
}