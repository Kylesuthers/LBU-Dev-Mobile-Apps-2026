package com.dma.studentapplication.data

import com.dma.studentapplication.model.AnswerResult

data class QuizAttempt(
    val id: Int,
    val topic: String,
    val score: Int,
    val totalQuestions: Int,
    val date: Long,
    val results: List<AnswerResult> = emptyList()
)