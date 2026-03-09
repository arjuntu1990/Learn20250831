package com.arjuntu90.data

import com.arjuntu90.network.BibleDataSource
import com.arjuntu90.network.RetrofitBibleNetwork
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
    fun bindsBooksRepository(defaultBooksRepository: DefaultBooksRepository): BooksRepository

    @Binds
    fun bindsChaptersRepository(defaultChaptersRepository: DefaultChaptersRepository): ChaptersRepository

    @Binds
    fun bindsVersesDataSource(
        retrofitBibleNetwork: RetrofitBibleNetwork
    ): BibleDataSource

}