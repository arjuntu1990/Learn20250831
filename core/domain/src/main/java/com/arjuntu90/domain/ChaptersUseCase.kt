package com.arjuntu90.domain

import com.arjuntu90.data.ChaptersRepository
import com.arjuntu90.model.Chapter
import com.arjuntu90.model.Result
import com.arjuntu90.model.throwAppException
import kotlinx.coroutines.CoroutineDispatcher
import javax.inject.Inject

class ChaptersUseCase @Inject constructor(
    @Dispatcher(AppDispatchers.IO) ioDispatcher: CoroutineDispatcher,
    private val chaptersRepository: ChaptersRepository
) : UseCase<Pair<String, String>, List<Chapter>>(ioDispatcher) {
    override suspend fun execute(parameters: Pair<String, String>): List<Chapter> {
        return when (val result =
            chaptersRepository.getChapters(
                parameters.first, parameters.second
            )) {
            is Result.Success -> result.data.chapters
            Result.Loading -> throwAppException()
            is Result.Error -> throw result.exception
        }
    }
}