package com.example.myapplication.ui

enum class MeditationMood(
    val displayName: String
) {
    CALM("Calm"),
    FOCUS("Focus"),
    GRATITUDE("Gratitude"),
    MOTIVATION("Motivation")
}

data class MeditationUiState(
    val goalMinutes: Int = 10,
    val completedMinutes: Int = 0,
    val showPercentage: Boolean = true,
    val selectedMood: MeditationMood = MeditationMood.CALM,
    val quoteText: String = "Take a deep breath and begin again.",
    val quoteAuthor: String = "Mindful Minute",
    val isQuoteLoading: Boolean = false,
    val quoteError: String? = null
) {
    val progress: Float
        get() = if (goalMinutes <= 0) {
            0f
        } else {
            (completedMinutes.toFloat() / goalMinutes.toFloat()).coerceIn(0f, 1f)
        }

    val progressPercentage: Int
        get() = (progress * 100).toInt()

    val isGoalReached: Boolean
        get() = completedMinutes >= goalMinutes
}