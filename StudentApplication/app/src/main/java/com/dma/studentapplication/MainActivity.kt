package com.dma.studentapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.dma.studentapplication.model.AnswerResult
import com.dma.studentapplication.ui.theme.StudentApplicationTheme
import com.dma.studentapplication.utils.QuestionLoader

// Added Data Class for History
data class QuizAttempt(
    val id: Int,
    val topic: String,
    val score: Int,
    val totalQuestions: Int,
    val date: Long,
    val results: List<AnswerResult> = emptyList()
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            StudentApplicationTheme(dynamicColor = false) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    StudentApplication()
                }
            }
        }
    }
}

enum class AppScreen {
    HOME,
    QUIZ,
    SUMMARY,
    HISTORY,
    HISTORY_DETAIL
}

@Composable
fun StudentApplication() {
    var currentScreenName by rememberSaveable { mutableStateOf(AppScreen.HOME.name) }
    var selectedTopic by rememberSaveable { mutableStateOf("") }
    var questionNumber by rememberSaveable { mutableStateOf(1) }
    var questions by remember { mutableStateOf(listOf<com.dma.studentapplication.model.Question>()) }
    var score by rememberSaveable { mutableStateOf(0) }

    // State for viewing history details
    var selectedHistoryResults by remember { mutableStateOf<List<AnswerResult>>(emptyList()) }
    var selectedHistoryScore by remember { mutableStateOf(0) }

    val answerResults = remember { mutableStateListOf<AnswerResult>() }
    val context = LocalContext.current
    val currentScreen = AppScreen.valueOf(currentScreenName)

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        when (currentScreen) {
            AppScreen.HOME -> HomeScreen(
                onTopicSelected = { topic ->
                    selectedTopic = topic
                    questionNumber = 1
                    score = 0
                    answerResults.clear()

                    val fileName = when (topic) {
                        "Activity & Intent" -> "activity_&_intent.json"
                        "Jetpack Compose" -> "jetpack_compose.json"
                        "Kotlin" -> "kotlin.json"
                        "ViewModel & Room" -> "viewmodel_&_room.json"
                        else -> ""
                    }

                    val loader = QuestionLoader()
                    questions = loader.loadQuestionsFromAssets(context, fileName).questions
                    currentScreenName = AppScreen.QUIZ.name
                },
                onViewHistory = {
                    currentScreenName = AppScreen.HISTORY.name
                }
            )

            AppScreen.QUIZ -> {
                val currentQuestion = questions[questionNumber - 1]
                QuestionScreen(
                    topic = selectedTopic,
                    questionNumber = questionNumber,
                    questionText = currentQuestion.questionText,
                    answers = currentQuestion.options,
                    onAnswerSelected = { selectedAnswerIndex ->
                        val selectedAnswerText = currentQuestion.options[selectedAnswerIndex]
                        val correctAnswerText = currentQuestion.options[currentQuestion.correctAnswerIndex]
                        val isCorrect = selectedAnswerIndex == currentQuestion.correctAnswerIndex

                        if (isCorrect) score++

                        answerResults.add(
                            AnswerResult(
                                questionText = currentQuestion.questionText,
                                userAnswer = selectedAnswerText,
                                correctAnswer = correctAnswerText,
                                isCorrect = isCorrect
                            )
                        )

                        if (questionNumber < 10) {
                            questionNumber++
                        } else {
                            currentScreenName = AppScreen.SUMMARY.name
                        }
                    }
                )
            }

            AppScreen.SUMMARY -> SummaryScreen(
                score = score,
                totalQuestions = 10,
                answerResults = answerResults,
                onRetakeQuiz = {
                    currentScreenName = AppScreen.HOME.name
                    questionNumber = 1
                    score = 0
                    answerResults.clear()
                }
            )

            AppScreen.HISTORY -> {
                QuizHistoryScreen(
                    onBack = { currentScreenName = AppScreen.HOME.name },
                    onQuizSelected = { results, savedScore ->
                        selectedHistoryResults = results
                        selectedHistoryScore = savedScore
                        currentScreenName = AppScreen.HISTORY_DETAIL.name
                    }
                )
            }

            AppScreen.HISTORY_DETAIL -> {
                PastQuizView(
                    score = selectedHistoryScore,
                    answerResults = selectedHistoryResults,
                    onBack = { currentScreenName = AppScreen.HISTORY.name }
                )
            }
        }
    }
}

@Composable
fun QuizScreenContainer(
    content: @Composable ColumnScope.() -> Unit
) {
    val darkTheme = isSystemInDarkTheme()

    val backgroundGradient = if (darkTheme) {
        Brush.verticalGradient(
            colors = listOf(
                MaterialTheme.colorScheme.secondary,
                MaterialTheme.colorScheme.background
            )
        )
    } else {
        Brush.verticalGradient(
            colors = listOf(
                MaterialTheme.colorScheme.secondary,
                MaterialTheme.colorScheme.primary
            )
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundGradient)
            .padding(WindowInsets.statusBars.asPaddingValues())
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        content = content
    )
}

@Composable
fun QuizCard(
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(28.dp))
            .background(MaterialTheme.colorScheme.surface)
            .border(
                width = 2.dp,
                color = MaterialTheme.colorScheme.primary.copy(alpha = 0.45f),
                shape = RoundedCornerShape(28.dp)
            )
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        content = content
    )
}

@Composable
fun QuizPrimaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val buttonGradient = Brush.horizontalGradient(
        colors = listOf(
            MaterialTheme.colorScheme.primary,
            MaterialTheme.colorScheme.secondary
        )
    )

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(64.dp)
            .clip(RoundedCornerShape(28.dp))
            .background(buttonGradient)
            .border(
                width = 2.dp,
                color = Color.White.copy(alpha = 0.35f),
                shape = RoundedCornerShape(28.dp)
            )
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelLarge,
            color = Color.White
        )
    }
}

@Composable
fun HomeScreen(onTopicSelected: (String) -> Unit,
               onViewHistory: () -> Unit) {
    val topics = listOf(
        "Activity & Intent",
        "Jetpack Compose",
        "Kotlin",
        "ViewModel & Room"
    )

    QuizScreenContainer {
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

        Button(onClick = onViewHistory) {
            Text(text = "View History")
        }
    }
}

@Composable
fun QuestionScreen(
    topic: String,
    questionNumber: Int,
    questionText: String,
    answers: List<String>,
    onAnswerSelected: (Int) -> Unit
) {
    QuizScreenContainer {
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
        border = androidx.compose.foundation.BorderStroke(2.dp, borderColor)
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

            // Temporary test button to see PastQuizView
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

// --- PREVIEWS ---

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun StudentApplicationPreview() {
    StudentApplicationTheme(dynamicColor = false) {
        StudentApplication()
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

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun QuizHistoryScreenPreview() {
    StudentApplicationTheme(dynamicColor = false) {
        QuizHistoryScreen(onBack = {})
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