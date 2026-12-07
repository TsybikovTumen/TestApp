package com.example.testapp.ui.posts.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.testapp.ui.theme.TestAppTheme

@Composable
fun PostItem(
    title: String,
    body: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Card(
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            TitleText(title = title)
            BodyText(body = body)
        }
    }
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun PostItemPreview() {
    TestAppTheme {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            PostItem(
                title = "В субботу откроется книжная ярмарка",
                body = "Во дворе библиотеки соберутся местные издатели. Гости смогут обменяться " +
                    "прочитанными книгами, познакомиться с авторами и записаться на экскурсию по архиву.",
                onClick = {},
            )
            PostItem(
                title = "Новый маршрут вдоль реки",
                body = "Пешеходную дорожку от моста до парка открыли утром.",
                onClick = {},
            )
        }
    }
}
