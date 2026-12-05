package com.example.cleanarquitecture.di

import com.example.cleanarquitecture.data.repository.FakeBookRepositoryImpl
import com.example.cleanarquitecture.domain.repository.BookRepository
import com.example.cleanarquitecture.domain.usecase.AddBookUseCase
import com.example.cleanarquitecture.domain.usecase.DrawBookUseCase
import com.example.cleanarquitecture.domain.usecase.GetBooksUseCase
import com.example.cleanarquitecture.domain.usecase.RemoveBookUseCase


object AppContainer {
    private val repository: BookRepository = FakeBookRepositoryImpl()

    val getBooksUseCase = GetBooksUseCase(repository)
    val addBookUseCase = AddBookUseCase(repository)
    val removeBookUseCase = RemoveBookUseCase(repository)
    val drawBookUseCase = DrawBookUseCase(repository)
}