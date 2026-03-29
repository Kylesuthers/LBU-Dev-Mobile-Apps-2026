package com.dma.studentapplication.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.dma.studentapplication.model.AnswerResult
import kotlinx.serialization.Serializable

@Serializable
@Entity(tableName = "quiz_attempts")
data class QuizAttempt(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val topic: String,
    val score: Int,
    val totalQuestions: Int,
    val date: Long,
    val results: List<AnswerResult> = emptyList() // The TypeConverter handles this
)