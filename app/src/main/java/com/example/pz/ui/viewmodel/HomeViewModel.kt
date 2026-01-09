package com.example.pz.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.pz.data.api.RetrofitClient
import com.example.pz.data.model.Book
import com.example.pz.data.repository.BookRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class HomeUiState {
    object Loading : HomeUiState()
    data class Success(val books: List<Book>, val canLoadMore: Boolean) : HomeUiState()
    data class Error(val message: String) : HomeUiState()
    data class LoadingMore(val books: List<Book>) : HomeUiState()
}

class HomeViewModel(application: Application) : AndroidViewModel(application) {
    
    private val repository = BookRepository(RetrofitClient.apiService)
    
    private val _uiState = MutableStateFlow<HomeUiState>(HomeUiState.Loading)
    val uiState: StateFlow<HomeUiState> = _uiState
    
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery
    
    private var currentOffset = 0
    private val allBooks = mutableListOf<Book>()
    
    init {
        loadBooks()
    }
    
    fun loadBooks() {
        viewModelScope.launch {
            _uiState.value = HomeUiState.Loading
            currentOffset = 0
            allBooks.clear()
            repository.getBooks(limit = 20, offset = 0)
                .onSuccess { books ->
                    allBooks.addAll(books)
                    _uiState.value = HomeUiState.Success(allBooks.toList(), canLoadMore = books.size == 20)
                }
                .onFailure { error ->
                    _uiState.value = HomeUiState.Error(error.message ?: "Nieznany błąd")
                }
        }
    }
    
    fun loadMoreBooks() {
        val currentState = _uiState.value
        if (currentState is HomeUiState.Success) {
            viewModelScope.launch {
                _uiState.value = HomeUiState.LoadingMore(currentState.books)
                currentOffset += 20
                repository.getBooks(limit = 20, offset = currentOffset)
                    .onSuccess { newBooks ->
                        allBooks.addAll(newBooks)
                        _uiState.value = HomeUiState.Success(allBooks.toList(), canLoadMore = newBooks.size == 20)
                    }
                    .onFailure { error ->
                        _uiState.value = HomeUiState.Error(error.message ?: "Nieznany błąd")
                    }
            }
        }
    }
    
    fun searchBooks(query: String) {
        _searchQuery.value = query
        if (query.isEmpty()) {
            loadBooks()
            return
        }
        
        viewModelScope.launch {
            _uiState.value = HomeUiState.Loading
            repository.searchBooks(query)
                .onSuccess { books ->
                    _uiState.value = HomeUiState.Success(books, canLoadMore = false)
                }
                .onFailure { error ->
                    _uiState.value = HomeUiState.Error(error.message ?: "Nieznany błąd")
                }
        }
    }
}
