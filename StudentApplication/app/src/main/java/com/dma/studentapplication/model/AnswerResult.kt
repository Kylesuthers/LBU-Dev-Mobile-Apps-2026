package com.dma.studentapplication.model

import android.R


data class AnswerResult(
    val questionText: R.string,
    val userAnswer: String,
    val correctAnswer: String,
    val isCorrect: Boolean
)


)