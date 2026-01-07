package com.example.pz.data.model

import com.google.gson.annotations.SerializedName

data class SearchResponse(
    @SerializedName("docs")
    val docs: List<SearchBook>
)

data class SearchBook(
    @SerializedName("key")
    val key: String,
    @SerializedName("title")
    val title: String?,
    @SerializedName("author_name")
    val authorName: List<String>?,
    @SerializedName("cover_i")
    val coverId: Int?,
    @SerializedName("first_publish_year")
    val firstPublishYear: Int?
) {
    fun toBook(): Book {
        return Book(
            key = key,
            title = title ?: "Brak tytułu",
            authors = authorName?.map { Author(it) },
            coverId = coverId,
            firstPublishYear = firstPublishYear
        )
    }
}
