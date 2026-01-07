package com.example.pz.data.model

import com.google.gson.annotations.SerializedName

data class WorkDetail(
    @SerializedName("description")
    val description: Any?,
    @SerializedName("title")
    val title: String?,
    @SerializedName("authors")
    val authors: List<AuthorRef>?,
    @SerializedName("covers")
    val covers: List<Int>?
) {
    fun getDescription(): String {
        return when (description) {
            is String -> description
            is Map<*, *> -> (description as? Map<String, Any>)?.get("value") as? String ?: ""
            else -> ""
        }
    }
}

data class AuthorRef(
    @SerializedName("author")
    val author: AuthorKey
)

data class AuthorKey(
    @SerializedName("key")
    val key: String
)
