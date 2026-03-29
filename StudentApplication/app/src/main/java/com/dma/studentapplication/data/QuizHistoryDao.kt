package com.dma.studentapplication.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow

@Dao
interface QuizHistoryDao {

    @Insert
    suspend fun insertAttempt(attempt: QuizAttempt): Long

    @Insert
    suspend fun insertAnswers(answers: List<QuizAnswer>)

    @Transaction
    @Query("SELECT * FROM quiz_attempts ORDER BY date DESC")
    fun getAllAttemptsWithAnswers(): Flow<List<QuizAttemptWithAnswers>>
}