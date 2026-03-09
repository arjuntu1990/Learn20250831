package com.arjuntu90.chapters

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.arjuntu90.ui.AppListItem
import com.arjuntu90.ui.MessageScreen

@Composable
fun ChaptersScreen(
    onChapterClicked: (String) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: ChaptersViewModel = hiltViewModel<ChaptersViewModel>()
) {
    val chapters = viewModel.chapters.observeAsState()
    val isLoading = viewModel.isLoading.observeAsState()
    val error = viewModel.error.observeAsState()

    when {
        isLoading.value == true -> MessageScreen(stringResource(R.string.loading), modifier)
        !chapters.value.isNullOrEmpty() -> {
            LazyColumn(modifier = modifier) {
                items(chapters.value.orEmpty()) { chapters ->
                    AppListItem(chapters.chapter) { onChapterClicked(chapters.book_id) }
                }
            }
        }

        !error.value.isNullOrEmpty() -> {
            MessageScreen("Error: ${error.value}", modifier)
        }
    }
}