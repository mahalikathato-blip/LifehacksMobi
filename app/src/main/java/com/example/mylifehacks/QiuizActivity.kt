package com.example.mylifehacks

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class QiuizActivity : AppCompatActivity() {

    private lateinit var questionTextView: TextView
    private lateinit var trueButton: Button
    private lateinit var falseButton: Button

    private val questionBank = listOf(
        Question("Cooking eggs is more easier than cooking rice.", true),
        Question("Using an empty egg carton makesvit easierbto start fire.", true),
        Question("Charging your phone in power off makes it charge slower.", false),
        Question("Using hot water for cooking is more efficient than using cold water.", true),
        Question("Rolling down a car window while it is moving helps you to cool down.", true)
    )

    private var currentIndex = 0
    private var score = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activit_quiz)

        questionTextView = findViewById(R.id.txtQuestion)
        trueButton = findViewById(R.id.btnTrue)
        falseButton = findViewById(R.id.btnFalse)

        trueButton.text = "True"
        falseButton.text = "False"

        updateQuestion()

        trueButton.setOnClickListener {
            checkAnswer(true)
        }

        falseButton.setOnClickListener {
            checkAnswer(false)
        }
    }

    private fun updateQuestion() {
        val questionText = questionBank[currentIndex].text
        questionTextView.text = questionText
    }

    private fun checkAnswer(userAnswer: Boolean) {
        val correctAnswer = questionBank[currentIndex].answer

        if (userAnswer == correctAnswer) {
            score++
            Toast.makeText(this, "Correct!", Toast.LENGTH_SHORT).show()
        } else {
            Toast.makeText(this, "Wrong!", Toast.LENGTH_SHORT).show()
        }

        currentIndex++

        if (currentIndex < questionBank.size) {
            updateQuestion()
        } else {
            val intent = Intent(this, ScoreActivity::class.java)
            intent.putExtra("SCORE", score)
            intent.putExtra("TOTAL", questionBank.size)
            startActivity(intent)
            finish()
        }
    }
}
