package com.arjuntu90.data

import com.arjuntu90.model.Books
import com.arjuntu90.model.Result
import com.arjuntu90.network.BibleDataSource
import javax.inject.Inject

class DefaultBooksRepository @Inject constructor(
    private val bibleDataSource: BibleDataSource
) : BooksRepository {
    override suspend fun getBooks(translationName: String): Result<Books> {
        return bibleDataSource.getBooks(translationName)
    }
}