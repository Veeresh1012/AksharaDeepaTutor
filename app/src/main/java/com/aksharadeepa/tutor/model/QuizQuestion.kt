package com.aksharadeepa.tutor.model

data class QuizQuestion(

    val question: String,

    val options: List<String>,

    val correctAnswer: Int
)