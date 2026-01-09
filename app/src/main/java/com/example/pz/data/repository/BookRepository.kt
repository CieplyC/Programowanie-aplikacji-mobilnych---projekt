package com.example.pz.data.repository

import com.example.pz.data.api.OpenLibraryApiService
import com.example.pz.data.model.Book
import com.example.pz.data.model.WorkDetail

class BookRepository(private val apiService: OpenLibraryApiService) {
    
    suspend fun getBooks(limit: Int = 20, offset: Int = 0): Result<List<Book>> {
        return try {
            val response = apiService.getBooks(limit, offset)
            Result.success(response.works)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun searchBooks(query: String): Result<List<Book>> {
        return try {
            val response = apiService.searchBooks(query)
            val books = response.docs.map { it.toBook() }
            Result.success(books)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun getWorkDetail(workId: String): Result<WorkDetail> {
        return try {
            val detail = apiService.getWorkDetail(workId)
            Result.success(detail)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
