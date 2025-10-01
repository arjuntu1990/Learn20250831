package com.arjuntu90.learn20250831.network.source

import com.arjuntu90.learn20250831.common.result.Result
import com.arjuntu90.learn20250831.data.BibleVerseResponse
import com.arjuntu90.learn20250831.data.Translations

interface VersesDataSource {
    suspend fun getTranslations(): Result<Translations>

    suspend fun getVerses(): Result<BibleVerseResponse>
}