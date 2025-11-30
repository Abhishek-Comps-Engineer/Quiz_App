package com.example.quizapp

import android.content.Intent
import android.graphics.Typeface
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

class QuizActivity : AppCompatActivity(), View.OnClickListener {

    private lateinit var questionTextView: TextView
    private lateinit var optionA: TextView
    private lateinit var optionB: TextView
    private lateinit var optionC: TextView
    private lateinit var optionD: TextView
    private lateinit var submitButton: Button
    private lateinit var seekBar: SeekBar
    private lateinit var imageView: ImageView

    private lateinit var questionList: MutableList<Question>
    private var currentPosition = 0
    private lateinit var currentQuestion: Question

    private var selectedOption: TextView? = null
    private var selectedOptionIndex = 0
    private var answered = false

    private var score = 0

    private lateinit var userName :String

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_quiz)

        questionTextView = findViewById(R.id.questionTextView)
        optionA = findViewById(R.id.textView3)
        optionB = findViewById(R.id.textView4)
        optionC = findViewById(R.id.textView5)
        optionD = findViewById(R.id.textView6)
        submitButton = findViewById(R.id.buttonSubmit)
        seekBar = findViewById(R.id.seekBar)
        imageView = findViewById(R.id.imageView)

        questionList = Constants.getQuestion() as MutableList<Question>

        setQuestion()

        optionA.setOnClickListener(this)
        optionB.setOnClickListener(this)
        optionC.setOnClickListener(this)
        optionD.setOnClickListener(this)
        submitButton.setOnClickListener(this)

        if (intent.hasExtra(Constants.USER_NAME)) {
            userName = intent.getStringExtra(Constants.USER_NAME).toString()
        }
    }


    override fun onClick(view: View?) {
        when (view?.id) {

            R.id.textView3 -> selectOption(optionA, 1)
            R.id.textView4 -> selectOption(optionB, 2)
            R.id.textView5 -> selectOption(optionC, 3)
            R.id.textView6 -> selectOption(optionD, 4)

            R.id.buttonSubmit -> {
                if (!answered) return

                if (submitButton.text == "SUBMIT") {
                    checkAnswer()
                    showCorrectAnswer()
                    submitButton.text =
                        if (currentPosition == questionList.size - 1) "FINISH" else "NEXT"
                } else {
                    goToNextQuestion()
                }
            }
        }
    }


    private fun setQuestion() {
        resetOptions()

        currentQuestion = questionList[currentPosition]

        questionTextView.text = currentQuestion.question
        optionA.text = currentQuestion.optionA
        optionB.text = currentQuestion.optionB
        optionC.text = currentQuestion.optionC
        optionD.text = currentQuestion.optionD
        imageView.setImageResource(currentQuestion.image)

        seekBar.progress = currentPosition + 1

        submitButton.text = "SUBMIT"
        answered = false
    }


    private fun goToNextQuestion() {
        currentPosition++

        if (currentPosition < questionList.size) {
            setQuestion()
        } else {
            Intent(this, ResultActivity::class.java).also{
                it.putExtra(Constants.TOTAL_QUESTION, questionList.size)
                it.putExtra(Constants.SCORE, score)
                it.putExtra(Constants.USER_NAME, userName)
                startActivity(it)
            }
            finish()
        }
    }


    private fun selectOption(tv: TextView, index: Int) {
        resetOptions()
        selectedOption = tv
        selectedOptionIndex = index

        tv.setTextColor(ContextCompat.getColor(this, R.color.black))
        tv.typeface = Typeface.DEFAULT_BOLD
        tv.background = ContextCompat.getDrawable(this, R.drawable.selected_option_bg)

        answered = true
    }


    private fun checkAnswer() {
        val correctAnswer = currentQuestion.correctAnswer

        if (selectedOption?.text.toString() == correctAnswer) {
            score++
            selectedOption?.background =
                ContextCompat.getDrawable(this, R.drawable.correct_option_selected_bg)
        } else {
            selectedOption?.background =
                ContextCompat.getDrawable(this, R.drawable.wrong_option_selected_bg)
        }

    }

    private fun showCorrectAnswer() {
        val correct = currentQuestion.correctAnswer

        when (correct) {
            optionA.text.toString() -> optionA.background =
                ContextCompat.getDrawable(this, R.drawable.correct_option_selected_bg)

            optionB.text.toString() -> optionB.background =
                ContextCompat.getDrawable(this, R.drawable.correct_option_selected_bg)

            optionC.text.toString() -> optionC.background =
                ContextCompat.getDrawable(this, R.drawable.correct_option_selected_bg)

            optionD.text.toString() -> optionD.background =
                ContextCompat.getDrawable(this, R.drawable.correct_option_selected_bg)
        }
    }


    private fun resetOptions() {
        val options = listOf(optionA, optionB, optionC, optionD)

        for (op in options) {
            op.setTextColor(ContextCompat.getColor(this, R.color.black))
            op.typeface = Typeface.DEFAULT
            op.background = ContextCompat.getDrawable(this, R.drawable.default_option_bg)
        }
    }
}
