package com.example.ember.data.repository

import com.example.ember.data.datasource.QuizApi
import com.example.ember.data.mapper.toDomain
import com.example.ember.domain.model.Question
import com.example.ember.domain.repository.QuizRepository
import javax.inject.Inject

class QuizRepositoryImpl @Inject constructor(
    private val api: QuizApi,
) : QuizRepository {

    @Volatile
    private var cached: List<Question>? = null

    override suspend fun getQuestions(): List<Question> =
        cached ?: api.fetchQuestions().toDomain().also { cached = it }
}
