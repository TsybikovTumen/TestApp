package com.example.testapp.ui.postdetails

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.testapp.domain.model.PostDetails
import com.example.testapp.ui.ScreenState
import com.example.testapp.ui.ScreenStateContent
import com.example.testapp.ui.postdetails.components.BackToPostsButton
import com.example.testapp.ui.postdetails.components.PostDetailsArticle
import com.example.testapp.ui.theme.TestAppTheme

@Composable
fun PostDetailsScreen(
    viewModel: PostDetailsScreenViewModel,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    PostDetailsContent(state, onBack, viewModel::updatePost, modifier)
}

@Composable
private fun PostDetailsContent(
    state: ScreenState<PostDetails>,
    onBack: () -> Unit,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier.fillMaxSize()) {
        BackToPostsButton(onBack = onBack, modifier = Modifier.padding(start = 8.dp))
        ScreenStateContent(state = state, onRetry = onRetry) { post ->
            PostDetailsArticle(post)
        }
    }
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun PostDetailsScreenPreview() {
    TestAppTheme {
        val post = PostDetails(
            id = 1,
            userId = 1,
            title = "Книжная ярмарка",
            body = "В субботу во дворе библиотеки соберутся местные издатели.\n\n" +
                "К полудню откроется стол для обмена книгами. Приносите свою любимую!",
        )
        PostDetailsContent(state = ScreenState.Content(post), onBack = {}, onRetry = {})
    }
}
