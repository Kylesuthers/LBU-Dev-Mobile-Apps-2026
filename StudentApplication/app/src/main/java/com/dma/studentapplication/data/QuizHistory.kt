package com.dma.studentapplication.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow

@Dao
interface QuizHistory {

    // Save attempt
    @Insert
    suspend fun insertAttempt(attempt: QuizAttempt): Long

    // Save answers
    @Insert
    suspend fun insertAnswers(answers: List<QuizAnswer>)

    // Get historic attempts
    @Query("SELECT * FROM quiz_attempts ORDER BY dateTaken DESC")
    fun getAllAttempts(): Flow<List<QuizAttempt>>

    // Filter by topic
    @Query("SELECT * FROM quiz_attempts WHERE topic = :topic ORDER BY dateTaken DESC")
    fun getAttemptsByTopic(topic: String): Flow<List<QuizAttempt>>

    @Query("SELECT DISTINCT topic FROM quiz_attempts")
    fun getTopics(): Flow<List<String>>

    // Get one attempt with all answers
    @Transaction
    @Query("SELECT * FROM quiz_attempts WHERE id = :attemptId")
    fun getAttemptWithAnswers(attemptId: Long): Flow<QuizAttemptWithAnswers>
}