package com.example.demo.feature.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.demo.core.common.DispatcherProvider
import com.example.demo.core.common.Result
import com.example.demo.core.data.model.User
import com.example.demo.core.data.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val userRepository: UserRepository,
    private val dispatcherProvider: DispatcherProvider
) : ViewModel() {

    private val _users = MutableStateFlow<List<User>>(emptyList())
    val users: StateFlow<List<User>> = _users.asStateFlow()

    private val _pageState = MutableStateFlow<Result<Unit>>(Result.Idle)
    val pageState: StateFlow<Result<Unit>> = _pageState.asStateFlow()

    init {
        loadUsers()
    }

    private fun loadUsers() {
        viewModelScope.launch(dispatcherProvider.io) {
            _pageState.value = Result.Loading
            try {
                val users = userRepository.getUsers(count = 10)
                _users.value = users
                _pageState.value = Result.Success(Unit)
            } catch (e: Exception) {
                _pageState.value = Result.Error(e.message ?: "加载失败")
            }
        }
    }

    fun onRefresh() {
        loadUsers()
    }
}
