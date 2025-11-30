package com.example.quizapp

object Constants {

    internal const val USER_NAME: String = "username"
    internal const val TOTAL_QUESTION = "total_questions"
    internal const val SCORE = "correct_answer"

    val questionList = listOf<Question>(
        Question(1,"What country does this flag belong to?",R.drawable.afghanistan,"Afghanistan","Australia","Armenia","Austria","Afghanistan"),
        Question(2,"What country does this flag belong to?",R.drawable.australia,"Australia","Australia","Andorra","Angola","Albania"),
        Question(3,"What country does this flag belong to?",R.drawable.bangladesh,"Bangladesh","Angola","Bangladesh","Argentina","Armenia"),
        Question(4,"What country does this flag belong to?",R.drawable.india,"India","Indonesia","Iran","Iraq","India"),
        Question(5,"What country does this flag belong to?",R.drawable.brazil,"Brazil","Italy","Jamaica","Brazil","Jordan"),
        Question(6,"What country does this flag belong to?",R.drawable.ireland,"Ireland","Israel","Iran","Iraq","Ireland"),
        Question(7,"What country does this flag belong to?",R.drawable.malaysia,"Malaysia","Malaysia","Poland","Portugal","Pakistan"),
        Question(8,"What country does this flag belong to?",R.drawable.philippines,"Philippines","Syria","Portugal","Qatar","Philippines"),
        Question(9,"What country does this flag belong to?",R.drawable.united_states,"United States","Poland","United States","Qatar","Pakistan"),
        Question(10,"What country does this flag belong to?",R.drawable.vietnam,"Vietnam","Vietnam","Poland","United States","Qatar")
)

    fun getQuestion(): List<Question>{
        return questionList
    }
}