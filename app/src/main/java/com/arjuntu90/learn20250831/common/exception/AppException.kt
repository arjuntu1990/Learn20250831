package com.arjuntu90.learn20250831.common.exception

import com.arjuntu90.learn20250831.common.result.Action

open class AppException(message: String, open val status: Action) : Exception(message) {
    constructor(message: String) : this(message, Action.ERROR)

    fun messageContent() = message.orEmpty()
}

class AppInternalException(override val message: String, override val status: Action) :
    AppException(message, status) {
    constructor(message: String) : this(message, Action.ERROR)
}