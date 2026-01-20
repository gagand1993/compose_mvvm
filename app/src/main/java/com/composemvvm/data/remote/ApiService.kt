package com.composemvvm.data.remote

import com.composemvvm.data.remote.dto.UserResponse
import retrofit2.Response
import retrofit2.http.GET


interface ApiService {
    @GET("users")
    suspend fun getUser(): Response<List<UserResponse>>
}
