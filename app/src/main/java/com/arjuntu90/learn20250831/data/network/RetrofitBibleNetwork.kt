package com.arjuntu90.learn20250831.data.network

import com.arjuntu90.learn20250831.common.AppConstants.BASE_URL
import com.arjuntu90.learn20250831.common.result.Result
import com.arjuntu90.learn20250831.data.BibleVerseResponse
import com.arjuntu90.learn20250831.domain.Books
import com.arjuntu90.learn20250831.domain.Translations
import com.arjuntu90.learn20250831.data.network.source.BibleDataSource
import okhttp3.OkHttpClient
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Path
import javax.inject.Inject
import javax.inject.Singleton

private interface BibleNetworkApi {
    @GET("/data")
    suspend fun getTranslations(): Response<Translations>

    @GET("/data/{translationName}")
    suspend fun getBooks(@Path("translationName") translationName: String): Response<Books>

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

    override suspend fun getBooks(translationName: String): Result<Books> {
        return execute { networkApi.getBooks(translationName) }
    }

    override suspend fun getVerses(): Result<BibleVerseResponse> {
        return execute { networkApi.getVerses() }
    }
}