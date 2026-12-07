package com.example.testapp.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.testapp.domain.PostsRepository

@Composable
fun App(repository: PostsRepository) {
    Scaffold { innerPadding ->
        AppNavigation(repository = repository, modifier = Modifier.padding(innerPadding))
    }
}
