package com.arjuntu90.learn20250831.common.result

import com.arjuntu90.learn20250831.common.AppConstants
import com.arjuntu90.learn20250831.common.exception.AppException
import com.arjuntu90.learn20250831.common.exception.AppInternalException

sealed class Result<out R> {
    data class Success<out T>(val data: T) : Result<T>()

    sealed class Error(val exception: AppException) : Result<Nothing>() {
        class RecoverableError(exception: AppInternalException) : Error(exception)
        class NonRecoverableError(exception: AppException) : Error(exception)
    }

    object Loading : Result<Nothing>()

    override fun toString(): String {
        return when (this) {
            is Success<*> -> "Success[data=$data]"
            is Error -> "Error[exception=$exception]"
            Loading -> "Loading"
        }
    }
}

fun throwAppException(): Nothing =
    throw AppException(AppConstants.UNKNOWN_ERROR)