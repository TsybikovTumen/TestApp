package com.example.testapp.ui.posts

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyGridState
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.testapp.R
import com.example.testapp.domain.model.Post
import com.example.testapp.ui.ScreenStateContent
import com.example.testapp.ui.posts.components.PostItem
import com.example.testapp.ui.theme.TestAppTheme

@Composable
fun PostsScreen(
    viewModel: PostsScreenViewModel,
    onPostClick: (Int) -> Unit,
    modifier: Modifier = Modifier,
    gridState: LazyGridState = rememberLazyGridState(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    ScreenStateContent(state, viewModel::updatePosts, modifier) { posts ->
        PostsGrid(posts = posts, onPostClick = onPostClick, gridState = gridState)
    }
}

@Composable
private fun PostsGrid(
    posts: List<Post>,
    onPostClick: (Int) -> Unit,
    modifier: Modifier = Modifier,
    gridState: LazyGridState = rememberLazyGridState(),
) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        state = gridState,
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item(span = { GridItemSpan(maxLineSpan) }) {
            Text(
                text = stringResource(R.string.posts_title),
                style = MaterialTheme.typography.headlineMedium,
            )
        }
        if (posts.isEmpty()) {
            item(span = { GridItemSpan(maxLineSpan) }) {
                Text(stringResource(R.string.no_posts))
            }
        }
        items(posts, key = { it.id }) { post ->
            PostItem(
                title = post.title,
                body = post.body,
                onClick = { onPostClick(post.id) },
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 480)
@Composable
private fun PostsScreenPreview() {
    TestAppTheme {
        PostsGrid(
            posts = samplePosts,
            onPostClick = {},
        )
    }
}

private val samplePosts = listOf(
    Post(1, 1, "Книжная ярмарка", "В субботу во дворе библиотеки соберутся местные издатели."),
    Post(1, 2, "Прогулка вдоль реки", "Дорожка от старого моста до парка снова открыта."),
    Post(2, 3, "Афиша на выходные", "В музее пройдут две экскурсии по новой выставке."),
    Post(3, 4, "Город на плёнку", "Фотографы покажут, как менялись знакомые улицы за последние двадцать лет."),
    Post(3, 5, "Ночной трамвай", "Первый рейс отправится от вокзала в половине двенадцатого."),
    Post(2, 6, "Открытая мастерская", "В среду керамист покажет, как выточить чашку на гончарном круге."),
    Post(4, 7, "Сад у школы", "Соседи высадили яблони. Осенью здесь появится дорожка для прогулок."),
)
