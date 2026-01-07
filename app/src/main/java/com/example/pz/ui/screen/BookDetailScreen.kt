package com.example.pz.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.pz.data.api.RetrofitClient
import com.example.pz.data.local.FavoritesManager
import com.example.pz.data.model.Book
import com.example.pz.data.repository.BookRepository
import com.example.pz.ui.viewmodel.BookDetailUiState
import com.example.pz.ui.viewmodel.BookDetailViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookDetailScreen(
    book: Book,
    onBackClick: () -> Unit
) {
    val viewModel: BookDetailViewModel = viewModel()
    
    val uiState by viewModel.uiState.collectAsState()
    
    LaunchedEffect(book) {
        viewModel.loadBookDetail(book)
    }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Szczegóły książki") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Wróć")
                    }
                }
            )
        }
    ) { padding ->
        when (val state = uiState) {
            is BookDetailUiState.Loading -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }
            is BookDetailUiState.Success -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding)
                        .verticalScroll(rememberScrollState())
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    AsyncImage(
                        model = book.getCoverUrl("L"),
                        contentDescription = state.book.title,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(300.dp),
                        contentScale = ContentScale.Fit
                    )
                    
                    Text(
                        text = state.book.title,
                        style = MaterialTheme.typography.headlineMedium
                    )
                    
                    state.book.authors?.let { authors ->
                        Text(
                            text = "Autorzy: ${authors.joinToString(", ") { it.name }}",
                            style = MaterialTheme.typography.bodyLarge
                        )
                    }
                    
                    state.book.firstPublishYear?.let { year ->
                        Text(
                            text = "Rok publikacji: $year",
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                    
                    val description = state.workDetail.getDescription()
                    if (description.isNotEmpty()) {
                        Text(
                            text = "Opis:",
                            style = MaterialTheme.typography.titleMedium
                        )
                        Text(
                            text = description,
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                    
                    Button(
                        onClick = { viewModel.toggleFavorite(book.getWorkId()) },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(
                            imageVector = if (state.isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                            contentDescription = null
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = if (state.isFavorite) "Usuń z ulubionych" else "Dodaj do ulubionych"
                        )
                    }
                }
            }
            is BookDetailUiState.Error -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Text(
                            text = "Błąd: ${state.message}",
                            style = MaterialTheme.typography.bodyLarge
                        )
                        Button(onClick = { viewModel.loadBookDetail(book) }) {
                            Text("Spróbuj ponownie")
                        }
                    }
                }
            }
        }
    }
}
