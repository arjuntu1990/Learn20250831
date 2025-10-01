package com.arjuntu90.learn20250831.network

import com.arjuntu90.learn20250831.common.AppConstants
import com.arjuntu90.learn20250831.common.exception.AppException
import com.arjuntu90.learn20250831.common.exception.AppInternalException
import com.arjuntu90.learn20250831.common.result.Result
import retrofit2.Response
import java.net.SocketTimeoutException
import java.nio.channels.UnresolvedAddressException

abstract class RemoteDataHandler {
    suspend inline fun <reified T> execute(call: suspend () -> Response<T>): Result<T> {
        return try {
            val response = call.invoke()
            if (response.isSuccessful) {
                val responseBody = response.body()
                if (responseBody != null) {
                    Result.Success(responseBody)
                } else {
                    Result.Error.RecoverableError(
                        AppInternalException(
                            AppConstants.UNKNOWN_ERROR
                        )
                    )
                }
            } else {
                Result.Error.NonRecoverableError(
                    AppException(
                        AppConstants.API_CALL_FAILED,
                        response.code()
                    )
                )
            }
        } catch (ste: SocketTimeoutException) {
            Result.Error.RecoverableError(
                AppInternalException(
                    ste.message ?: AppConstants.SOCKET_TIMEOUT_EXCEPTION,
                    AppConstants.SOCKET_TIMEOUT_EXCEPTION_CODE
                )
            )
        } catch (uae: UnresolvedAddressException) {
            Result.Error.RecoverableError(
                AppInternalException(
                    uae.message ?: AppConstants.NO_INTERNET_CONNECTION,
                    AppConstants.NO_INTERNET_CONNECTION_CODE
                )
            )
        } catch (e: Exception) {
            Result.Error.RecoverableError(
                AppInternalException(e.message ?: AppConstants.UNKNOWN_ERROR)
            )
        }
    }
}