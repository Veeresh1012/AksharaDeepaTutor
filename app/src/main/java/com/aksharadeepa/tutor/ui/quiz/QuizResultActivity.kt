package com.aksharadeepa.tutor.ui.quiz

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.aksharadeepa.tutor.MainActivity
import com.aksharadeepa.tutor.databinding.ActivityQuizResultBinding

class QuizResultActivity : AppCompatActivity() {

    private lateinit var binding:
            ActivityQuizResultBinding

    override fun onCreate(
        savedInstanceState: Bundle?
    ) {

        super.onCreate(savedInstanceState)

        binding =
            ActivityQuizResultBinding.inflate(
                layoutInflater
            )

        setContentView(binding.root)

        val score =
            intent.getIntExtra(
                "score",
                0
            )

        val total =
            intent.getIntExtra(
                "total",
                0
            )

        val chapterName =
            intent.getStringExtra(
                "chapterName"
            ) ?: ""

        val percentage =
            (score * 100) / total

        binding.scoreText.text =
            "Score: $score / $total"

        binding.percentageText.text =
            "$percentage%"

        when {

            percentage >= 80 -> {

                binding.resultTitleText.text =
                    "Excellent Performance"

                binding.resultTitleText.setTextColor(
                    Color.parseColor("#2E7D32")
                )

                binding.recommendationText.text =
                    "You have strong understanding of this topic.\nKeep practicing to maintain consistency."

                binding.weakAreasText.text =
                    "Great Job!"
            }

            percentage >= 50 -> {

                binding.resultTitleText.text =
                    "Good Performance"

                binding.resultTitleText.setTextColor(
                    Color.parseColor("#F9A825")
                )

                binding.recommendationText.text =
                    "You are doing well but still need revision in some concepts."

                binding.weakAreasText.text =
                    "Revise difficult questions and retry the quiz."
            }

            else -> {

                binding.resultTitleText.text =
                    "Needs Improvement"

                binding.resultTitleText.setTextColor(
                    Color.parseColor("#D32F2F")
                )

                binding.recommendationText.text =
                    "Focus on chapter concepts and practice again."

                binding.weakAreasText.text =
                    "More revision required for better performance."
            }
        }

        binding.retryButton.setOnClickListener {

            val intent =
                Intent(
                    this,
                    QuizActivity::class.java
                )

            intent.putExtra(
                "chapterName",
                chapterName
            )

            startActivity(intent)

            finish()
        }

        binding.homeButton.setOnClickListener {

            val intent =
                Intent(
                    this,
                    MainActivity::class.java
                )

            startActivity(intent)

            finish()
        }
    }
}