package com.example.pz.data.api

import com.example.pz.data.model.BookResponse
import com.example.pz.data.model.SearchResponse
import com.example.pz.data.model.WorkDetail
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface OpenLibraryApiService {
    
    @GET("subjects/fiction.json")
    suspend fun getBooks(
        @Query("limit") limit: Int = 20,
        @Query("offset") offset: Int = 0
    ): BookResponse
    
    @GET("search.json")
    suspend fun searchBooks(
        @Query("q") query: String,
        @Query("limit") limit: Int = 20
    ): SearchResponse
    
    @GET("works/{id}.json")
    suspend fun getWorkDetail(
        @Path("id") workId: String
    ): WorkDetail
}
