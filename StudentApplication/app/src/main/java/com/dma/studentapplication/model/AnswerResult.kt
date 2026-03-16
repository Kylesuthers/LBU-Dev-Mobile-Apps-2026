package com.dma.studentapplication.model


data class AnswerResult(
    val questionText: String,
    val userAnswer: String,
    val correctAnswer: String,
    val isCorrect: Boolean
)
