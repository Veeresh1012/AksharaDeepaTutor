package com.aksharadeepa.tutor.ui.subjects

import android.os.Bundle

import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager

import com.aksharadeepa.tutor.databinding.ActivitySubjectLearningBinding
import com.aksharadeepa.tutor.model.Concept

class SubjectLearningActivity : AppCompatActivity() {

    private lateinit var binding:
            ActivitySubjectLearningBinding

    private lateinit var subjectName: String

    override fun onCreate(
        savedInstanceState: Bundle?
    ) {

        super.onCreate(savedInstanceState)

        binding =
            ActivitySubjectLearningBinding.inflate(
                layoutInflater
            )

        setContentView(binding.root)

        subjectName =
            intent.getStringExtra(
                "subject_name"
            ) ?: ""

        binding.subjectTitleText.text =
            "$subjectName Learning Hub"

        setupContent()
    }

    private fun setupContent() {

        val conceptList =
            getLearningTopics(subjectName)

        val adapter =
            ConceptAdapter(conceptList)

        binding.learningRecyclerView.layoutManager =
            LinearLayoutManager(this)

        binding.learningRecyclerView.adapter =
            adapter
    }

    private fun getLearningTopics(
        subject: String
    ): List<Concept> {

        return when (subject) {

            "Science" -> {

                listOf(

                    Concept(
                        "Physics",
                        "Motion, Force, Energy, Gravity"
                    ),

                    Concept(
                        "Chemistry",
                        "Atoms, Reactions, Acids & Bases"
                    ),

                    Concept(
                        "Biology",
                        "Cells, Plants, Human Body"
                    ),

                    Concept(
                        "Electricity",
                        "Current, Voltage, Circuits"
                    ),

                    Concept(
                        "Magnetism",
                        "Magnets and Magnetic Fields"
                    ),

                    Concept(
                        "Work & Power",
                        "Energy usage and force"
                    ),

                    Concept(
                        "Light",
                        "Reflection and Refraction"
                    )
                )
            }

            "Mathematics" -> {

                listOf(

                    Concept(
                        "Algebra",
                        "Variables and equations"
                    ),

                    Concept(
                        "Geometry",
                        "Shapes and measurements"
                    ),

                    Concept(
                        "Trigonometry",
                        "Angles and ratios"
                    ),

                    Concept(
                        "Statistics",
                        "Data collection and graphs"
                    ),

                    Concept(
                        "Probability",
                        "Chance and outcomes"
                    )
                )
            }

            "Social Science" -> {

                listOf(

                    Concept(
                        "History",
                        "Past civilizations and freedom movement"
                    ),

                    Concept(
                        "Geography",
                        "Earth, climate and rivers"
                    ),

                    Concept(
                        "Civics",
                        "Rights, democracy and constitution"
                    ),

                    Concept(
                        "Economics",
                        "Money, trade and economy"
                    ),

                    Concept(
                        "Indian Constitution",
                        "Fundamental laws of India"
                    )
                )
            }

            else -> {

                listOf(

                    Concept(
                        "Coming Soon",
                        "More content will be added"
                    )
                )
            }
        }
    }
}