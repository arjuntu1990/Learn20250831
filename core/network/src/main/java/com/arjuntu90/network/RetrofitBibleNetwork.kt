package com.arjuntu90.network

import com.arjuntu90.model.BASE_URL
import com.arjuntu90.model.BibleVerseResponse
import com.arjuntu90.model.Books
import com.arjuntu90.model.Chapter
import com.arjuntu90.model.Chapters
import com.arjuntu90.model.Translations
import okhttp3.OkHttpClient
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Path
import javax.inject.Inject
import javax.inject.Singleton
import com.arjuntu90.model.Result

private interface BibleNetworkApi {
    @GET("/data")
    suspend fun getTranslations(): Response<Translations>

    @GET("/data/{translation}")
    suspend fun getBooks(@Path("translation") translation: String): Response<Books>

    @GET("/data/{translation}/{book}")
    suspend fun getChapters(
        @Path("translation") translation: String,
        @Path("book") book: String
    ) : Response<Chapters>

    @GET("/{verse}?translation=asv")
    suspend fun getVerses(@Path("verse") verse: String = "John+3:16"):
            Response<BibleVerseResponse>
}

@Singleton
class RetrofitBibleNetwork @Inject constructor(
    okHttpClient: OkHttpClient
) : BibleDataSource, RemoteDataHandler() {

    private val networkApi = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .client(okHttpClient)
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(BibleNetworkApi::class.java)

    override suspend fun getTranslations(): Result<Translations> {
        return execute { networkApi.getTranslations() }
    }

    override suspend fun getBooks(translation: String): Result<Books> {
        return execute { networkApi.getBooks(translation) }
    }

    override suspend fun getChapters(
        translation: String,
        book: String
    ): Result<Chapters> {
        return execute { networkApi.getChapters(translation, book) }
    }

    override suspend fun getVerses(): Result<BibleVerseResponse> {
        return execute { networkApi.getVerses() }
    }
}