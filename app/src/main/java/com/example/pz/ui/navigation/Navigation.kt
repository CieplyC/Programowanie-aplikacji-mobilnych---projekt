package com.example.pz.ui.navigation

import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.pz.data.model.Book
import com.example.pz.ui.screen.BookDetailScreen
import com.example.pz.ui.screen.FavoritesScreen
import com.example.pz.ui.screen.HomeScreen
import com.google.gson.Gson

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object BookDetail : Screen("book_detail/{book}") {
        fun createRoute(book: Book): String {
            val bookJson = Uri.encode(Gson().toJson(book))
            return "book_detail/$bookJson"
        }
    }
    object Favorites : Screen("favorites")
}

@Composable
fun Navigation(navController: NavHostController, onThemeToggle: () -> Unit) {
    NavHost(navController = navController, startDestination = Screen.Home.route) {
        composable(Screen.Home.route) {
            HomeScreen(
                onBookClick = { book ->
                    navController.navigate(Screen.BookDetail.createRoute(book))
                },
                onFavoritesClick = {
                    navController.navigate(Screen.Favorites.route)
                },
                onThemeToggle = onThemeToggle
            )
        }
        
        composable(
            route = Screen.BookDetail.route,
            arguments = listOf(navArgument("book") { type = NavType.StringType })
        ) { backStackEntry ->
            val bookJson = backStackEntry.arguments?.getString("book")
            val book = Gson().fromJson(bookJson, Book::class.java)
            BookDetailScreen(
                book = book,
                onBackClick = { navController.popBackStack() }
            )
        }
        
        composable(Screen.Favorites.route) {
            FavoritesScreen(
                onBookClick = { book ->
                    navController.navigate(Screen.BookDetail.createRoute(book))
                },
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}
