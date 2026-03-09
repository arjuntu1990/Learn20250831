package com.arjuntu90.model

data class Translations(val translations: List<Translation>)

data class Translation(val identifier: String, val name: String, val language: String)

data class Book(val id: String, val name: String, val url: String)

data class Books(val translation: Translation, val books: List<Book>)

data class Chapter(val book_id: String, val book: String, val chapter: String)

data class Chapters(val translation: Translation, val chapters: List<Chapter>)