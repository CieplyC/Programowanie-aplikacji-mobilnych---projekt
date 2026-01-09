package com.example.pz.data.local

import android.content.Context
import android.content.SharedPreferences
import com.example.pz.data.model.Book
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class FavoritesManager(context: Context) {
    private val prefs: SharedPreferences = 
        context.getSharedPreferences("favorites_v2", Context.MODE_PRIVATE)
    private val gson = Gson()
    
    companion object {
        private const val KEY_FAVORITES = "favorite_books"
    }
    
    fun addFavorite(book: Book) {
        val favorites = getFavorites().toMutableList()
        if (!favorites.any { it.key == book.key }) {
            favorites.add(book)
            saveFavorites(favorites)
        }
    }
    
    fun removeFavorite(bookKey: String) {
        val favorites = getFavorites().toMutableList()
        favorites.removeAll { it.key == bookKey }
        saveFavorites(favorites)
    }
    
    fun isFavorite(bookKey: String): Boolean {
        return getFavorites().any { it.key == bookKey }
    }
    
    fun getFavorites(): List<Book> {
        val json = prefs.getString(KEY_FAVORITES, null) ?: return emptyList()
        return try {
            val type = object : TypeToken<List<Book>>() {}.type
            gson.fromJson(json, type) ?: emptyList()
        } catch (e: Exception) {
            emptyList()
        }
    }
    
    private fun saveFavorites(favorites: List<Book>) {
        val json = gson.toJson(favorites)
        prefs.edit().putString(KEY_FAVORITES, json).apply()
    }
}
