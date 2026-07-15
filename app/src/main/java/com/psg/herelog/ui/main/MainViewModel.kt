package com.psg.herelog.ui.main

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

data class MainUiState(
    val searchQuery : String = "",
    val showFilterSheet : Boolean = false
    // TODO : 나중에 마커 목록, 피러 선택값 등 추가 예쩡
)

@HiltViewModel
class MainViewModel @Inject constructor(
    // TODO: 나중에 FirebaseFirestore 주입 받아서 마커 데이터 불러올 예쩡
) : ViewModel() {

    private val _uiState = MutableStateFlow(MainUiState())
    val uiState : StateFlow<MainUiState> = _uiState.asStateFlow()

    fun onSearchQueryChange(query: String){
        _uiState.value = _uiState.value.copy(searchQuery = query)
    }

    fun onFilterClick(){
        _uiState.value = _uiState.value.copy(showFilterSheet = true)
    }

    fun onFilterDismiss(){
        _uiState.value = _uiState.value.copy(showFilterSheet = false)
    }
}