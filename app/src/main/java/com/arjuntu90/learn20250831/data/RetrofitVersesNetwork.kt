package com.arjuntu90.learn20250831.data

import com.arjuntu90.learn20250831.common.AppConstants.BASE_URL
import com.arjuntu90.learn20250831.common.result.Result
import com.arjuntu90.learn20250831.network.RemoteDataHandler
import com.arjuntu90.learn20250831.network.source.VersesDataSource
import okhttp3.OkHttpClient
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Path
import javax.inject.Inject
import javax.inject.Singleton

private interface VersesNetworkApi {
    @GET("/data")
    suspend fun getTranslations(): Response<Translations>

    @GET("/{verse}?translation=asv")
    suspend fun getVerses(@Path("verse") verse: String = "John+3:16"):
            Response<BibleVerseResponse>
}

@Singleton
class RetrofitVersesNetwork @Inject constructor(
    okHttpClient: OkHttpClient
) : VersesDataSource, RemoteDataHandler() {

    private val networkApi = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .client(okHttpClient)
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(VersesNetworkApi::class.java)

    override suspend fun getTranslations(): Result<Translations> {
        return execute { networkApi.getTranslations() }
    }

    override suspend fun getVerses(): Result<BibleVerseResponse> {
        return execute { networkApi.getVerses() }
    }
}