package com.example.cleanarquitecture.presentation

import android.os.Bundle
import com.example.cleanarquitecture.databinding.ActivityResultBinding
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.cleanarquitecture.presentation.result.ResultViewModel

class ResultActivity : AppCompatActivity() {

    private lateinit var binding: ActivityResultBinding

    private val viewModel: ResultViewModel by viewModels {
        ResultViewModelFactory()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityResultBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupListeners()
        observeUiState()
    }

    private fun setupListeners() {
        binding.btnBack.setOnClickListener { finish() }
    }

    private fun observeUiState() {
        viewModel.uiState.observe(this) { state ->
            binding.tvWinner.text = state.winnerTitle
        }
    }
}