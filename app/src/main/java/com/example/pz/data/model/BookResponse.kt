package com.example.pz.data.model

import com.google.gson.annotations.SerializedName

data class BookResponse(
    @SerializedName("works")
    val works: List<Book>
)
