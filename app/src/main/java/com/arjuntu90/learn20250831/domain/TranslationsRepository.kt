package com.arjuntu90.learn20250831.domain

import com.arjuntu90.learn20250831.common.result.Result

interface TranslationsRepository {
    suspend fun availableTranslations(): Result<Translations>
}