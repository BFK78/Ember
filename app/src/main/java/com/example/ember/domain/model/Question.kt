package com.example.ember.domain.model

/**
 * A single MCQ question. Pure domain model — no framework or serialization concerns.
 *
 * @param options exactly four choices.
 * @param correctOptionIndex index into [options] of the correct choice.
 */
data class Question(
    val id: Int,
    val text: String,
    val options: List<String>,
    val correctOptionIndex: Int,
)
