package com.arjuntu90.domain

import com.arjuntu90.data.BooksRepository
import com.arjuntu90.model.Book
import com.arjuntu90.model.Books
import com.arjuntu90.model.throwAppException
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.withContext
import javax.inject.Inject
import com.arjuntu90.model.Result

class BooksUseCase @Inject constructor(
    @Dispatcher(AppDispatchers.IO) ioDispatcher: CoroutineDispatcher,
    @param:Dispatcher(AppDispatchers.DEFAULT) private val defaultDispatcher: CoroutineDispatcher,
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