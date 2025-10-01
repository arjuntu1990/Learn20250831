package com.arjuntu90.learn20250831.di

import com.arjuntu90.learn20250831.data.RetrofitVersesNetwork
import com.arjuntu90.learn20250831.data.translations.DefaultTranslationsRepository
import com.arjuntu90.learn20250831.data.translations.TranslationsRepository
import com.arjuntu90.learn20250831.network.source.VersesDataSource
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
interface DataModule {
    @Binds
    fun bindsTranslationsRepository(
        defaultTranslationsRepository: DefaultTranslationsRepository
    ): TranslationsRepository

    @Binds
    fun bindsVersesDataSource(
        retrofitVersesNetwork: RetrofitVersesNetwork
    ): VersesDataSource

}