package com.arjuntu90.learn20250831.data.translations

import com.arjuntu90.learn20250831.common.result.Result
import com.arjuntu90.learn20250831.data.Translations
import com.arjuntu90.learn20250831.network.source.BibleDataSource
import javax.inject.Inject

interface TranslationsRepository {
    suspend fun availableTranslations(): Result<Translations>
}

class DefaultTranslationsRepository @Inject constructor(
    private val bibleDataSource: BibleDataSource
) : TranslationsRepository {
    override suspend fun availableTranslations(): Result<Translations> {
        return bibleDataSource.getTranslations()
    }
}