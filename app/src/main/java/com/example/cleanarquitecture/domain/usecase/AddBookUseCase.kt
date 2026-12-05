package com.example.cleanarquitecture.domain.usecase

import com.example.cleanarquitecture.domain.model.Book
import com.example.cleanarquitecture.domain.repository.BookRepository

class AddBookUseCase(
    private val repository: BookRepository
) {
    operator fun invoke(title: String): Boolean {
        val cleanTitle = title.trim()
        if (cleanTitle.isEmpty()) {
            return false
        }
        for (book in repository.getBooks()) {
            if (book.title.equals(cleanTitle, ignoreCase = true)) {
                return false
            }
        }
        repository.addBook(Book(cleanTitle))
        return true
    }
}