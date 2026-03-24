package com.arjuntu90.model

enum class ErrorCode(val code: Int) {
    ERROR(101),
    UNEXPECTED_ERROR(102),
    NO_INTERNET_CONNECTION_CODE(103),
    SOCKET_TIMEOUT_EXCEPTION_CODE(104),
    NULL_RESPONSE_BODY_CODE(105)
}