package com.arjuntu90.data

import com.arjuntu90.model.Books
import com.arjuntu90.model.Result

interface BooksRepository {
    suspend fun getBooks(translationName: String): Result<Books>
}