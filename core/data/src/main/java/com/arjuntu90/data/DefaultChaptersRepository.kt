package com.arjuntu90.data

import com.arjuntu90.model.Chapters
import com.arjuntu90.model.Result
import com.arjuntu90.network.BibleDataSource
import javax.inject.Inject

class DefaultChaptersRepository @Inject constructor(
    private val bibleDataSource: BibleDataSource
) : ChaptersRepository {
    override suspend fun getChapters(
        translationName: String,
        bookName: String
    ): Result<Chapters> {
        return bibleDataSource.getChapters(translationName, bookName)
    }
}