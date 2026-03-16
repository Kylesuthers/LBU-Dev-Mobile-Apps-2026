package com.dma.studentapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.dma.studentapplication.ui.theme.StudentApplicationTheme
import com.dma.studentapplication.utils.QuestionLoader


class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            StudentApplicationTheme(dynamicColor = false) {
                StudentApplication()
            }
        }
    }
}

enum class AppScreen {
    HOME,
    QUIZ,
    SUMMARY
}

@Composable
fun StudentApplication() {
    var currentScreenName by rememberSaveable { mutableStateOf(AppScreen.HOME.name) }
    var selectedTopic by rememberSaveable { mutableStateOf("") }
    var questionNumber by rememberSaveable { mutableStateOf(1) }
    var questions by remember { mutableStateOf(listOf<com.dma.studentapplication.model.Question>()) }
    var score by rememberSaveable { mutableStateOf(0) }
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

                        if (selectedAnswerIndex == currentQuestion.correctAnswerIndex) {
                            score++
                        }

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
                onRetakeQuiz = {
                    currentScreenName = AppScreen.HOME.name
                    questionNumber = 1
                    score = 0
                }
            )
        }
    }
}




@Composable
fun HomeScreen(onTopicSelected: (String) -> Unit) {

    val topics = listOf(
        "Activity & Intent",
        "Jetpack Compose",
        "Kotlin",
        "ViewModel & Room"
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Quiz Topics"
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = "Choose a topic to start your quiz"
        )

        Spacer(modifier = Modifier.height(16.dp))

        topics.forEach { topic ->
            Button(
                onClick = { onTopicSelected(topic) },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = topic)
            }

            Spacer(modifier = Modifier.height(12.dp))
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
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(WindowInsets.statusBars.asPaddingValues())
            .padding(16.dp)
            .padding(top = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(text = topic)

        Spacer(modifier = Modifier.height(16.dp))

        Text(text = "Question $questionNumber of 10")

        Spacer(modifier = Modifier.height(24.dp))

        Text(text = questionText)

        Spacer(modifier = Modifier.height(16.dp))

        answers.forEachIndexed { index, answer ->
            Button(
                onClick = { onAnswerSelected(index) },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = answer)
            }
            Spacer(modifier = Modifier.height(12.dp))
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp),
            horizontalArrangement = Arrangement.End
        ) {

        }
    }
}



@Composable
fun SummaryScreen(
    score: Int,
    totalQuestions: Int,
    onRetakeQuiz: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(WindowInsets.statusBars.asPaddingValues())
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Quiz Summary")

        Spacer(modifier = Modifier.height(16.dp))

        Text(text = "You scored $score out of $totalQuestions")

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = onRetakeQuiz,
            modifier = Modifier.height(48.dp)
        ) {
            Text("Retake Quiz")
        }
    }
}







@Composable
fun QuizTopics(){
    Text(text = "Quiz Topics")
}




@Preview(showBackground = true, showSystemUi = true)
@Composable
fun StudentApplicationPreview() {
    StudentApplicationTheme {
        StudentApplication()
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun QuestionScreenPreview() {
    StudentApplicationTheme {
        QuestionScreen(
            topic = "Jetpack Compose",
            questionNumber = 1,
            questionText = "What is Jetpack Compose?",
            answers = listOf(
                "A UI toolkit",
                "A database",
                "A network library",
                "A build tool"
            ),
            onAnswerSelected = { }
        )
    }
}


    @Preview(showBackground = true, showSystemUi = true)
            @Composable
            fun SummaryScreenPreview() {
                StudentApplicationTheme {
                    SummaryScreen(
                        score = 7,
                        totalQuestions = 10,
                        onRetakeQuiz = {}
                    )
                }
            }




