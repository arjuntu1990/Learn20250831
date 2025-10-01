package com.arjuntu90.learn20250831.common.exception

import com.arjuntu90.learn20250831.common.AppConstants

open class AppException(message: String, open val errorCode: Int) : Exception(message) {
    constructor(message: String) : this(message, AppConstants.UNKNOWN_ERROR_CODE)

    fun messageContent() = message.orEmpty()
}

class AppInternalException(override val message: String, override val errorCode: Int) :
    AppException(message, errorCode) {
    constructor(message: String) : this(message, AppConstants.UNKNOWN_ERROR_CODE)
}