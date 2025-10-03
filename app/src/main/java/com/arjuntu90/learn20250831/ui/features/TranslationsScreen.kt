package com.arjuntu90.learn20250831.ui.features

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.arjuntu90.learn20250831.ui.main.MainViewModel


@Composable
fun TranslationsScreen(
    modifier: Modifier = Modifier,
    mainViewModel: MainViewModel = hiltViewModel()
) {
    val translations = mainViewModel.translations.observeAsState()
    val isLoading = mainViewModel.isLoading.observeAsState()
    val error = mainViewModel.error.observeAsState()

    LaunchedEffect(key1 = Unit) {
        mainViewModel.getTranslations()
    }

    when {
        isLoading.value == true -> {
            Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(text = "Loading...")
            }
        }

        !translations.value.isNullOrEmpty() -> {
            LazyColumn(modifier = modifier.padding(vertical = 8.dp)) {
                items(translations.value!!) { translation ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 8.dp),
                        onClick = {

                        }
                    ) {
                        Text(text = translation.name, modifier = Modifier.padding(16.dp))
                    }
                }
            }
        }

        error.value != null -> {
            Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(text = "Error: ${error.value}")
            }
        }
    }
}