package com.example.projetoandroid27_04.exemplo02

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class MoviewReviewViewModel(
    private val repository: MovieReviewRepository
) {
    private val _message = MutableStateFlow<String?>(null)
    val message : StateFlow<String?> = _message

    fun submitReview(id:Int, ratingText:String, comment:String){
        val rating = ratingText.toIntOrNull()



        if(rating == null || rating !in 1..5){
            _message.value = "Nota invalida"
            return
        }

        val review = MovieReview(
            movieId = id,
            rating = rating,
            comment = comment
        )
        repository.sendReview(review)
        _message.value = "Review enviada com sucesso"


    }
}