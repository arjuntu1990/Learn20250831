package com.arjuntu90.learn20250831.domain

import com.arjuntu90.learn20250831.common.result.Result
import com.arjuntu90.learn20250831.common.result.throwAppException
import com.arjuntu90.learn20250831.domain.BooksRepository
import com.arjuntu90.learn20250831.di.AppDispatchers
import com.arjuntu90.learn20250831.di.Dispatcher
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.withContext
import javax.inject.Inject

class BooksUseCase @Inject constructor(
    @Dispatcher(AppDispatchers.IO) ioDispatcher: CoroutineDispatcher,
    @Dispatcher(AppDispatchers.DEFAULT) private val defaultDispatcher: CoroutineDispatcher,
    private val booksRepository: BooksRepository
) : UseCase<String, List<Book>>(ioDispatcher) {
    override suspend fun execute(parameters: String): List<Book> {
        return when (val result = booksRepository.getBooks(parameters)) {
            is Result.Success -> processResult(result)
            is Result.Error -> throw result.exception
            Result.Loading -> throwAppException()
        }
    }

    private suspend fun processResult(result: Result.Success<Books>): List<Book> {
        return withContext(defaultDispatcher) {
            result.data.books
        }
    }
}