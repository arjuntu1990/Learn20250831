package com.arjuntu90.learn20250831.domain

import com.google.gson.annotations.SerializedName

data class Translations(val translations: List<Translation>)

data class Translation(val identifier: String, val name: String, val language: String)

data class BibleVerseResponse(
    @SerializedName("reference") val reference: String,
    @SerializedName("verses") val verses: List<Verse>,
    @SerializedName("text") val text: String,
    @SerializedName("translation_id") val translationId: String,
    @SerializedName("translation_name") val translationName: String,
    @SerializedName("translation_note") val translationNote: String
)

data class Verse(
    @SerializedName("book_id") val bookId: String,
    @SerializedName("book_name") val bookName: String,
    @SerializedName("chapter") val chapter: Int,
    @SerializedName("verse") val verse: Int,
    @SerializedName("text") val text: String
)

data class Book(val id: String, val name: String, val url: String)

data class Books(val translation: Translation, val books: List<Book>)