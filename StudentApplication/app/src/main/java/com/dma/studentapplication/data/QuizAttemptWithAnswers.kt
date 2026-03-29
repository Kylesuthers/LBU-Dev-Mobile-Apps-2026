package com.dma.studentapplication.data

import androidx.room.Embedded
import androidx.room.Relation

data class QuizAttemptWithAnswers(
    @Embedded val attempt: QuizAttempt,
    @Relation(
        parentColumn = "id",
        entityColumn = "attemptId"
    )
    val answers: List<QuizAnswer>
)