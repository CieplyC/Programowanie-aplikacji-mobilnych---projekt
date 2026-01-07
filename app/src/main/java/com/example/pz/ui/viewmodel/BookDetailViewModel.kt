package com.example.pz.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.pz.data.api.RetrofitClient
import com.example.pz.data.local.FavoritesManager
import com.example.pz.data.model.Book
import com.example.pz.data.model.WorkDetail
import com.example.pz.data.repository.BookRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class BookDetailUiState {
    object Loading : BookDetailUiState()
    data class Success(val book: Book, val workDetail: WorkDetail, val isFavorite: Boolean) : BookDetailUiState()
    data class Error(val message: String) : BookDetailUiState()
}

class BookDetailViewModel(application: Application) : AndroidViewModel(application) {
    
    private val repository = BookRepository(RetrofitClient.apiService)
    private val favoritesManager = FavoritesManager(application)
    
    private val _uiState = MutableStateFlow<BookDetailUiState>(BookDetailUiState.Loading)
    val uiState: StateFlow<BookDetailUiState> = _uiState
    
    fun loadBookDetail(book: Book) {
        viewModelScope.launch {
            _uiState.value = BookDetailUiState.Loading
            repository.getWorkDetail(book.getWorkId())
                .onSuccess { detail ->
                    val isFavorite = favoritesManager.isFavorite(book.getWorkId())
                    _uiState.value = BookDetailUiState.Success(book, detail, isFavorite)
                }
                .onFailure { error ->
                    _uiState.value = BookDetailUiState.Error(error.message ?: "Nieznany błąd")
                }
        }
    }
    
    fun toggleFavorite(workId: String) {
        val currentState = _uiState.value
        if (currentState is BookDetailUiState.Success) {
            if (currentState.isFavorite) {
                favoritesManager.removeFavorite(workId)
            } else {
                favoritesManager.addFavorite(workId)
            }
            _uiState.value = currentState.copy(isFavorite = !currentState.isFavorite)
        }
    }
}
