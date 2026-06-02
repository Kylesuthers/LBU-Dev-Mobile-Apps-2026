package com.dma.studentapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.dma.studentapplication.data.QuizViewModel
import com.dma.studentapplication.model.AnswerResult
import com.dma.studentapplication.model.Question
import com.dma.studentapplication.screens.*
import com.dma.studentapplication.ui.theme.StudentApplicationTheme
import com.dma.studentapplication.utils.QuestionLoader

enum class AppScreen { HOME, QUIZ, SUMMARY, HISTORY, HISTORY_DETAIL }

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            StudentApplicationTheme(dynamicColor = false) {
                Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
                    StudentApplication()
                }
            }
        }
    }
}

@Composable
fun StudentApplication(
    quizViewModel: QuizViewModel = viewModel()
) {
    val navController = rememberNavController()
    val context = LocalContext.current

    val historyItems by quizViewModel.allHistory.collectAsState(initial = emptyList())
    var selectedTopic by rememberSaveable { mutableStateOf("") }
    var questionNumber by rememberSaveable { mutableStateOf(1) }
    var questions by rememberSaveable { mutableStateOf(listOf<Question>()) }
    var score by rememberSaveable { mutableStateOf(0) }
    val answerResults = rememberSaveable { mutableStateListOf<AnswerResult>() }
    var selectedHistoryResults by rememberSaveable { mutableStateOf<List<AnswerResult>>(emptyList()) }
    var selectedHistoryScore by rememberSaveable { mutableStateOf(0) }
    var selectedHistoryTopic by rememberSaveable { mutableStateOf("") }
    var selectedHistoryDate by rememberSaveable { mutableStateOf("") }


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
                    questions = QuestionLoader().loadQuestionsFromAssets(context, fileName).questions
                        .shuffled()
                        .take(10)

                    navController.navigate(AppScreen.QUIZ.name)
                },
                onViewHistory = { navController.navigate(AppScreen.HISTORY.name) }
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
                    onAnswerSelected = { index ->
                        val isCorrect = index == currentQuestion.correctAnswerIndex
                        if (isCorrect) score++

                        answerResults.add(
                            AnswerResult(
                                questionText = currentQuestion.questionText,
                                userAnswer = currentQuestion.options[index],
                                correctAnswer = currentQuestion.options[currentQuestion.correctAnswerIndex],
                                isCorrect = isCorrect
                            )
                        )

                        if (questionNumber < 10) {
                            questionNumber++
                        } else {
                            quizViewModel.saveQuizResult(selectedTopic, score, answerResults.toList())
                            navController.navigate(AppScreen.SUMMARY.name)
                        }
                    }
                )
            }
        }

        composable(AppScreen.SUMMARY.name) {
            SummaryScreen(
                score = score,
                totalQuestions = 10,
                answerResults = answerResults,
                onRetakeQuiz = {
                    navController.navigate(AppScreen.HOME.name) {
                        popUpTo(AppScreen.HOME.name) { inclusive = true }
                    }
                }
            )
        }

        composable(AppScreen.HISTORY.name) {
            QuizHistoryScreen(
                historyItems = historyItems,
                onBack = { navController.popBackStack() },
                onQuizSelected = { results, score, topic, date ->
                    selectedHistoryResults = results
                    selectedHistoryScore = score
                    selectedHistoryTopic = topic
                    selectedHistoryDate = date
                    navController.navigate(AppScreen.HISTORY_DETAIL.name)
                }

            )
        }

        composable(AppScreen.HISTORY_DETAIL.name) {
            PastQuizView(
                topic = selectedHistoryTopic,
                date = selectedHistoryDate,
                score = selectedHistoryScore,
                answerResults = selectedHistoryResults,
                onBack = { navController.popBackStack() }
            )
        }
    }
}