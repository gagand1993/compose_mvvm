package com.composemvvm.ui.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.composemvvm.data.util.Resource
import androidx.hilt.navigation.compose.hiltViewModel

@Composable
fun HomeScreen(viewModel: UserViewModel = hiltViewModel()) {

    val state = viewModel.userState.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.fetchUser()
    }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        when (val result = state.value) {
            is Resource.Loading -> {
                CircularProgressIndicator()
            }
            is Resource.Success -> {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(result.data.size) { index ->
                        Text(text = "User: ${result.data[index].name}")
                    }
                }
            }
            is Resource.Error -> {
                Text(text = result.message)
            }
        }
    }
}
