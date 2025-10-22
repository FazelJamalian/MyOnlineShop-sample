package com.fastjetservice.myonlineshop.ui.screens.products

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fastjetservice.myonlineshop.domain.model.Category
import com.fastjetservice.myonlineshop.domain.model.Product
import com.fastjetservice.myonlineshop.domain.model.SingleProduct
import com.fastjetservice.myonlineshop.domain.use_case.GetCategoriesDataUseCase
import com.fastjetservice.myonlineshop.domain.use_case.GetProductDetailsUseCase
import com.fastjetservice.myonlineshop.domain.use_case.GetProductsDataUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProductViewModel @Inject constructor(
    private val productUseCase: GetProductsDataUseCase,
    private val categoriesUseCase: GetCategoriesDataUseCase,
    private val getProductDetailsUseCase: GetProductDetailsUseCase
) : ViewModel() {
    var isLoading = false

    private val _categories = MutableStateFlow(ArrayList<Category>())
    val categories: StateFlow<ArrayList<Category>> = _categories.asStateFlow()

    private val _products = MutableStateFlow(ArrayList<Product>())
    val products: StateFlow<ArrayList<Product>> = _products

    private val _singleProduct = mutableStateOf<SingleProduct?>(null)
    val singleProduct: State<SingleProduct?> = _singleProduct


    init {
        getProducts()
        getCategories()
    }

    fun getProducts() {
        viewModelScope.launch {
            productUseCase()
                .onStart {
                    isLoading = true
                }

                .catch { exception ->
                    // Handle errors
                }
                .collect { data ->
                    // Update the state with the new data
                    _products.update { data }
                }
            isLoading = false
        }
    }

    fun getCategories() {
        viewModelScope.launch {
            categoriesUseCase()
                .onStart {
                    isLoading = true
                }

                .catch { exception ->
                    // Handle errors
                }
                .collect { data ->
                    // Update the state with the new data
                    _categories.update { data }
                }
            isLoading = false
        }
    }

    fun getProductById(productId: Int) {
        viewModelScope.launch {
            try {
                val productDetails = getProductDetailsUseCase(productId)
                _singleProduct.value = productDetails
            } catch (_: Exception) {
                _singleProduct.value = null
            }

        }
    }
}