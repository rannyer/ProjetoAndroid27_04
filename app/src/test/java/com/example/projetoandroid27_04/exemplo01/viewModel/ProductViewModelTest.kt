package com.example.projetoandroid27_04.exemplo01.viewModel

import com.example.projetoandroid27_04.exemplo01.viewmodel.ProductViewModel
import org.junit.Assert.assertEquals
import org.junit.Test

class ProductViewModelTest {

    @Test
    fun `quando carregar produtos deve atualizar a lista`(){
        val viewModel = ProductViewModel()

        viewModel.loadProduts()

        val state = viewModel.uiState.value

        assertEquals(false, state.isLoading)
        assertEquals(3, state.products.size)
        assertEquals("Notebook", state.products[0].name)
        assertEquals(null,state.errorMesssage)
    }
    @Test
    fun `quando limpar produtos deve deixar lista vazia`(){
        val viewModel = ProductViewModel()

        viewModel.loadProduts()
        viewModel.clearProducts()

        val state = viewModel.uiState.value

        assertEquals(true, state.products.isEmpty())
    }
}