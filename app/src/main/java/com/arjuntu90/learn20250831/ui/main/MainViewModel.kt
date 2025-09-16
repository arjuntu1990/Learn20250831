package com.arjuntu90.learn20250831.ui.main

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.arjuntu90.learn20250831.data.ApiService
import com.arjuntu90.learn20250831.data.Verse
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.launch
import java.util.*
import javax.inject.Inject

private const val TAG = "MainViewModel"

@HiltViewModel
class MainViewModel @Inject constructor(private val apiService: ApiService) : ViewModel() {
    private val _verses = MutableLiveData<List<Verse>>()
    val verses: LiveData<List<Verse>> = _verses

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error

    fun fetchVerse() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            val versesList = mutableListOf<Verse>()
            val errorMessages = mutableListOf<String>()

            try {
                val deferredResults = (1..30).map { i ->
                    async {
                        val formattedNumber = String
                            .format(Locale.getDefault(), "%02d", i)
                        try {
                            val response = apiService.getVerses("John+3:$formattedNumber")
                            if (response.isSuccessful) {
                                Log.d(TAG, "Success fetching verse $formattedNumber")
                                response.body()?.verses?.map {
                                    verse -> verse.copy(text = "$formattedNumber ${verse.text}")
                                } ?: emptyList()
                            } else {
                                val errorMsg = "${response.code()} API Error: fetching verse " +
                                        "$formattedNumber ${response.message()}"
                                Log.e(TAG, errorMsg)
                                errorMessages.add(errorMsg)
                                emptyList<Verse>()
                            }
                        } catch (e: Exception) {
                            val errorMsg =
                                "Exception: in fetching verse $formattedNumber ${e.message}"
                            Log.e(TAG, errorMsg, e)
                            errorMessages.add(errorMsg)
                            emptyList<Verse>()
                        }
                    }
                }
                versesList.addAll(deferredResults.awaitAll().flatten())

                if (versesList.isEmpty() && errorMessages.isNotEmpty()) {
                    _error.value = errorMessages.joinToString("\n")
                } else if (versesList.isEmpty()) {
                    _error.value = "No verses found and no specific errors reported."
                } else {
                    _verses.value = versesList
                    if (errorMessages.isNotEmpty()) {
                        _error.value = "Partial success. Errors: \n" +
                                errorMessages.joinToString("\n")
                    } else {
                        _error.value = null
                    }
                }
            } catch (e: Exception) {
                Log.e(TAG, "Overall Exception: ${e.message}", e)
                _error.value = "Overall Exception: ${e.message}"
            } finally {
                Log.d(TAG, "fetchVerse finished")
                _isLoading.value = false
            }
        }
    }
}