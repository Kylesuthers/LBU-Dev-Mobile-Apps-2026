package com.dma.studentapplication.utils

import android.content.Context
import com.dma.studentapplication.model.QuestionList
import kotlinx.serialization.json.Json

class QuestionLoader {

    fun loadQuestionsFromAssets(context: Context, fileName: String): QuestionList {
        val jsonString = context.assets.open(fileName)
            .bufferedReader()
            .use { it.readText() }

        return Json.decodeFromString<QuestionList>(jsonString)
    }
}
