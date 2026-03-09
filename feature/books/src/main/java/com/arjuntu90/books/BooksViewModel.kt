package com.arjuntu90.books

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.arjuntu90.domain.BooksUseCase
import com.arjuntu90.model.Book
import com.arjuntu90.model.Result
import com.arjuntu90.model.TRANSLATION_ID
import com.arjuntu90.model.throwAppException
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class BooksViewModel @Inject constructor(
    private val booksUseCase: BooksUseCase,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error

    private val _books = MutableLiveData<List<Book>>()
    val books: LiveData<List<Book>> = _books

    internal lateinit var translationId: String

    init {
        savedStateHandle.get<String>(TRANSLATION_ID)?.let {
            translationId = it
            getBooks(it)
        }
    }

    private fun getBooks(translationName: String) {
        _isLoading.postValue(true)
        viewModelScope.launch {
            delay(1000)
            when (val result = booksUseCase(translationName)) {
                is Result.Success -> {
                    _books.value = result.data
                    _isLoading.postValue(false)
                }

                is Result.Error -> {
                    _isLoading.postValue(false)
                    _error.postValue(result.exception.message)
                }

                Result.Loading -> throwAppException()
            }
        }
    }
}