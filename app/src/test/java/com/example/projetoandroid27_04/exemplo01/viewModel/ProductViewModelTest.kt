package com.example.projetoandroid27_04.exemplo01.viewModel

import com.example.projetoandroid27_04.exemplo01.data.Product
import com.example.projetoandroid27_04.exemplo01.data.repositories.ProductRepository
import com.example.projetoandroid27_04.exemplo01.viewmodel.ProductViewModel
import io.mockk.MockKAnnotations
import io.mockk.clearAllMocks
import io.mockk.every
import io.mockk.impl.annotations.MockK
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test

class ProductViewModelTest {

    private lateinit var viewModel : ProductViewModel

    @MockK
    lateinit var repository: ProductRepository


    @BeforeEach
    fun setup(){
        MockKAnnotations.init(this)
        viewModel = ProductViewModel(repository)
    }

    @AfterEach
    fun tearDown(){
        clearAllMocks()
    }

    @Test
    fun `quando carregar produtos deve atualizar a lista`(){
        every { repository.getProducts() } returns listOf(
            Product(1, "Notebook", 3500.0),
            Product(1, "Mouse", 89.90),
            Product(1, "Telcado", 159.90),
        )

        viewModel.loadProduts()

        val state = viewModel.uiState.value

        assertEquals(false, state.isLoading)
        assertEquals(3, state.products.size)
        assertEquals("Notebook", state.products[0].name)
        assertEquals(null,state.errorMesssage)
    }

    fun `quando limpar produtos deve deixar lista vazia`(){
        val viewModel = ProductViewModel()

        viewModel.loadProduts()
        viewModel.clearProducts()

        val state = viewModel.uiState.value

        assertEquals(true, state.products.isEmpty())
    }

    @Test
    @DisplayName("Deve tratar erro ao carregar produtos")
    fun `loadProducts erro`()= runTest {
        every { repository.getProducts() } throws RuntimeException()

        viewModel.loadProduts()

        val state = viewModel.uiState.value

        assertEquals(false, state.isLoading)
        assertEquals(true, state.products.isEmpty())
        assertEquals("Erro ao carregar produtos", state.errorMesssage)

    }





}