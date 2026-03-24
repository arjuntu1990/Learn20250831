package com.arjuntu90.domain

import com.arjuntu90.model.AppException
import com.arjuntu90.model.AppInternalException
import com.arjuntu90.model.ErrorCode
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.withContext
import com.arjuntu90.model.Result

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
                AppException(e.message, ErrorCode.UNEXPECTED_ERROR.code)
            )
        }
    }

    protected abstract suspend fun execute(parameters: P): R
}