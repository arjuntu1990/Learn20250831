package com.arjuntu90.translations

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.arjuntu90.model.Translation
import com.arjuntu90.ui.AppListItem
import com.arjuntu90.ui.MessageScreen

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
            MessageScreen(/*stringResource(R.string.loading)*/"Loading", modifier)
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