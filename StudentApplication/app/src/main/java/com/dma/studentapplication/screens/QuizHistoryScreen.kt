package com.dma.studentapplication.screens

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.dma.studentapplication.components.QuizCard
import com.dma.studentapplication.components.QuizPrimaryButton
import com.dma.studentapplication.components.QuizScreenContainer
import com.dma.studentapplication.model.AnswerResult
import com.dma.studentapplication.ui.theme.StudentApplicationTheme

@Composable
fun QuizHistoryScreen(
    onBack: () -> Unit,
    onQuizSelected: (List<AnswerResult>, Int) -> Unit = { _, _ -> }
) {
    QuizScreenContainer {
        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "Quiz History",
            style = MaterialTheme.typography.headlineLarge,
            color = Color.White
        )

        Spacer(modifier = Modifier.height(24.dp))

        QuizCard {
            Text(
                text = "Recent Attempts",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )

            Spacer(modifier = Modifier.height(16.dp))

            QuizPrimaryButton(
                text = "View Sample History",
                onClick = {
                    val sample = listOf(
                        AnswerResult("What is Kotlin?", "Language", "Language", true),
                        AnswerResult("Is Room UI?", "Yes", "No", false)
                    )
                    onQuizSelected(sample, 1)
                }
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        QuizPrimaryButton(
            text = "Back",
            onClick = onBack
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun QuizHistoryScreenPreview() {
    StudentApplicationTheme(dynamicColor = false) {
        QuizHistoryScreen(onBack = {})
    }
}