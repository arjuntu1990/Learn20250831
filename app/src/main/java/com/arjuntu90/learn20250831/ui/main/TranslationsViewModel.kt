package com.arjuntu90.learn20250831.ui.main

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.arjuntu90.learn20250831.common.result.Result
import com.arjuntu90.learn20250831.common.result.throwAppException
import com.arjuntu90.learn20250831.data.Translation
import com.arjuntu90.learn20250831.domain.translations.TranslationsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TranslationsViewModel @Inject constructor(
    private val translationsUseCase: TranslationsUseCase,
) : ViewModel() {

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error

    private val _translations = MutableLiveData<List<Translation>>()
    val translations: LiveData<List<Translation>> = _translations

    init {
        getTranslations()
    }

    fun getTranslations() {
        _isLoading.postValue(true)
        viewModelScope.launch {
            when (val result = translationsUseCase(Unit)) {
                is Result.Success -> {
                    _isLoading.postValue(false)
                    _translations.value = result.data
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