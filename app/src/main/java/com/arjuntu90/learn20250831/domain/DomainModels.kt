package com.arjuntu90.learn20250831.domain

data class Translations(val translations: List<Translation>)

data class Translation(val identifier: String, val name: String, val language: String)

data class Book(val id: String, val name: String, val url: String)

data class Books(val translation: Translation, val books: List<Book>)