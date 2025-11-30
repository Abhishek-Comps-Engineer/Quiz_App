package com.example.quizapp

data class Question (
    var questionId : Int,
    var question : String,
    var image : Int,
    var correctAnswer : String,
    var optionA : String,
    var optionB : String,
    var optionC : String,
    var optionD : String
)