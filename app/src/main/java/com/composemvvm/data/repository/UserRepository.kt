package com.composemvvm.data.repository

import com.composemvvm.data.remote.ApiService
import com.composemvvm.data.remote.dto.UserResponse
import com.composemvvm.data.util.Resource
import java.io.IOException
import javax.inject.Inject

class UserRepository @Inject constructor(
    private val api: ApiService
) {
    suspend fun getUser(): Resource<List<UserResponse>> {
        return try {
            val response = api.getUser()
            if (response.isSuccessful) {
                Resource.Success(response.body() ?: emptyList())
            } else {
                Resource.Error("Server error: ${response.code()}")
            }
        } catch (e: IOException) {
            Resource.Error("No internet connection")
        } catch (e: Exception) {
            Resource.Error("Something went wrong")
        }
    }
}
