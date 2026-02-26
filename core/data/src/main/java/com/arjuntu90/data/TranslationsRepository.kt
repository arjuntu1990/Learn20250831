package com.arjuntu90.data

import com.arjuntu90.model.Result
import com.arjuntu90.model.Translations

interface TranslationsRepository {
    suspend fun availableTranslations(): Result<Translations>
}