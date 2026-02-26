package com.arjuntu90.network

import com.arjuntu90.model.API_CALL_FAILED
import com.arjuntu90.model.AppException
import com.arjuntu90.model.AppInternalException
import com.arjuntu90.model.NO_INTERNET_CONNECTION
import com.arjuntu90.model.NO_INTERNET_CONNECTION_CODE
import com.arjuntu90.model.UNKNOWN_ERROR
import retrofit2.Response
import java.net.SocketTimeoutException
import java.nio.channels.UnresolvedAddressException
import com.arjuntu90.model.Result
import com.arjuntu90.model.SOCKET_TIMEOUT_EXCEPTION
import com.arjuntu90.model.SOCKET_TIMEOUT_EXCEPTION_CODE

abstract class RemoteDataHandler {
    suspend inline fun <reified T> execute(call: suspend () -> Response<T>): Result<T> {
        return try {
            val response = call()
            if (response.isSuccessful) {
                val responseBody = response.body()
                if (responseBody != null) {
                    Result.Success(responseBody)
                } else {
                    Result.Error.RecoverableError(
                        AppInternalException(UNKNOWN_ERROR)
                    )
                }
            } else {
                Result.Error.NonRecoverableError(
                    AppException(
                        API_CALL_FAILED,
                        response.code()
                    )
                )
            }
        } catch (ste: SocketTimeoutException) {
            Result.Error.RecoverableError(
                AppInternalException(
                    ste.message ?: SOCKET_TIMEOUT_EXCEPTION,
                    SOCKET_TIMEOUT_EXCEPTION_CODE
                )
            )
        } catch (uae: UnresolvedAddressException) {
            Result.Error.RecoverableError(
                AppInternalException(
                    uae.message ?: NO_INTERNET_CONNECTION,
                    NO_INTERNET_CONNECTION_CODE
                )
            )
        } catch (e: Exception) {
            Result.Error.RecoverableError(
                AppInternalException(e.message ?: UNKNOWN_ERROR)
            )
        }
    }
}