package com.example.testapp.ui.postdetails

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.testapp.domain.PostsRepository
import com.example.testapp.domain.model.PostDetails
import com.example.testapp.ui.ScreenState
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class PostDetailsScreenViewModel(
    private val repository: PostsRepository,
    private val postId: Int,
) : ViewModel() {
    private val _state = MutableStateFlow<ScreenState<PostDetails>>(ScreenState.Loading)
    val state = _state.asStateFlow()

    init {
        updatePost()
    }

    fun updatePost() {
        viewModelScope.launch {
            _state.value = ScreenState.Loading
            _state.value = try {
                ScreenState.Content(repository.get(postId))
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                ScreenState.Error(e.message.orEmpty())
            }
        }
    }
}
