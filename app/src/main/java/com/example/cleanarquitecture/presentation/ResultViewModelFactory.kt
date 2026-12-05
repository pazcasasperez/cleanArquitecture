package com.example.cleanarquitecture.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.cleanarquitecture.di.AppContainer
import com.example.cleanarquitecture.presentation.result.ResultViewModel

class ResultViewModelFactory : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {

        @Suppress("UNCHECKED_CAST")
        return ResultViewModel(
            AppContainer.drawBookUseCase
        ) as T
    }
}