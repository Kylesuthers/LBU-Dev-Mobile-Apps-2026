package com.dma.studentapplication.screens

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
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
fun PastQuizView(
    score: Int,
    answerResults: List<AnswerResult>,
    onBack: () -> Unit
) {
    QuizScreenContainer {
        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "Quiz Review",
            style = MaterialTheme.typography.headlineLarge,
            color = Color.White
        )

        Spacer(modifier = Modifier.height(20.dp))

        QuizCard {
            Text(
                text = "Final Score",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = "$score out of ${answerResults.size}",
                style = MaterialTheme.typography.headlineLarge,
                color = MaterialTheme.colorScheme.primary
            )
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
            text = "Back to History",
            onClick = onBack
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PastQuizViewPreview() {
    StudentApplicationTheme(dynamicColor = false) {
        PastQuizView(
            score = 1,
            answerResults = listOf(
                AnswerResult("Sample Question", "My Answer", "Correct Answer", true)
            ),
            onBack = {}
        )
    }
}