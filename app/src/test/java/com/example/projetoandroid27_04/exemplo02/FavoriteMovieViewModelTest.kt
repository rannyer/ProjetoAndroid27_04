package com.example.projetoandroid27_04.exemplo02

import io.mockk.Runs
import io.mockk.clearAllMocks
import io.mockk.every
import io.mockk.just
import io.mockk.mockk
import io.mockk.slot
import io.mockk.verify
import io.mockk.verifyOrder
import kotlinx.coroutines.flow.compose
import org.junit.Assert
import org.junit.experimental.theories.suppliers.TestedOn
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

class FavoriteMovieViewModelTest{

    private val repository = mockk<FavoriteMovieRepository>();
    private lateinit var viewModel : FavoriteMovieViewModel


    @BeforeEach
    fun setup(){
        clearAllMocks()
        viewModel = FavoriteMovieViewModel(repository)
    }

    @Test
    fun deveCarregarFavoritosComSucesso(){
        val movies = listOf(
            FavoriteMovie(1, "Senhor do aneis", "Fantasia"),
            FavoriteMovie(2, "O Kotlin veste prada", "Ação"),
        )

        every { repository.getFavorites() } returns movies

        viewModel.loadFavorites()

        val state = viewModel.uiState.value

        assertEquals(2, state.favorites.size)
        assertEquals("Senhor do aneis", state.favorites[0].title)
        assertEquals(null, state.error)
    }

    @Test
    fun `deve adicionar filme aos favoritos`(){
        val movie = FavoriteMovie(1, "Harry Kotlin", "Fantasia")

        every { repository.addFavorite(movie) } just Runs

        viewModel.addFavorite(movie)

        val state = viewModel.uiState.value

        assertEquals(1, state.favorites.size)
        assertEquals("FIlme adicionado aos favoritos", state.message)
        assertEquals(null, state.error)

        verify(exactly = 1) {
            repository.addFavorite(movie)
        }

    }
    @Test
    fun `deve mostrar erro quando repository falhar ao adicionar`(){
        val movie = FavoriteMovie(1, "Vingakotlins", "Acao")

        every { repository.addFavorite(movie) } throws RuntimeException()

        viewModel.addFavorite(movie)

        val state = viewModel.uiState.value

        assertTrue(state.favorites.isEmpty() )
        assertEquals("Erro ao adicionar favorito", state.error)
        assertEquals(null, state.message)

        verifyOrder {
            viewModel.addFavorite(movie)
            repository.addFavorite(movie)
        }
    }

    @Test
    fun `verificar argumento`(){
        val slot = slot<FavoriteMovie>()

        every { repository.addFavorite(capture(slot)) } just Runs

        viewModel.addFavorite(
            FavoriteMovie(1, "Kotlin do Futuro", "Ficcao")
        )

        assertEquals("Kotlin do Futuro", slot.captured.title)


    }







}