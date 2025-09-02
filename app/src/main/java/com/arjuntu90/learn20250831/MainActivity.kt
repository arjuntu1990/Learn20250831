package com.arjuntu90.learn20250831

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.arjuntu90.learn20250831.ui.theme.Learn20250831Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Learn20250831Theme {
                Scaffold( modifier = Modifier.fillMaxSize() ) { innerPadding ->
                    VersesScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun VersesScreen(modifier: Modifier = Modifier, mainViewModel: MainViewModel = viewModel()) {
    val verses = mainViewModel.verses.observeAsState()
    val isLoading = mainViewModel.isLoading.observeAsState()
    val error = mainViewModel.error.observeAsState()

    LaunchedEffect(key1 = Unit) {
        mainViewModel.fetchVerse()
    }

    when {
        isLoading.value == true -> {
            Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(text = "Loading...")
            }
        }
        error.value != null -> {
            Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(text = "Error: ${error.value}")
            }
        }
        !verses.value.isNullOrEmpty() -> {
            LazyRow(modifier = modifier) {
                items(verses.value!!) { verse ->
                    Text(text = verse.text, modifier = Modifier.padding(horizontal = 8.dp))
                }
            }
        }
    }
}