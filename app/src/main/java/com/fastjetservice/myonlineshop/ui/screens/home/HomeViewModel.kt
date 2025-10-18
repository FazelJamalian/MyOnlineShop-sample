package com.fastjetservice.myonlineshop.ui.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fastjetservice.myonlineshop.domain.model.HomeData
import com.fastjetservice.myonlineshop.domain.use_cases.GetHomeDataUseCase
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
class HomeViewModel @Inject constructor(
    private val getHomeDataUseCase: GetHomeDataUseCase
) : ViewModel() {

    var isLoading = false

    // Expose a single state object for the UI to observe
    private val _homeData = MutableStateFlow(HomeData(ArrayList(), ArrayList(), ArrayList()))
    val homeData: StateFlow<HomeData> = _homeData.asStateFlow()

    init {
        loadHomeData()
    }


    fun loadHomeData() {
        viewModelScope.launch {
            getHomeDataUseCase()
                .onStart {
                    isLoading = true
                }

                .catch { exception ->
                    // Handle errors
                }
                .collect { data ->
                    // Update the state with the new data
                    _homeData.update { data }
                }
            isLoading = false
        }
    }
}
