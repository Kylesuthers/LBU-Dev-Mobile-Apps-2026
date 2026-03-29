package com.dma.studentapplication.data

import androidx.room.TypeConverter
import com.dma.studentapplication.model.AnswerResult
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

class Converters {
    @TypeConverter
    fun fromList(value: List<AnswerResult>): String {
        return Json.encodeToString(value)
    }

    @TypeConverter
    fun toList(value: String): List<AnswerResult> {
        return try {
            Json.decodeFromString(value)
        } catch (e: Exception) {
            emptyList()
        }
    }
}