package com.example.testapp.ui.posts

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.testapp.domain.PostsRepository
import com.example.testapp.domain.model.Post
import com.example.testapp.ui.ScreenState
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class PostsScreenViewModel(
    private val repository: PostsRepository,
) : ViewModel() {
    private val _state = MutableStateFlow<ScreenState<List<Post>>>(ScreenState.Loading)
    val state = _state.asStateFlow()

    init {
        updatePosts()
    }

    fun updatePosts() {
        viewModelScope.launch {
            _state.value = ScreenState.Loading
            _state.value = try {
                ScreenState.Content(repository.getAll())
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                ScreenState.Error(e.message.orEmpty())
            }
        }
    }
}
