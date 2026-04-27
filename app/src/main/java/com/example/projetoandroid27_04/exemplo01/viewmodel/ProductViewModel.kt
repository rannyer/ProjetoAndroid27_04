package com.example.projetoandroid27_04.exemplo01.viewmodel

import androidx.compose.foundation.interaction.HoverInteraction
import androidx.lifecycle.ViewModel
import com.example.projetoandroid27_04.exemplo01.data.repositories.ProductRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class ProductViewModel(
    private val repository: ProductRepository = ProductRepository()
): ViewModel() {
    private val  _uiState = MutableStateFlow(ProductUiState())
    val uiState: StateFlow<ProductUiState> = _uiState

    fun loadProduts(){
        _uiState.value = _uiState.value.copy(
            isLoading =  true,
            errorMesssage =   null
        )

        try {
            val products = repository.getProducts()
            _uiState.value = _uiState.value.copy(
                isLoading = false,
                products = products
            )

        }catch (e: Exception){
            _uiState.value = _uiState.value.copy(
                isLoading = false,
                errorMesssage =  "Erro ao carregar produtos"
            )
        }
    }

    fun clearProducts(){
        _uiState.value = _uiState.value.copy(
            products = emptyList()
        )
    }
}