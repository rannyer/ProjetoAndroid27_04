package com.example.projetoandroid27_04.exemplo02

import io.mockk.MockKAnnotations
import io.mockk.Runs
import io.mockk.every
import io.mockk.impl.annotations.InjectMockKs
import io.mockk.impl.annotations.MockK
import io.mockk.just
import io.mockk.slot
import io.mockk.verify
import io.mockk.verifyOrder
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import kotlin.math.exp

class ReviewTest {
    @MockK
    lateinit var repository : MovieReviewRepository

    @InjectMockKs
    private lateinit var viewModel: MoviewReviewViewModel

    @BeforeEach
    fun setup(){
        MockKAnnotations.init(this)
    }

    @Test
    fun deveEnviarReviewTratadaParaORepository(){
        val reviewSlot = slot<MovieReview>()

        every { repository.sendReview(capture(reviewSlot)) } just Runs

        viewModel.submitReview(
            10,
            "5",
            "Filme excelente"
        )

        val reviewEnviada = reviewSlot.captured

        assertEquals(10, reviewEnviada.movieId)
        assertEquals(5, reviewEnviada.rating)
        assertEquals("Filme excelente", reviewEnviada.comment)

        assertEquals("Review enviada com sucesso", viewModel.message.value)

        verify(exactly = 1) {
            repository.sendReview(any())
        }
    }





}