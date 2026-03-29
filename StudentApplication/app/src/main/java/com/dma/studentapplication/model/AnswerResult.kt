package com.dma.studentapplication.model

import kotlinx.serialization.Serializable

@Serializable // This is the missing piece causing your "Serializer not found" error
data class AnswerResult(    val questionText: String,
                            val userAnswer: String,
                            val correctAnswer: String,
                            val isCorrect: Boolean
)