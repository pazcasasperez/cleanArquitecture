package com.example.cleanarquitecture.domain.repository

import com.example.cleanarquitecture.domain.model.Book

interface BookRepository {
    fun getBooks(): List<Book>
    fun addBook(book: Book)
    fun removeBook(book: Book)
}