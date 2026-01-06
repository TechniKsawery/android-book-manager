package com.example.bookmanager

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import coil.compose.AsyncImage
import com.example.bookmanager.data.model.Work
import com.example.bookmanager.data.repository.BookRepository
import com.example.bookmanager.ui.komponenty.BookListItem1
import com.example.bookmanager.ui.theme.BookManagerTheme
import com.example.bookmanager.viewmodel.HomeViewModel
import com.example.bookmanager.viewmodel.DetailViewModel
import com.example.bookmanager.viewmodel.FavoritesViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BookManagerTheme {
                BookExplorerApp()
            }
        }
    }
}

@Composable
fun BookExplorerApp() {
    val context = LocalContext.current
    val repository = remember { BookRepository(context) }
    val navController = rememberNavController()
    var selectedWork: Work? by remember { mutableStateOf(null) }

    NavHost(navController = navController, startDestination = "list") {
        composable("list") {
            val viewModel = remember { HomeViewModel(repository) }
            HomeScreen(
                viewModel = viewModel,
                onBookClick = { work ->
                    selectedWork = work
                    navController.navigate("detail")
                },
                onFavoritesClick = {
                    navController.navigate("favorites")
                }
            )
        }

        composable("detail") {
            selectedWork?.let { work ->
                val viewModel = remember { DetailViewModel(repository, work) }
                BookDetailScreen(
                    work = work,
                    viewModel = viewModel,
                    onBack = { navController.popBackStack() }
                )
            }
        }

        composable("favorites") {
            val viewModel = remember { FavoritesViewModel(repository) }
            FavoritesScreen(
                viewModel = viewModel,
                onBookClick = { work ->
                    selectedWork = work
                    navController.navigate("detail")
                },
                onBack = { navController.popBackStack() }
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    viewModel: HomeViewModel,
    onBookClick: (Work) -> Unit,
    onFavoritesClick: () -> Unit
) {
    val booksList by viewModel.books.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val errorMessage by viewModel.error.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = "Book Explorer") },
                actions = {
                    IconButton(onClick = onFavoritesClick) {
                        Icon(Icons.Default.Favorite, contentDescription = "Ulubione")
                    }
                }
            )
        }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            when {
                isLoading -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                }
                errorMessage != null -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.padding(16.dp)
                        ) {
                            Text(
                                text = errorMessage ?: "",
                                style = MaterialTheme.typography.bodyLarge,
                                textAlign = TextAlign.Center,
                                color = MaterialTheme.colorScheme.error
                            )
                            Spacer(modifier = Modifier.height(16.dp))
                            Button(
                                onClick = { viewModel.loadBooks() }
                            ) {
                                Text("Spróbuj ponownie")
                            }
                        }
                    }
                }
                else -> {
                    LazyColumn {
                        items(booksList.size) { index ->
                            val work = booksList[index]
                            Modifier.BookListItem1(
                                work = work
                            ) { onBookClick(work) }
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookDetailScreen(
    work: Work,
    viewModel: DetailViewModel,
    onBack: () -> Unit
) {
    val detail by viewModel.detail.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val isFavorite by viewModel.isFavorite.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = "Szczegóły książki") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Wstecz")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { viewModel.toggleFavorite() }
            ) {
                Icon(
                    imageVector = if (isFavorite) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                    contentDescription = if (isFavorite) "Usuń z ulubionych" else "Dodaj do ulubionych"
                )
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            work.cover_id?.let { coverId ->
                AsyncImage(
                    model = "https://covers.openlibrary.org/b/id/$coverId-L.jpg",
                    contentDescription = "Okładka",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(300.dp),
                    contentScale = ContentScale.Fit,
                    placeholder = ColorPainter(
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.3f)
                    ),
                    error = ColorPainter(
                        MaterialTheme.colorScheme.error.copy(alpha = 0.3f)
                    )
                )
                Spacer(modifier = Modifier.height(16.dp))
            }

            Text(
                text = work.title,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))

            work.authors?.firstOrNull()?.let { author ->
                Text(
                    text = "Autor: ${author.name}",
                    style = MaterialTheme.typography.bodyLarge
                )
                Spacer(modifier = Modifier.height(8.dp))
            }

            work.first_publish_year?.let { year ->
                Text(
                    text = "Rok publikacji: $year",
                    style = MaterialTheme.typography.bodyMedium
                )
                Spacer(modifier = Modifier.height(8.dp))
            }

            work.number_of_pages_median?.let { pages ->
                Text(
                    text = "Liczba stron: $pages",
                    style = MaterialTheme.typography.bodyMedium
                )
                Spacer(modifier = Modifier.height(16.dp))
            }

            detail?.description?.let { desc ->
                Text(
                    text = "Opis:",
                    style = MaterialTheme.typography.titleMedium
                )
                Spacer(modifier = Modifier.height(8.dp))
                val descText = when (desc) {
                    is String -> desc
                    else -> desc.toString()
                }
                Text(
                    text = descText,
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            if (isLoading) {
                Spacer(modifier = Modifier.height(16.dp))
                CircularProgressIndicator()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FavoritesScreen(
    viewModel: FavoritesViewModel,
    onBookClick: (Work) -> Unit,
    onBack: () -> Unit
) {
    val favoriteBooks by viewModel.favorites.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = "Ulubione książki") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Wstecz")
                    }
                }
            )
        }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            when {
                isLoading -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                }
                favoriteBooks.isEmpty() -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Brak ulubionych książek",
                            style = MaterialTheme.typography.bodyLarge,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(16.dp)
                        )
                    }
                }
                else -> {
                    LazyColumn {
                        items(favoriteBooks.size) { index ->
                            val work = favoriteBooks[index]
                            Modifier.BookListItem1(
                                work = work
                            ) { onBookClick(work) }
                        }
                    }
                }
            }
        }
    }
}
