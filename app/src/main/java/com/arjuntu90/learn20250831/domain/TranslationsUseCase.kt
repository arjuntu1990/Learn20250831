package com.arjuntu90.learn20250831.domain

import com.arjuntu90.learn20250831.common.result.Result
import com.arjuntu90.learn20250831.common.result.throwAppException
import com.arjuntu90.learn20250831.domain.TranslationsRepository
import com.arjuntu90.learn20250831.di.AppDispatchers
import com.arjuntu90.learn20250831.di.Dispatcher
import kotlinx.coroutines.CoroutineDispatcher
import javax.inject.Inject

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