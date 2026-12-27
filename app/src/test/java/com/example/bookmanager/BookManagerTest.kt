package com.example.bookmanager

import com.example.bookmanager.data.api.RetrofitInstance
import com.example.bookmanager.data.model.Work
import com.example.bookmanager.data.repository.BookRepository
import com.example.bookmanager.data.repository.FavoritesStorage
import com.example.bookmanager.viewmodel.DetailViewModel
import com.example.bookmanager.viewmodel.FavoritesViewModel
import com.example.bookmanager.viewmodel.HomeViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import kotlinx.coroutines.withTimeout
import okhttp3.mockwebserver.Dispatcher
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import okhttp3.mockwebserver.RecordedRequest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

/** Testy przechodzą przez Retrofit i parser JSON; Open Library udaje lokalny serwer. */
@OptIn(ExperimentalCoroutinesApi::class)
class BookManagerTest {
    private val server = MockWebServer()
    private val storage = object : FavoritesStorage {
        var saved = emptySet<String>()
        override fun load() = saved
        override fun save(favorites: Set<String>) {
            saved = favorites
        }
    }
    private lateinit var repository: BookRepository
    private var online = true

    private val responses = mapOf(
        "/subjects/fiction.json?limit=20" to """
            {"work_count": 2, "works": [
              {"key": "/works/OL1W", "title": "Lalka", "authors": [{"name": "Bolesław Prus"}], "cover_id": 11, "first_publish_year": 1890},
              {"key": "/works/OL2W", "title": "Solaris", "authors": [], "cover_id": null}
            ]}""",
        "/works/OL1W.json" to """{"title": "Lalka", "description": "Powieść o Wokulskim."}""",
        "/works/OL2W.json" to """{"title": "Solaris", "description": {"type": "/type/text", "value": "Stacja nad oceanem."}}""",
        "/works/OL3W.json" to """{"title": "Ferdydurke", "covers": [33]}"""
    )

    @Before
    fun setUp() {
        Dispatchers.setMain(UnconfinedTestDispatcher())
        server.dispatcher = object : Dispatcher() {
            override fun dispatch(request: RecordedRequest): MockResponse {
                val body = responses[request.path]
                return if (online && body != null) MockResponse().setBody(body) else MockResponse().setResponseCode(503)
            }
        }
        server.start()
        repository = BookRepository(RetrofitInstance.create(server.url("/").toString()), storage)
    }

    @After
    fun tearDown() {
        server.shutdown()
        Dispatchers.resetMain()
    }

    private fun waitFor(isLoading: StateFlow<Boolean>) = runBlocking {
        withTimeout(5_000) { isLoading.first { !it } }
    }

    private fun work(key: String) = Work(key, "Tytuł", null, null, null, null)

    @Test
    fun `lista książek trafia na ekran główny`() {
        val viewModel = HomeViewModel(repository)
        waitFor(viewModel.isLoading)

        assertEquals(listOf("Lalka", "Solaris"), viewModel.books.value.map { it.title })
        assertEquals("Bolesław Prus", viewModel.books.value.first().authors?.first()?.name)
        assertNull(viewModel.error.value)
    }

    @Test
    fun `po błędzie połączenia można spróbować ponownie`() {
        online = false
        val viewModel = HomeViewModel(repository)
        waitFor(viewModel.isLoading)
        assertNotNull(viewModel.error.value)

        online = true
        viewModel.loadBooks()
        waitFor(viewModel.isLoading)
        assertNull(viewModel.error.value)
        assertEquals(2, viewModel.books.value.size)
    }

    @Test
    fun `opis książki może być tekstem albo obiektem`() {
        val asText = DetailViewModel(repository, work("/works/OL1W"))
        val asObject = DetailViewModel(repository, work("/works/OL2W"))
        waitFor(asText.isLoading)
        waitFor(asObject.isLoading)

        assertEquals("Powieść o Wokulskim.", asText.detail.value?.descriptionText)
        assertEquals("Stacja nad oceanem.", asObject.detail.value?.descriptionText)
    }

    @Test
    fun `serduszko dodaje i usuwa książkę z ulubionych`() {
        val viewModel = DetailViewModel(repository, work("/works/OL1W"))
        assertFalse(viewModel.isFavorite.value)

        viewModel.toggleFavorite()
        assertTrue(viewModel.isFavorite.value)
        assertEquals(setOf("/works/OL1W"), storage.saved)

        viewModel.toggleFavorite()
        assertFalse(viewModel.isFavorite.value)
        assertTrue(storage.saved.isEmpty())
    }

    @Test
    fun `ulubione zawierają też książki spoza aktualnej listy`() {
        storage.saved = setOf("/works/OL2W", "/works/OL3W")
        val viewModel = FavoritesViewModel(repository)
        viewModel.loadFavorites()
        waitFor(viewModel.isLoading)

        assertEquals(listOf("Solaris", "Ferdydurke"), viewModel.favorites.value.map { it.title })
        assertEquals(33, viewModel.favorites.value.last().cover_id)
    }

    @Test
    fun `brak połączenia nie wygląda jak pusta lista ulubionych`() {
        storage.saved = setOf("/works/OL1W")
        online = false
        val viewModel = FavoritesViewModel(repository)
        viewModel.loadFavorites()
        waitFor(viewModel.isLoading)

        assertNotNull(viewModel.error.value)
    }
}
