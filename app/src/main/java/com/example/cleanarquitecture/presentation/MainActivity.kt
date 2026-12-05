package com.example.cleanarquitecture.presentation

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.isVisible
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.cleanarquitecture.databinding.ActivityMainBinding
import com.example.cleanarquitecture.presentation.book.BookAdapter
import com.example.cleanarquitecture.presentation.book.BooksViewModel

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private val viewModel: BooksViewModel by viewModels {
        BooksViewModelFactory()
    }

    private val adapter = BookAdapter { book ->
        viewModel.onRemoveBook(book)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        setupListeners()
        observeUiState()
    }

    override fun onResume() {
        super.onResume()
        viewModel.onRefresh()
    }

    private fun setupRecyclerView() {
        binding.rvBooks.layoutManager = LinearLayoutManager(this)
        binding.rvBooks.adapter = adapter
    }

    private fun setupListeners() {
        binding.btnAdd.setOnClickListener {
            viewModel.onAddBook(binding.etTitle.text.toString())
            binding.etTitle.text.clear()
        }
        binding.btnDraw.setOnClickListener {
            startActivity(Intent(this, ResultActivity::class.java))
        }
    }

    private fun observeUiState() {
        viewModel.uiState.observe(this) { state ->
            binding.tvError.text = state.errorMessage
            binding.btnDraw.isEnabled = state.canDraw
            binding.tvEmpty.isVisible = state.books.isEmpty()
            adapter.submitList(state.books)
        }
    }
}