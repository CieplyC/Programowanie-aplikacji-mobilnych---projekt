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
            val favoriteBooks = favoritesManager.getFavorites()
            
            if (favoriteBooks.isEmpty()) {
                _uiState.value = FavoritesUiState.Empty
            } else {
                _uiState.value = FavoritesUiState.Success(favoriteBooks)
            }
        }
    }
}
