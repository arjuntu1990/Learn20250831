package com.arjuntu90.learn20250831.data.translations

import com.arjuntu90.learn20250831.common.result.Result
import com.arjuntu90.learn20250831.domain.Translations
import com.arjuntu90.learn20250831.domain.TranslationsRepository
import com.arjuntu90.learn20250831.data.network.source.BibleDataSource
import javax.inject.Inject

class DefaultTranslationsRepository @Inject constructor(
    private val bibleDataSource: BibleDataSource
) : TranslationsRepository {
    override suspend fun availableTranslations(): Result<Translations> {
        return bibleDataSource.getTranslations()
    }
}