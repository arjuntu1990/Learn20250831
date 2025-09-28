package com.arjuntu90.learn20250831.common.result

enum class Action(val code: String) {
    SUCCESS("200"),
    ERROR("101"),
    NO_DATA("102"),
    NO_INTERNET("12")
}