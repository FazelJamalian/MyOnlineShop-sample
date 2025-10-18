package com.fastjetservice.myonlineshop.ui.screens.products

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fastjetservice.myonlineshop.domain.model.Product
import com.fastjetservice.myonlineshop.domain.repository.ProductRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProductViewModel @Inject constructor(
    private val productRepository: ProductRepository
) : ViewModel() {

    private val _products = mutableStateOf<List<Product>>(emptyList())
    val products: State<List<Product>> = _products


    init {
        loadProducts()
    }

    fun loadProducts() {
        viewModelScope.launch {

            try {
                productRepository.refreshProducts()
                productRepository.getProducts().collect { products ->
                    _products.value = products
                }

            } catch (_: Exception) {


            }
        }
    }
}
