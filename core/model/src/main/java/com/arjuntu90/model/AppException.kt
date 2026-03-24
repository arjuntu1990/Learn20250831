package com.arjuntu90.model

open class AppException(message: String?, open val errorCode: Int) : Exception(message) {
    constructor(message: String?) : this(message, ErrorCode.ERROR.code)

    fun messageContent() = message.orEmpty()
}

class AppInternalException(override val message: String?, override val errorCode: Int) :
    AppException(message, errorCode) {
    constructor(message: String?) : this(message, ErrorCode.ERROR.code)
}