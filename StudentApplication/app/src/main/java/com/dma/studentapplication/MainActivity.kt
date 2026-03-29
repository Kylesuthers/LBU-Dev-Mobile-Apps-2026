package com.dma.studentapplication


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.dma.studentapplication.model.AnswerResult
import com.dma.studentapplication.model.Question
import com.dma.studentapplication.screens.*
import com.dma.studentapplication.ui.theme.StudentApplicationTheme
import com.dma.studentapplication.utils.QuestionLoader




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

    val navController = rememberNavController()
    val context = LocalContext.current


    var selectedTopic by rememberSaveable { mutableStateOf("") }
    var questionNumber by rememberSaveable { mutableStateOf(1) }
    var questions by remember { mutableStateOf(listOf<Question>()) }
    var score by rememberSaveable { mutableStateOf(0) }

    var selectedHistoryResults by remember { mutableStateOf<List<AnswerResult>>(emptyList()) }
    var selectedHistoryScore by rememberSaveable { mutableStateOf(0) }

    val answerResults = remember { mutableStateListOf<AnswerResult>() }


    NavHost(
        navController = navController,
        startDestination = AppScreen.HOME.name
    ) {

        composable(AppScreen.HOME.name) {
            HomeScreen(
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
                    questions = loader
                        .loadQuestionsFromAssets(context, fileName)
                        .questions

                    navController.navigate(AppScreen.QUIZ.name)
                },
                onViewHistory = {
                    navController.navigate(AppScreen.HISTORY.name)
                }
            )
        }

        composable(AppScreen.QUIZ.name) {

            if (questions.isNotEmpty() && questionNumber <= questions.size) {

                val currentQuestion = questions[questionNumber - 1]

                QuestionScreen(
                    topic = selectedTopic,
                    questionNumber = questionNumber,
                    questionText = currentQuestion.questionText,
                    answers = currentQuestion.options,
                    onAnswerSelected = { selectedAnswerIndex ->

                        val selectedAnswerText =
                            currentQuestion.options[selectedAnswerIndex]

                        val correctAnswerText =
                            currentQuestion.options[currentQuestion.correctAnswerIndex]

                        val isCorrect =
                            selectedAnswerIndex == currentQuestion.correctAnswerIndex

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
                            navController.navigate(AppScreen.SUMMARY.name)
                        }
                    }
                )

            } else {
                navController.popBackStack()
            }
        }

        composable(AppScreen.SUMMARY.name) {
            SummaryScreen(
                score = score,
                totalQuestions = 10,
                answerResults = answerResults,
                onRetakeQuiz = {

                    questionNumber = 1
                    score = 0
                    answerResults.clear()

                    navController.navigate(AppScreen.HOME.name) {
                        popUpTo(AppScreen.HOME.name) { inclusive = true }
                    }
                }
            )
        }

        composable(AppScreen.HISTORY.name) {
            QuizHistoryScreen(
                onBack = {
                    navController.popBackStack()
                },
                onQuizSelected = { results, savedScore ->

                    selectedHistoryResults = results
                    selectedHistoryScore = savedScore

                    navController.navigate(AppScreen.HISTORY_DETAIL.name)
                }
            )
        }

        composable(AppScreen.HISTORY_DETAIL.name) {
            PastQuizView(
                score = selectedHistoryScore,
                answerResults = selectedHistoryResults,
                onBack = {
                    navController.popBackStack()
                }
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