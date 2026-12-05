package com.example.cleanarquitecture.presentation.result

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.cleanarquitecture.domain.usecase.DrawBookUseCase

class ResultViewModel(
    private val drawBookUseCase: DrawBookUseCase
) : ViewModel() {

    private val _uiState = MutableLiveData(ResultUiState())
    val uiState: LiveData<ResultUiState> get() = _uiState

    init {
        val winner = drawBookUseCase()
        if (winner != null) {
            _uiState.value = ResultUiState(winnerTitle = winner.title)
        }
    }
}