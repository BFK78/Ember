package com.example.ember.domain.repository

import com.example.ember.domain.model.Question

interface QuizRepository {
    suspend fun getQuestions(): List<Question>
}
