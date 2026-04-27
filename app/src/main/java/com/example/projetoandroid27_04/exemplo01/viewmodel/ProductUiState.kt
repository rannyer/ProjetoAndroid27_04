package com.example.projetoandroid27_04.exemplo01.viewmodel

import com.example.projetoandroid27_04.exemplo01.data.Product

data class ProductUiState(
    val isLoading: Boolean = false,
    val products: List<Product> = emptyList(),
    val errorMesssage: String? = null
)