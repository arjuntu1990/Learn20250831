package com.arjuntu90.network

import com.arjuntu90.model.AppException
import com.arjuntu90.model.AppInternalException
import com.arjuntu90.model.ErrorCode
import retrofit2.Response
import java.net.SocketTimeoutException
import java.nio.channels.UnresolvedAddressException
import com.arjuntu90.model.Result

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
                        AppInternalException(
                            null, ErrorCode.NULL_RESPONSE_BODY_CODE.code
                        )
                    )
                }
            } else {
                Result.Error.NonRecoverableError(
                    AppException(
                        null,
                        response.code()
                    )
                )
            }
        } catch (ste: SocketTimeoutException) {
            Result.Error.RecoverableError(
                AppInternalException(
                    ste.message,
                    ErrorCode.SOCKET_TIMEOUT_EXCEPTION_CODE.code
                )
            )
        } catch (uae: UnresolvedAddressException) {
            Result.Error.RecoverableError(
                AppInternalException(
                    uae.message,
                    ErrorCode.NO_INTERNET_CONNECTION_CODE.code
                )
            )
        } catch (e: Exception) {
            Result.Error.RecoverableError(
                AppInternalException(e.message, ErrorCode.UNEXPECTED_ERROR.code)
            )
        }
    }
}