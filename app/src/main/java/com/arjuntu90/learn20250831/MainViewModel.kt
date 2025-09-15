package com.arjuntu90.learn20250831

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.launch
import java.util.*

private const val TAG = "MainViewModel"

class MainViewModel : ViewModel() {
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
            val verses = mutableListOf<Verse>()
            try {
                val deferredResults = (1..30).map { i ->
                    async {
                        val formatedNumber = String
                            .format(Locale.getDefault(), "%02d", i)
                        try {
                            val response = RetrofitInstance.api
                                .getVerses("John+3:${formatedNumber}")
                            if (response.isSuccessful) {
                                Log.e(TAG, "Success fetching verse $formatedNumber")
                                response.body()?.verses
                                    ?.map { verse -> verse.copy(text = "$formatedNumber $verse") } ?: emptyList()
                            } else {
                                Log.e(TAG, "API Error: fetching verse $formatedNumber")
                                _error.value =
                                    "${response.code()} API Error:fetching verse " +
                                            "$formatedNumber ${response.message()}"
                                emptyList()
                            }
                        } catch (e: Exception) {
                            Log.e(
                                TAG,
                                "Exception: in fetching verse $formatedNumber ${e.message}"
                            )
                            _error.value =
                                "Exception: in fetching verse $formatedNumber ${e.message}"
                            emptyList()
                        }
                    }
                }
                verses.addAll(deferredResults.awaitAll().flatten())
                if (verses.isEmpty()) {
                    _error.value = "No verses found"
                } else {
                    _verses.value = verses
                }
            } catch (e: Exception) {
                Log.e(TAG, "Overall Exception: ${e.message}")
                _error.value = "Overall Exception: ${e.message}"
            } finally {
                Log.e(TAG, "finally block")
                _isLoading.value = false
            }
        }
    }
}