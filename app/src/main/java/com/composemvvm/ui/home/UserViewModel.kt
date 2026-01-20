package com.composemvvm.ui.home

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.composemvvm.data.remote.dto.UserResponse
import com.composemvvm.data.repository.UserRepository
import com.composemvvm.data.util.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class UserViewModel @Inject constructor(
    private val repository: UserRepository
) : ViewModel() {
    // StateFlow to expose the UI state
    private val _userState = MutableStateFlow<Resource<List<UserResponse>>>(Resource.Loading)
    val userState: StateFlow<Resource<List<UserResponse>>> = _userState.asStateFlow()

    fun fetchUser() {
        viewModelScope.launch {
            _userState.value = Resource.Loading  // Show loading
            try {
                val response = repository.getUser() // Fetch user from repo
                _userState.value = response
            } catch (e: Exception) {
                _userState.value = Resource.Error(e.message ?: "Unknown Error")
            }
        }
    }
}
