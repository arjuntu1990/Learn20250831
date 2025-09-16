package com.arjuntu90.learn20250831.data

import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

interface ApiService {
    @GET("/{verse}?translation=asv")
    suspend fun getVerses(@Path("verse") verse: String = "John+3:16"):
            Response<BibleVerseResponse>
}