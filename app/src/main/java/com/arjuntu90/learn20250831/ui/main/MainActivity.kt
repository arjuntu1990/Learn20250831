package com.arjuntu90.learn20250831.ui.main

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.arjuntu90.learn20250831.ui.BibleApp
import com.arjuntu90.learn20250831.ui.theme.Learn20250831Theme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Learn20250831Theme {
                BibleApp()
            }
        }
    }
}