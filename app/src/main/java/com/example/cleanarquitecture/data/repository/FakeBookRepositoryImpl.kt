package com.example.cleanarquitecture.data.repository

import com.example.cleanarquitecture.domain.model.Book
import com.example.cleanarquitecture.domain.repository.BookRepository

class FakeBookRepositoryImpl : BookRepository {
    private val books = mutableListOf<Book>()

    override fun getBooks(): List<Book> = books.toList()
    override fun addBook(book: Book) { books.add(book) }
    override fun removeBook(book: Book) { books.remove(book) }
}