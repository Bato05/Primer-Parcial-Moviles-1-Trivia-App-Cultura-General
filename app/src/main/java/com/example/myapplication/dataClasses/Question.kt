package com.example.myapplication.dataClasses

data class Question(
    val questionText: String,
    val option1: String,
    val option2: String,
    val option3: String,
    val correctOptionIndex: Int
    // We chose the correct answer to the question
)
