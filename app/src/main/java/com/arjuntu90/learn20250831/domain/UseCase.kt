package com.arjuntu90.learn20250831.domain

import com.arjuntu90.learn20250831.common.AppConstants
import com.arjuntu90.learn20250831.common.exception.AppException
import com.arjuntu90.learn20250831.common.exception.AppInternalException
import com.arjuntu90.learn20250831.common.result.Result
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.withContext

abstract class UseCase<in P, R>(private val coroutineDispatcher: CoroutineDispatcher) {

    suspend operator fun invoke(parameters: P): Result<R> {
        return try {
            withContext(coroutineDispatcher) {
                execute(parameters).let {
                    Result.Success(it)
                }
            }
        } catch (e: AppInternalException) {
            Result.Error.RecoverableError(e)
        } catch (e: AppException) {
            Result.Error.NonRecoverableError(e)
        } catch (e: Exception) {
            Result.Error.NonRecoverableError(
                AppException(e.message ?: AppConstants.UNKNOWN_ERROR)
            )
        }
    }

    protected abstract suspend fun execute(parameters: P): R
}