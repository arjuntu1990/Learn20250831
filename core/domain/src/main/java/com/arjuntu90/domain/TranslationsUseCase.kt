package com.arjuntu90.domain

import com.arjuntu90.data.TranslationsRepository
import com.arjuntu90.model.Translation
import com.arjuntu90.model.throwAppException
import kotlinx.coroutines.CoroutineDispatcher
import javax.inject.Inject
import com.arjuntu90.model.Result

class TranslationsUseCase @Inject constructor(
    private val translationsRepository: TranslationsRepository,
    @Dispatcher(AppDispatchers.IO) coroutineDispatcher: CoroutineDispatcher
) : UseCase<Unit, List<Translation>>(coroutineDispatcher) {
    override suspend fun execute(parameters: Unit): List<Translation> {
        return when (val result = translationsRepository.availableTranslations()) {
            is Result.Success -> result.data.translations
            is Result.Error -> throw result.exception
            Result.Loading -> throwAppException()
        }
    }
}