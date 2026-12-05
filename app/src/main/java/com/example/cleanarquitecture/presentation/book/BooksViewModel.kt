package com.example.cleanarquitecture.presentation.book

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.cleanarquitecture.domain.model.Book
import com.example.cleanarquitecture.domain.usecase.AddBookUseCase
import com.example.cleanarquitecture.domain.usecase.GetBooksUseCase
import com.example.cleanarquitecture.domain.usecase.RemoveBookUseCase

class BooksViewModel(
    private val getBooksUseCase: GetBooksUseCase,
    private val addBookUseCase: AddBookUseCase,
    private val removeBookUseCase: RemoveBookUseCase
) : ViewModel() {

    private val _uiState = MutableLiveData(BooksUiState())
    val uiState: LiveData<BooksUiState> get() = _uiState

    init {
        updateState("")
    }
    fun onRefresh() {
        updateState("")
    }
    fun onAddBook(title: String) {
        val added = addBookUseCase(title)
        if (added) {
            updateState("")
        } else {
            updateState("Escribe un título que no esté ya en la lista")
        }
    }

    fun onRemoveBook(book: Book) {
        removeBookUseCase(book)
        updateState("")
    }

    private fun updateState(error: String) {
        val books = getBooksUseCase()
        _uiState.value = BooksUiState(
            books = books,
            errorMessage = error,
            canDraw = books.size >= 2
        )
    }
}