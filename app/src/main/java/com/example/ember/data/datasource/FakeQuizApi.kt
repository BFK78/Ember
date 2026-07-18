package com.example.ember.data.datasource

import android.content.Context
import com.example.ember.data.dto.QuestionDto
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json
import kotlin.time.Duration.Companion.milliseconds


class FakeQuizApi(
    private val context: Context,
    private val json: Json = Json { ignoreUnknownKeys = true },
    private val latencyMillis: Long = 1_500L,
) : QuizApi {

    override suspend fun fetchQuestions(): List<QuestionDto> = withContext(Dispatchers.IO) {
        delay(latencyMillis.milliseconds)
        val raw = context.assets.open(ASSET_FILE).bufferedReader().use { it.readText() }
        json.decodeFromString<List<QuestionDto>>(raw)
    }

    private companion object {
        const val ASSET_FILE = "questions.json"
    }
}
