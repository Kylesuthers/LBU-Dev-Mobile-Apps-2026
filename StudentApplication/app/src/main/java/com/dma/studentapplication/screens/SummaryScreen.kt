package com.dma.studentapplication.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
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
fun SummaryScreen(
    score: Int,
    totalQuestions: Int,
    answerResults: List<AnswerResult>,
    onRetakeQuiz: () -> Unit
) {
    QuizScreenContainer {

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "Quiz Summary",
            style = MaterialTheme.typography.headlineLarge,
            color = Color.White
        )

        Spacer(modifier = Modifier.height(20.dp))

        QuizCard {
            Text(
                text = "You scored",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "$score out of $totalQuestions",
                style = MaterialTheme.typography.headlineLarge,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(14.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Text(
                    text = "✓ Correct",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.primary
                )

                Text(
                    text = "✗ Incorrect",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.secondary
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            itemsIndexed(answerResults) { index, result ->
                SummaryAnswerCard(
                    questionNumber = index + 1,
                    result = result
                )
                Spacer(modifier = Modifier.height(8.dp))
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        QuizPrimaryButton(
            text = "Restart Quiz",
            onClick = onRetakeQuiz
        )
    }
}

@Composable
fun SummaryAnswerCard(
    questionNumber: Int,
    result: AnswerResult
) {
    val borderColor = if (result.isCorrect) {
        MaterialTheme.colorScheme.primary
    } else {
        MaterialTheme.colorScheme.secondary
    }

    val labelText = if (result.isCorrect) "Correct" else "Incorrect"

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        border = BorderStroke(2.dp, borderColor)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "Question $questionNumber",
                style = MaterialTheme.typography.labelLarge,
                color = borderColor
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = labelText,
                style = MaterialTheme.typography.titleMedium,
                color = borderColor
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = result.questionText,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Your answer: ${result.userAnswer}",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )

            if (!result.isCorrect) {
                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = "Correct answer: ${result.correctAnswer}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = borderColor
                )
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun SummaryScreenPreview() {
    StudentApplicationTheme(dynamicColor = false) {
        SummaryScreen(
            score = 7,
            totalQuestions = 10,
            answerResults = listOf(
                AnswerResult("What is Jetpack Compose?", "A UI toolkit", "A UI toolkit", true),
                AnswerResult("What does Room do?", "Network", "Database", false)
            ),
            onRetakeQuiz = {}
        )
    }
}