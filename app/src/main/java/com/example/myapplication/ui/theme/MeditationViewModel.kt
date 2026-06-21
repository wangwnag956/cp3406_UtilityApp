package com.example.myapplication.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.QuoteRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class MeditationViewModel(
    private val quoteRepository: QuoteRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(MeditationUiState())
    val uiState: StateFlow<MeditationUiState> = _uiState.asStateFlow()

    init {
        loadQuote()
    }

    fun addMeditationMinutes(minutes: Int) {
        _uiState.update { currentState ->
            val newCompletedMinutes = currentState.completedMinutes + minutes
            val newGoalMinutes = newCompletedMinutes.coerceAtLeast(currentState.goalMinutes)

            currentState.copy(
                completedMinutes = newCompletedMinutes,
                goalMinutes = newGoalMinutes
            )
        }
    }

    fun resetMeditationProgress() {
        _uiState.update { currentState ->
            currentState.copy(
                completedMinutes = 0
            )
        }
    }

    fun updateGoalMinutes(goalMinutes: Int) {
        _uiState.update { currentState ->
            currentState.copy(
                goalMinutes = goalMinutes,
                completedMinutes = currentState.completedMinutes.coerceAtMost(goalMinutes)
            )
        }
    }

    fun updateShowPercentage(showPercentage: Boolean) {
        _uiState.update { currentState ->
            currentState.copy(
                showPercentage = showPercentage
            )
        }
    }

    fun updateMood(mood: MeditationMood) {
        _uiState.update { currentState ->
            currentState.copy(
                selectedMood = mood
            )
        }
    }

    fun loadQuote() {
        viewModelScope.launch {
            _uiState.update { currentState ->
                currentState.copy(
                    isQuoteLoading = true,
                    quoteError = null
                )
            }

            try {
                val quote = quoteRepository.getMindfulQuote()

                _uiState.update { currentState ->
                    currentState.copy(
                        quoteText = quote.q,
                        quoteAuthor = quote.a,
                        isQuoteLoading = false,
                        quoteError = null
                    )
                }
            } catch (exception: Exception) {
                _uiState.update { currentState ->
                    currentState.copy(
                        isQuoteLoading = false,
                        quoteError = "Could not load quote. Please try again."
                    )
                }
            }
        }
    }
}