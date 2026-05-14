package com.aksharadeepa.tutor.ui.subjects

import android.content.Intent
import android.os.Bundle

import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager

import com.aksharadeepa.tutor.databinding.ActivityChapterDetailBinding
import com.aksharadeepa.tutor.model.Concept
import com.aksharadeepa.tutor.ui.quiz.QuizActivity

class ChapterDetailActivity : AppCompatActivity() {

    private lateinit var binding:
            ActivityChapterDetailBinding

    private lateinit var chapterName: String

    override fun onCreate(
        savedInstanceState: Bundle?
    ) {

        super.onCreate(savedInstanceState)

        binding =
            ActivityChapterDetailBinding.inflate(
                layoutInflater
            )

        setContentView(binding.root)

        chapterName =
            intent.getStringExtra(
                "chapter_name"
            ) ?: ""

        binding.chapterTitleText.text =
            chapterName

        setupConcepts()

        binding.startQuizButton.setOnClickListener {

            val intent =
                Intent(
                    this,
                    QuizActivity::class.java
                )

            intent.putExtra(
                "chapter_name",
                chapterName
            )

            startActivity(intent)
        }
    }

    private fun setupConcepts() {

        val conceptList =
            getConcepts(chapterName)

        val adapter =
            ConceptAdapter(conceptList)

        binding.conceptRecyclerView.layoutManager =
            LinearLayoutManager(this)

        binding.conceptRecyclerView.adapter =
            adapter
    }

    private fun getConcepts(
        chapter: String
    ): List<Concept> {

        return when (chapter) {

            "Physics" -> {

                listOf(

                    Concept(
                        "Motion",
                        "Study of movement"
                    ),

                    Concept(
                        "Force",
                        "Push or pull"
                    ),

                    Concept(
                        "Energy",
                        "Ability to do work"
                    ),

                    Concept(
                        "Gravity",
                        "Force toward Earth"
                    )
                )
            }

            "Chemistry" -> {

                listOf(

                    Concept(
                        "Atoms",
                        "Smallest particle of matter"
                    ),

                    Concept(
                        "Molecules",
                        "Group of atoms"
                    ),

                    Concept(
                        "Reactions",
                        "Substances changing"
                    ),

                    Concept(
                        "Acids & Bases",
                        "Chemical properties"
                    )
                )
            }

            "Biology" -> {

                listOf(

                    Concept(
                        "Cells",
                        "Basic unit of life"
                    ),

                    Concept(
                        "Plants",
                        "Photosynthesis and growth"
                    ),

                    Concept(
                        "Human Body",
                        "Organs and systems"
                    ),

                    Concept(
                        "Genetics",
                        "Study of heredity"
                    )
                )
            }

            "Algebra" -> {

                listOf(

                    Concept(
                        "Variables",
                        "Symbols representing values"
                    ),

                    Concept(
                        "Equations",
                        "Mathematical equality"
                    ),

                    Concept(
                        "Expressions",
                        "Combination of numbers and variables"
                    )
                )
            }

            "Geometry" -> {

                listOf(

                    Concept(
                        "Triangles",
                        "Three-sided polygon"
                    ),

                    Concept(
                        "Circles",
                        "Round geometric shape"
                    ),

                    Concept(
                        "Angles",
                        "Formed between two lines"
                    )
                )
            }

            "Trigonometry" -> {

                listOf(

                    Concept(
                        "Sine",
                        "Trigonometric ratio"
                    ),

                    Concept(
                        "Cosine",
                        "Adjacent over hypotenuse"
                    ),

                    Concept(
                        "Tangent",
                        "Opposite over adjacent"
                    )
                )
            }

            "History" -> {

                listOf(

                    Concept(
                        "Ancient Civilizations",
                        "Early human societies"
                    ),

                    Concept(
                        "Freedom Movements",
                        "Fight for independence"
                    ),

                    Concept(
                        "Empires",
                        "Large ruled kingdoms"
                    )
                )
            }

            "Geography" -> {

                listOf(

                    Concept(
                        "Mountains",
                        "High landforms"
                    ),

                    Concept(
                        "Rivers",
                        "Flowing water bodies"
                    ),

                    Concept(
                        "Climate",
                        "Long-term weather"
                    )
                )
            }

            "Civics" -> {

                listOf(

                    Concept(
                        "Democracy",
                        "Government by people"
                    ),

                    Concept(
                        "Constitution",
                        "Laws of country"
                    ),

                    Concept(
                        "Rights",
                        "Freedoms of citizens"
                    )
                )
            }

            else -> {

                listOf(

                    Concept(
                        "Coming Soon",
                        "More concepts will be added"
                    )
                )
            }
        }
    }
}