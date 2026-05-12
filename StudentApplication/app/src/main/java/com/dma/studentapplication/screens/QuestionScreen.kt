package com.dma.studentapplication.screens

import androidx.compose.foundation.layout.Column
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
import com.dma.studentapplication.ui.theme.StudentApplicationTheme
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
@Composable
fun QuestionScreen(
    topic: String,
    questionNumber: Int,
    questionText: String,
    answers: List<String>,
    onAnswerSelected: (Int) -> Unit
) {
    QuizScreenContainer {
        Column(
            modifier = Modifier
                .verticalScroll(rememberScrollState())
        ) {
            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = topic,
                style = MaterialTheme.typography.titleLarge,
                color = Color.White
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Question $questionNumber of 10",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.White
            )

            Spacer(modifier = Modifier.height(24.dp))

            QuizCard {
                Text(
                    text = questionText,
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            answers.forEachIndexed { index, answer ->
                QuizPrimaryButton(
                    text = answer,
                    onClick = { onAnswerSelected(index) }
                )
                Spacer(modifier = Modifier.height(14.dp))
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun QuestionScreenPreview() {
    StudentApplicationTheme(dynamicColor = false) {
        QuestionScreen(
            topic = "Jetpack Compose",
            questionNumber = 1,
            questionText = "What is Jetpack Compose?",
            answers = listOf("A UI toolkit", "A database", "A network library", "A build tool"),
            onAnswerSelected = {}
        )
    }
}