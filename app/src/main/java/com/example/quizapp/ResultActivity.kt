package com.example.quizapp

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.button.MaterialButton
import org.w3c.dom.Text

class ResultActivity : AppCompatActivity() {

    private lateinit var userNameResultA: TextView
    private lateinit var scoreResult: TextView
    private lateinit var finishButton: MaterialButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_result)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        userNameResultA = findViewById<TextView>(R.id.userNameResultA)
        scoreResult = findViewById<TextView>(R.id.scoreResult)
        finishButton = findViewById<MaterialButton>(R.id.finishButton)

        userNameResultA.text = intent.getStringExtra(Constants.USER_NAME)
        scoreResult.text ="Your Score is ${intent.getIntExtra(Constants.SCORE,0)} out of ${intent.getIntExtra(Constants.TOTAL_QUESTION,0)}"
        finishButton.setOnClickListener {
            Intent(this, MainActivity::class.java).also {
                it.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                startActivity(it)
            }
            finish()
        }

    }
}