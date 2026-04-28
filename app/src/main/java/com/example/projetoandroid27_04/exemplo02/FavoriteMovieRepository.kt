package com.example.projetoandroid27_04.exemplo02

interface FavoriteMovieRepository {
    fun getFavorites(): List<FavoriteMovie>
    fun addFavorite(movie: FavoriteMovie)
}