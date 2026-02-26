package com.arjuntu90.data

import com.arjuntu90.model.Result
import com.arjuntu90.model.Translations
import com.arjuntu90.network.BibleDataSource
import javax.inject.Inject

class DefaultTranslationsRepository @Inject constructor(
    private val bibleDataSource: BibleDataSource
) : TranslationsRepository {
    override suspend fun availableTranslations(): Result<Translations> {
        return bibleDataSource.getTranslations()
    }
}