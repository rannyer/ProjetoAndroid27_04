package com.example.projetoandroid27_04.exemplo01.data.repositories

import com.example.projetoandroid27_04.exemplo01.data.Product

class ProductRepository {
    fun getProducts():List<Product>{
        return listOf(
            Product(1, "Notebook", 3500.0),
            Product(1, "Mouse", 89.90),
            Product(1, "Telcado", 159.90),
        )
    }
}