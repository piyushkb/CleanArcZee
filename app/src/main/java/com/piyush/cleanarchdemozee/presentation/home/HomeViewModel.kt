package com.piyush.cleanarchdemozee.presentation.home
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.piyush.domain.usecase.GetProductsUseCase
import com.piyush.domain.usecase.RefreshProductsUseCase
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class HomeViewModel(
    private val getProducts: GetProductsUseCase,
    private val refreshProducts: RefreshProductsUseCase
) : ViewModel() {

    val products = getProducts().stateIn(
        viewModelScope,
        SharingStarted.Lazily,
        emptyList()
    )

    fun refresh() {
        viewModelScope.launch {
            refreshProducts()
        }
    }
}
