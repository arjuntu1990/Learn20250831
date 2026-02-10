package com.arjuntu90.learn20250831.ui.features

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.arjuntu90.learn20250831.R
import com.arjuntu90.learn20250831.domain.Translation
import com.arjuntu90.learn20250831.ui.AppListItem
import com.arjuntu90.learn20250831.ui.MessageScreen
import com.arjuntu90.learn20250831.ui.main.TranslationsViewModel

@Composable
fun TranslationsScreen(
    onTranslationClick: (Translation) -> Unit,
    modifier: Modifier = Modifier,
    translationsViewModel: TranslationsViewModel = hiltViewModel()
) {
    val translations = translationsViewModel.translations.observeAsState()
    val isLoading = translationsViewModel.isLoading.observeAsState()
    val error = translationsViewModel.error.observeAsState()

    when {
        isLoading.value == true -> {
            MessageScreen(stringResource(R.string.loading), modifier)
        }

        !translations.value.isNullOrEmpty() -> {
            LazyColumn(modifier = modifier.padding(vertical = 8.dp)) {
                items(translations.value!!) { translation ->
                    AppListItem(translation.name, {
                        onTranslationClick(translation)
                    })
                }
            }
        }

        error.value != null -> {
            MessageScreen("Error: ${error.value}", modifier)
        }
    }
}