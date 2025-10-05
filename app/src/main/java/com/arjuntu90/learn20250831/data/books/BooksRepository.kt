package com.arjuntu90.learn20250831.data.books

import com.arjuntu90.learn20250831.common.result.Result
import com.arjuntu90.learn20250831.data.Books
import com.arjuntu90.learn20250831.network.source.BibleDataSource
import javax.inject.Inject

interface BooksRepository {
    suspend fun getBooks(translationName: String): Result<Books>
}

class DefaultBooksRepository @Inject constructor(
    private val bibleDataSource: BibleDataSource
) : BooksRepository {
    override suspend fun getBooks(translationName: String): Result<Books> {
        return bibleDataSource.getBooks(translationName)
    }
}