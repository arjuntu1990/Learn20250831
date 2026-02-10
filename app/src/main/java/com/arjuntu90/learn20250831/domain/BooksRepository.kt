package com.arjuntu90.learn20250831.domain

import com.arjuntu90.learn20250831.common.result.Result

interface BooksRepository {
    suspend fun getBooks(translationName: String): Result<Books>
}