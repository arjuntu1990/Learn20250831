package com.arjuntu90.learn20250831.ui.main

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.arjuntu90.learn20250831.ui.features.TranslationsScreen
import com.arjuntu90.learn20250831.ui.theme.Learn20250831Theme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Learn20250831Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    TranslationsScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}