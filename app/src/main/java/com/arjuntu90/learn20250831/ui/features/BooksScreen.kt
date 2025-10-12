package com.arjuntu90.learn20250831.ui.features

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.arjuntu90.learn20250831.R
import com.arjuntu90.learn20250831.ui.AppListItem
import com.arjuntu90.learn20250831.ui.MessageScreen
import com.arjuntu90.learn20250831.ui.main.BooksViewModel

@Composable
fun BooksScreen(
    onBookClicked: (String) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: BooksViewModel = hiltViewModel()
) {
    val books = viewModel.books.observeAsState()
    val isLoading = viewModel.isLoading.observeAsState()
    val error = viewModel.error.observeAsState()

    when {
        isLoading.value == true -> MessageScreen(stringResource(R.string.loading), modifier)

        !books.value.isNullOrEmpty() -> {
            LazyColumn(modifier = modifier) {
                items(books.value.orEmpty()) { book ->
                    AppListItem(book.name, { onBookClicked(book.id) })
                }
            }
        }

        !error.value.isNullOrEmpty() -> {
            MessageScreen("Error: ${error.value}", modifier)
        }
    }
}