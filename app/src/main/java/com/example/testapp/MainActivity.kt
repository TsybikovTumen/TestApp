package com.example.testapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.testapp.data.PostsRepositoryImpl
import com.example.testapp.data.network.PostsApiService
import com.example.testapp.ui.App
import com.example.testapp.ui.theme.TestAppTheme

class MainActivity : ComponentActivity() {
    private val postsRepository = PostsRepositoryImpl(PostsApiService.api)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TestAppTheme {
                App(repository = postsRepository)
            }
        }
    }
}
