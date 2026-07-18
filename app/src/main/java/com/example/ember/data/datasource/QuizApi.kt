package com.example.ember.data.datasource

import com.example.ember.data.dto.QuestionDto

interface QuizApi {
    suspend fun fetchQuestions(): List<QuestionDto>
}
