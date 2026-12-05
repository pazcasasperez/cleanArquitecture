package com.example.cleanarquitecture.presentation.book

import com.example.cleanarquitecture.domain.model.Book

data class BooksUiState(
    val books: List<Book> = emptyList(),
    val errorMessage: String = "",
    val canDraw: Boolean = false
)