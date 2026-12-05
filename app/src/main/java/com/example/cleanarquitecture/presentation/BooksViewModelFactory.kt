package com.example.cleanarquitecture.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.cleanarquitecture.di.AppContainer
import com.example.cleanarquitecture.presentation.book.BooksViewModel

class BooksViewModelFactory : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {

        @Suppress("UNCHECKED_CAST")
        return BooksViewModel(
            AppContainer.getBooksUseCase,
            AppContainer.addBookUseCase,
            AppContainer.removeBookUseCase
        ) as T
    }
}