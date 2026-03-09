package com.arjuntu90.chapters

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.arjuntu90.domain.ChaptersUseCase
import com.arjuntu90.model.BOOK_ID
import com.arjuntu90.model.Chapter
import com.arjuntu90.model.TRANSLATION_ID
import com.arjuntu90.model.Result
import com.arjuntu90.model.throwAppException
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ChaptersViewModel @Inject constructor(
    private val chaptersUseCase: ChaptersUseCase,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error

    private val _chapters = MutableLiveData<List<Chapter>>()
    val chapters: LiveData<List<Chapter>> = _chapters

    init {
        savedStateHandle.get<String>(TRANSLATION_ID)?.let { translationsId ->
            savedStateHandle.get<String>(BOOK_ID)?.let { bookId ->
                getChapters(translationsId, bookId)
            }
        }
    }

    private fun getChapters(translationsId: String, bookId: String) {
        _isLoading.postValue(true)
        viewModelScope.launch {
            delay(1000)
            when (val result = chaptersUseCase(Pair(translationsId, bookId))) {
                is Result.Success -> {
                    _isLoading.postValue(false)
                    _chapters.postValue(result.data)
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