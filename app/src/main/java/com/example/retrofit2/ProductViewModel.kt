package com.example.retrofit2

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class ProductViewModel: ViewModel() {
    private val _products = MutableLiveData<List<ProductModelItem>>()
    val products: LiveData<List<ProductModelItem>> get() = _products

    init {
        refreshProducts()
    }

    fun refreshProducts() {
        viewModelScope.launch {
            fetchProducts()
        }
    }

    private suspend fun fetchProducts() {
        try {
            val response = ApiClient.apiService.getProducts()
            _products.postValue(response)
        }
        catch (e: Exception) {
            e.printStackTrace()
        }
    }

}