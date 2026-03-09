package com.arjuntu90.data

import com.arjuntu90.model.Chapters
import com.arjuntu90.model.Result

interface ChaptersRepository {
    suspend fun getChapters(translationName: String, bookName: String): Result<Chapters>
}