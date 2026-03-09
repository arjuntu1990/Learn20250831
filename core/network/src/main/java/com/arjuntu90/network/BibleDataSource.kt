package com.arjuntu90.network

import com.arjuntu90.model.BibleVerseResponse
import com.arjuntu90.model.Books
import com.arjuntu90.model.Chapters
import com.arjuntu90.model.Translations
import com.arjuntu90.model.Result

interface BibleDataSource {
    suspend fun getTranslations(): Result<Translations>

    suspend fun getBooks(translation: String): Result<Books>

    suspend fun getChapters(translation: String, book: String): Result<Chapters>

    suspend fun getVerses(): Result<BibleVerseResponse>
}