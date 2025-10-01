package com.arjuntu90.learn20250831.data.translations

import com.arjuntu90.learn20250831.network.source.VersesDataSource
import com.arjuntu90.learn20250831.common.result.Result
import com.arjuntu90.learn20250831.data.Translations
import javax.inject.Inject

interface TranslationsRepository {
    suspend fun availableTranslations(): Result<Translations>
}

class DefaultTranslationsRepository @Inject constructor(
    private val versesDataSource: VersesDataSource
) : TranslationsRepository {
    override suspend fun availableTranslations(): Result<Translations> {
        return versesDataSource.getTranslations()
    }
}