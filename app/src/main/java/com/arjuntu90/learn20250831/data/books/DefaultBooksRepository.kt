package com.arjuntu90.learn20250831.data.books

import com.arjuntu90.learn20250831.common.result.Result
import com.arjuntu90.learn20250831.domain.Books
import com.arjuntu90.learn20250831.domain.BooksRepository
import com.arjuntu90.learn20250831.data.network.source.BibleDataSource
import javax.inject.Inject

class DefaultBooksRepository @Inject constructor(
    private val bibleDataSource: BibleDataSource
) : BooksRepository {
    override suspend fun getBooks(translationName: String): Result<Books> {
        return bibleDataSource.getBooks(translationName)
    }
}