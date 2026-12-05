package com.example.cleanarquitecture.domain.usecase

import com.example.cleanarquitecture.domain.model.Book
import com.example.cleanarquitecture.domain.repository.BookRepository

class RemoveBookUseCase (
    private val repository: BookRepository
) {
    operator fun invoke(book: Book) = repository.removeBook(book)
}
