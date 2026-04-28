package com.example.projetoandroid27_04.exemplo02

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class FavoriteMovieViewModel(
    private val repository: FavoriteMovieRepository
): ViewModel() {

    private val _uiState = MutableStateFlow(FavoriteMovieUiState())
    val uiState: StateFlow<FavoriteMovieUiState> = _uiState

    fun loadFavorites(){
        try{
            val favorites = repository.getFavorites()

            _uiState.value = _uiState.value.copy(
                favorites = favorites,
                error = null
            )
        }catch (e: Exception){
            _uiState.value = _uiState.value.copy(
                error = "Erro ao carregar os favoritos"
            )
        }
    }

    fun addFavorite(movie: FavoriteMovie){
        try{
            val currentFavorites = _uiState.value.favorites

            val alreadyExists = currentFavorites.any { it.id == movie.id }



            if(alreadyExists){
                _uiState.value = _uiState.value.copy(
                    message = null,
                    error = "Filma ja esta nos favoritos"
                )
                return
            }
            repository.addFavorite(movie)

            _uiState.value = _uiState.value.copy(
                favorites = currentFavorites + movie,
                message = "FIlme adicionado aos favoritos",
                error = null
            )
        }catch (e: Exception){
            _uiState.value = _uiState.value.copy(
                message = null,
                error = "Erro ao adicionar favorito"
            )
        }
    }


}