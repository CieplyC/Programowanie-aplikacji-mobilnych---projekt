package com.example.pz.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.pz.data.api.RetrofitClient
import com.example.pz.data.local.FavoritesManager
import com.example.pz.data.model.Book
import com.example.pz.data.repository.BookRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class FavoritesUiState {
    object Loading : FavoritesUiState()
    data class Success(val books: List<Book>) : FavoritesUiState()
    object Empty : FavoritesUiState()
    data class Error(val message: String) : FavoritesUiState()
}

class FavoritesViewModel(application: Application) : AndroidViewModel(application) {
    
    private val repository = BookRepository(RetrofitClient.apiService)
    private val favoritesManager = FavoritesManager(application)
    
    private val _uiState = MutableStateFlow<FavoritesUiState>(FavoritesUiState.Loading)
    val uiState: StateFlow<FavoritesUiState> = _uiState
    
    fun loadFavorites() {
        viewModelScope.launch {
            _uiState.value = FavoritesUiState.Loading
            val favoriteIds = favoritesManager.getFavorites()
            
            if (favoriteIds.isEmpty()) {
                _uiState.value = FavoritesUiState.Empty
                return@launch
            }
            
            repository.getBooks()
                .onSuccess { allBooks ->
                    val favoriteBooks = allBooks.filter { book ->
                        favoriteIds.contains(book.getWorkId())
                    }
                    if (favoriteBooks.isEmpty()) {
                        _uiState.value = FavoritesUiState.Empty
                    } else {
                        _uiState.value = FavoritesUiState.Success(favoriteBooks)
                    }
                }
                .onFailure { error ->
                    _uiState.value = FavoritesUiState.Error(error.message ?: "Nieznany błąd")
                }
        }
    }
}
