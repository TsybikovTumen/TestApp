package com.example.testapp.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.example.testapp.domain.PostsRepository
import com.example.testapp.ui.postdetails.PostDetailsScreen
import com.example.testapp.ui.postdetails.PostDetailsScreenViewModel
import com.example.testapp.ui.posts.PostsScreen
import com.example.testapp.ui.posts.PostsScreenViewModel
import kotlinx.serialization.Serializable

@Serializable
internal data object PostsRoute : NavKey

@Serializable
internal data class PostDetailsRoute(val postId: Int) : NavKey

@Composable
internal fun AppNavigation(repository: PostsRepository, modifier: Modifier = Modifier) {
    val backStack = rememberNavBackStack(PostsRoute)
    val goBack: () -> Unit = {
        if (backStack.size > 1) backStack.removeAt(backStack.lastIndex)
    }

    NavDisplay(
        backStack = backStack,
        onBack = goBack,
        modifier = modifier,
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator(),
        ),
        entryProvider = entryProvider {
            entry<PostsRoute> {
                PostsScreen(
                    viewModel = viewModel { PostsScreenViewModel(repository) },
                    onPostClick = { id ->
                        if (backStack.last() == PostsRoute) backStack.add(PostDetailsRoute(id))
                    },
                )
            }
            entry<PostDetailsRoute> { route ->
                PostDetailsScreen(
                    viewModel = viewModel { PostDetailsScreenViewModel(repository, route.postId) },
                    onBack = goBack,
                )
            }
        },
    )
}
