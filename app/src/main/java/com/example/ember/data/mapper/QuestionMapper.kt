package com.example.ember.data.mapper

import com.example.ember.data.dto.QuestionDto
import com.example.ember.domain.model.Question

fun QuestionDto.toDomain(): Question = Question(
    id = id,
    text = question,
    options = options,
    correctOptionIndex = correctOptionIndex,
)

fun List<QuestionDto>.toDomain(): List<Question> = map { it.toDomain() }
