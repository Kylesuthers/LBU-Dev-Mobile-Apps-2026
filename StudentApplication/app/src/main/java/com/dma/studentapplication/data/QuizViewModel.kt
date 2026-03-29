package com.dma.studentapplication.data

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.dma.studentapplication.model.AnswerResult
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class QuizViewModel(application: Application) : AndroidViewModel(application) {
    private val db = AppDatabase.getDatabase(application)
    private val dao = db.quizHistoryDao()

    // Fixed: Pointing to the new DAO function
    val allHistory: Flow<List<QuizAttempt>> = dao.getAllAttempts()

    fun saveQuizResult(topic: String, score: Int, results: List<AnswerResult>) {
        viewModelScope.launch {
            dao.insertAttempt(
                QuizAttempt(
                    topic = topic,
                    score = score,
                    totalQuestions = 10,
                    date = System.currentTimeMillis(),
                    results = results
                )
            )
        }
    }
}