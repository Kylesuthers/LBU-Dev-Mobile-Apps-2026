package com.dma.studentapplication.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.dma.studentapplication.components.*
import com.dma.studentapplication.model.AnswerResult
import com.dma.studentapplication.data.QuizAttempt
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun QuizHistoryScreen(
    historyItems: List<QuizAttempt>,
    onBack: () -> Unit,
    onQuizSelected: (List<AnswerResult>, Int) -> Unit
) {
    QuizScreenContainer {
        Spacer(modifier = Modifier.height(12.dp))
        Text(text = "Quiz History", style = MaterialTheme.typography.headlineLarge, color = Color.White)
        Spacer(modifier = Modifier.height(24.dp))

        if (historyItems.isEmpty()) {
            QuizCard { Text(text = "No history found.", color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)) }
        } else {
            LazyColumn(modifier = Modifier.fillMaxWidth().weight(1f), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(historyItems) { attempt ->
                    HistoryItemCard(attempt = attempt, onClick = { onQuizSelected(attempt.results, attempt.score) })
                }
            }
        }
        Spacer(modifier = Modifier.height(24.dp))
        QuizPrimaryButton(text = "Back to Home", onClick = onBack)
    }
}

@Composable
fun HistoryItemCard(attempt: QuizAttempt, onClick: () -> Unit) {
    val dateString = SimpleDateFormat("dd MMM yyyy, HH:mm", Locale.getDefault()).format(Date(attempt.date))
    Card(
        modifier = Modifier.fillMaxWidth().clickable { onClick() },
        shape = androidx.compose.foundation.shape.RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Row(modifier = Modifier.padding(16.dp).fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = attempt.topic, fontWeight = FontWeight.Bold)
                Text(text = dateString, style = MaterialTheme.typography.bodySmall, color = Color.Gray)
            }
            Text(text = "${attempt.score}/${attempt.totalQuestions}", style = MaterialTheme.typography.headlineSmall, color = MaterialTheme.colorScheme.primary)
        }
    }
}