package com.example.pz.data.model

import com.google.gson.annotations.SerializedName

data class Book(
    @SerializedName("key")
    val key: String,
    @SerializedName("title")
    val title: String,
    @SerializedName("authors")
    val authors: List<Author>?,
    @SerializedName("cover_id")
    val coverId: Int?,
    @SerializedName("first_publish_year")
    val firstPublishYear: Int?
) {
    fun getWorkId(): String {
        return key.substringAfterLast("/")
    }
    
    fun getCoverUrl(size: String = "M"): String? {
        return coverId?.let { "https://covers.openlibrary.org/b/id/$it-$size.jpg" }
    }
}

data class Author(
    @SerializedName("name")
    val name: String
)
