package com.dma.studentapplication.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.dma.studentapplication.components.*
import com.dma.studentapplication.model.AnswerResult

@Composable
fun PastQuizView(
    topic: String,
    date: String,
    score: Int,
    answerResults: List<AnswerResult>,
    onBack: () -> Unit
) {
    QuizScreenContainer {
        Spacer(modifier = Modifier.height(12.dp))


        Text(
            text = topic,
            style = MaterialTheme.typography.headlineLarge,
            color = Color.White
        )
        Text(
            text = " Date $date",
            style = MaterialTheme.typography.bodyMedium,
            color = Color.White.copy(alpha = 0.7f)
        )

        Spacer(modifier = Modifier.height(20.dp))

        QuizCard {
            Text(text = "Final Score", style = MaterialTheme.typography.titleMedium)
            Text(
                text = "$score out of ${answerResults.size}",
                style = MaterialTheme.typography.headlineLarge,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold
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
                SummaryAnswerCard(questionNumber = index + 1, result = result)
                Spacer(modifier = Modifier.height(8.dp))
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        QuizPrimaryButton(text = "Back to History", onClick = onBack)
    }
}