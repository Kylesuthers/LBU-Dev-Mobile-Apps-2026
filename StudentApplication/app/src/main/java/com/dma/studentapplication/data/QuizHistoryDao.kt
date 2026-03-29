package com.dma.studentapplication.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface QuizHistoryDao {
    @Query("SELECT * FROM quiz_attempts ORDER BY date DESC")
    fun getAllAttempts(): Flow<List<QuizAttempt>>

    @Insert
    suspend fun insertAttempt(attempt: QuizAttempt)
}