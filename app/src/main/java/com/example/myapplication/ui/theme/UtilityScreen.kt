package com.example.myapplication.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton

@Composable
fun UtilityScreen(
    viewModel: MeditationViewModel,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Mindful Minute",
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "Track your daily meditation progress.",
            style = MaterialTheme.typography.bodyLarge
        )

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer
            )
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "Today's Goal",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "${uiState.completedMinutes} / ${uiState.goalMinutes} minutes",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold
                )

                LinearProgressIndicator(
                    progress = {
                        uiState.progress
                    },
                    modifier = Modifier.fillMaxWidth()
                )

                if (uiState.showPercentage) {
                    Text(
                        text = "${uiState.progressPercentage}% completed",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }

                if (uiState.isGoalReached) {
                    AssistChip(
                        onClick = {},
                        label = {
                            Text("Goal reached today")
                        }
                    )
                }
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Button(
                onClick = {
                    viewModel.addMeditationMinutes(1)
                },
                modifier = Modifier.weight(1f)
            ) {
                Text("+1 min")
            }

            Button(
                onClick = {
                    viewModel.addMeditationMinutes(5)
                },
                modifier = Modifier.weight(1f)
            ) {
                Text("+5 min")
            }
        }

        OutlinedButton(
            onClick = {
                viewModel.resetMeditationProgress()
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Reset progress")
        }

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Daily Mindfulness Quote",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )

                    IconButton(
                        onClick = {
                            viewModel.loadQuote()
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Refresh,
                            contentDescription = "Refresh quote"
                        )
                    }
                }

                if (uiState.isQuoteLoading) {
                    CircularProgressIndicator()
                } else {
                    Text(
                        text = "\"${uiState.quoteText}\"",
                        style = MaterialTheme.typography.bodyLarge
                    )

                    Text(
                        text = "- ${uiState.quoteAuthor}",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }

                uiState.quoteError?.let { errorMessage ->
                    Text(
                        text = errorMessage,
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Mood category: ${uiState.selectedMood.displayName}",
            style = MaterialTheme.typography.bodyMedium
        )
    }
}
