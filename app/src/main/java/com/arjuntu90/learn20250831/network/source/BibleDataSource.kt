package com.arjuntu90.learn20250831.network.source

import com.arjuntu90.learn20250831.common.result.Result
import com.arjuntu90.learn20250831.data.BibleVerseResponse
import com.arjuntu90.learn20250831.data.Books
import com.arjuntu90.learn20250831.data.Translations

interface BibleDataSource {
    suspend fun getTranslations(): Result<Translations>

    suspend fun getBooks(translationName: String): Result<Books>

    suspend fun getVerses(): Result<BibleVerseResponse>
}