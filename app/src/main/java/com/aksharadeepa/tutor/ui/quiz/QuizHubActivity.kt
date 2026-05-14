package com.aksharadeepa.tutor.ui.quiz

import android.content.Intent
import android.os.Bundle

import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager

import com.aksharadeepa.tutor.databinding.ActivityQuizHubBinding
import com.aksharadeepa.tutor.model.Concept
import com.aksharadeepa.tutor.ui.subjects.ConceptAdapter

class QuizHubActivity : AppCompatActivity() {

    private lateinit var binding:
            ActivityQuizHubBinding

    override fun onCreate(
        savedInstanceState: Bundle?
    ) {

        super.onCreate(savedInstanceState)

        binding =
            ActivityQuizHubBinding.inflate(
                layoutInflater
            )

        setContentView(binding.root)

        setupQuizTopics()
    }

    private fun setupQuizTopics() {

        val topics = listOf(

            Concept(
                "Physics",
                "Motion, Force, Energy"
            ),

            Concept(
                "Chemistry",
                "Atoms, Reactions"
            ),

            Concept(
                "Biology",
                "Cells, Plants"
            ),

            Concept(
                "Algebra",
                "Variables and Equations"
            ),

            Concept(
                "Geometry",
                "Shapes and Formulas"
            ),

            Concept(
                "Trigonometry",
                "Angles and Ratios"
            ),

            Concept(
                "History",
                "Civilizations and Freedom Movement"
            ),

            Concept(
                "Geography",
                "Climate and Rivers"
            ),

            Concept(
                "Civics",
                "Rights and Democracy"
            )
        )

        val adapter =
            ConceptAdapter(topics)

        binding.quizRecyclerView.layoutManager =
            LinearLayoutManager(this)

        binding.quizRecyclerView.adapter =
            adapter
    }
}