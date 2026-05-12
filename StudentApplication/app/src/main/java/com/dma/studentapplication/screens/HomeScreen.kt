package com.dma.studentapplication.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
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

@Composable
fun HomeScreen(
    onTopicSelected: (String) -> Unit,
    onViewHistory: () -> Unit
) {
    val topics = listOf(
        "Activity & Intent",
        "Jetpack Compose",
        "Kotlin",
        "ViewModel & Room"
    )

    QuizScreenContainer {
        Column(
            modifier = Modifier
                .verticalScroll(rememberScrollState())
        ) {
            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Quiz Topics",
                style = MaterialTheme.typography.headlineLarge,
                color = Color.White
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Choose a topic to start your quiz",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.White
            )

            Spacer(modifier = Modifier.height(24.dp))

            QuizCard {
                topics.forEachIndexed { index, topic ->
                    QuizPrimaryButton(
                        text = topic,
                        onClick = { onTopicSelected(topic) }
                    )

                    if (index != topics.lastIndex) {
                        Spacer(modifier = Modifier.height(14.dp))
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            QuizPrimaryButton(
                text = "View History",
                onClick = onViewHistory
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun HomeScreenPreview() {
    StudentApplicationTheme(dynamicColor = false) {
        HomeScreen(
            onTopicSelected = {},
            onViewHistory = {}
        )
    }
}