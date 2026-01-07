# Book Explorer

Aplikacja mobilna do przeglądania książek z Open Library API.

## Funkcjonalności

### Zaimplementowane (10 pkt)

1. **HomeScreen - Lista książek** (2.5 pkt)
   - Pobieranie listy książek z API Open Library
   - Wyświetlanie w LazyColumn
   - Pokazywanie okładki, tytułu, autora i roku publikacji
   - Stan ładowania z CircularProgressIndicator
   - Obsługa błędów z przyciskiem "Spróbuj ponownie"

2. **BookDetailScreen - Szczegóły książki** (2.5 pkt)
   - Wyświetlanie dużej okładki
   - Pełny tytuł, autorzy, rok publikacji
   - Opis książki pobrany z API
   - Przycisk dodawania/usuwania z ulubionych

3. **System ulubionych - SharedPreferences** (2 pkt)
   - FavoritesManager do zarządzania ulubionymi
   - Trwałe zapisywanie ulubionych książek
   - Funkcje: addFavorite, removeFavorite, isFavorite, getFavorites

4. **Nawigacja między ekranami** (1 pkt)
   - Navigation Compose
   - Przejścia między Home, BookDetail i Favorites
   - Przekazywanie obiektów Book przez nawigację

5. **Obsługa błędów i stanów ładowania** (1 pkt)
   - Sealed classes dla stanów UI
   - CircularProgressIndicator podczas ładowania
   - Komunikaty błędów z możliwością ponowienia

6. **Estetyka UI** (1 pkt)
   - Material 3 Design
   - Spójne odstępy i typografia
   - Ikony i przyciski
   - Ładowanie obrazów z Coil

## Architektura

Projekt wykorzystuje architekturę MVVM:

### Warstwa Data
- **Model**: Book, BookResponse, WorkDetail
- **API**: OpenLibraryApiService, RetrofitClient
- **Local**: FavoritesManager (SharedPreferences)
- **Repository**: BookRepository

### Warstwa UI
- **ViewModels**: HomeViewModel, BookDetailViewModel, FavoritesViewModel
- **Screens**: HomeScreen, BookDetailScreen, FavoritesScreen
- **Navigation**: Navigation.kt z sealed class Screen

## Technologie

- **Kotlin** - język programowania
- **Jetpack Compose** - UI framework
- **Navigation Compose** - nawigacja
- **Retrofit** - komunikacja z API
- **Coil** - ładowanie obrazów
- **ViewModel** - zarządzanie stanem
- **StateFlow** - reaktywne dane
- **SharedPreferences** - lokalne przechowywanie danych

## API Endpoints

1. Lista książek: `https://openlibrary.org/subjects/fiction.json?limit=20`
2. Szczegóły książki: `https://openlibrary.org/works/{id}.json`
3. Okładki: `https://covers.openlibrary.org/b/id/{cover_id}-M.jpg` (M/L rozmiar)

## Struktura projektu

```
app/src/main/java/com/example/pz/
├── MainActivity.kt
├── data/
│   ├── api/
│   │   ├── OpenLibraryApiService.kt
│   │   └── RetrofitClient.kt
│   ├── local/
│   │   └── FavoritesManager.kt
│   ├── model/
│   │   ├── Book.kt
│   │   ├── BookResponse.kt
│   │   └── WorkDetail.kt
│   └── repository/
│       └── BookRepository.kt
└── ui/
    ├── navigation/
    │   └── Navigation.kt
    ├── screen/
    │   ├── HomeScreen.kt
    │   ├── BookDetailScreen.kt
    │   ├── FavoritesScreen.kt
    │   └── ViewModelFactories
    ├── theme/
    │   ├── Color.kt
    │   ├── Theme.kt
    │   └── Type.kt
    └── viewmodel/
        ├── HomeViewModel.kt
        ├── BookDetailViewModel.kt
        └── FavoritesViewModel.kt
```

## Uruchomienie

1. Otwórz projekt w Android Studio
2. Zsynchronizuj Gradle
3. Uruchom aplikację na emulatorze lub urządzeniu

## Wymagania

- Android Studio Arctic Fox lub nowszy
- minSdk 24 (Android 7.0)
- targetSdk 35
- Połączenie internetowe do pobierania danych
