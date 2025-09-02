package com.arjuntu90.learn20250831

import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

interface ApiService {
    @GET("/{verse_number}?translation=asv")
    suspend fun getVerses(@Path("verse_number") verse_number: String = "John+3:16"):
            Response<BibleVerseResponse>
}
//https://bible-api.com/John+3:16?translation=asv