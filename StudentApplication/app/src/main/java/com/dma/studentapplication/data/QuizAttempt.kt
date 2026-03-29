package com.dma.studentapplication.data // THIS WAS MISSING

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.dma.studentapplication.model.AnswerResult // ADD THIS
import kotlinx.serialization.Serializable // ADD THIS

@Serializable
@Entity(tableName = "quiz_attempts")
data class QuizAttempt(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val topic: String,
    val score: Int,
    val totalQuestions: Int,
    val date: Long,
    val results: List<AnswerResult> = emptyList()
)