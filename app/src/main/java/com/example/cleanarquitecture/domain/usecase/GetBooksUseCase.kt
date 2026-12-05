package com.example.cleanarquitecture.domain.usecase

import com.example.cleanarquitecture.domain.model.Book
import com.example.cleanarquitecture.domain.repository.BookRepository

class GetBooksUseCase (
    private val repository: BookRepository
) {
    operator fun invoke(): List<Book> = repository.getBooks()
}