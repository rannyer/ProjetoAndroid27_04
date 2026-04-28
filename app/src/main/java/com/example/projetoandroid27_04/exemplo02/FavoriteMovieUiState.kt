package com.example.projetoandroid27_04.exemplo02

data class FavoriteMovieUiState(
    val favorites: List<FavoriteMovie> = emptyList(),
    val message: String? = null,
    val error:String? = null
)
