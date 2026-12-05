package com.example.cleanarquitecture.domain.usecase

import com.example.cleanarquitecture.domain.model.Book
import com.example.cleanarquitecture.domain.repository.BookRepository

class DrawBookUseCase(
    private val repository: BookRepository
) {
    operator fun invoke(): Book? {
        val books = repository.getBooks()
        if (books.size < 2)  return null

        val winner = books.random()
        repository.removeBook(winner)
        return winner
    }
}