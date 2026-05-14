package com.aksharadeepa.tutor.ui.subjects

import android.content.Intent
import android.os.Bundle

import androidx.appcompat.app.AppCompatActivity

import com.aksharadeepa.tutor.databinding.ActivityConceptDetailBinding
import com.aksharadeepa.tutor.ui.quiz.QuizActivity

class ConceptDetailActivity : AppCompatActivity() {

    private lateinit var binding:
            ActivityConceptDetailBinding

    private lateinit var topicName: String

    override fun onCreate(
        savedInstanceState: Bundle?
    ) {

        super.onCreate(savedInstanceState)

        binding =
            ActivityConceptDetailBinding.inflate(
                layoutInflater
            )

        setContentView(binding.root)

        topicName =
            intent.getStringExtra(
                "concept_name"
            ) ?: ""

        binding.conceptTitleText.text =
            topicName

        binding.conceptDetailText.text =
            getTopicContent(topicName)

        binding.startQuizButton.setOnClickListener {

            val intent =
                Intent(
                    this,
                    QuizActivity::class.java
                )

            intent.putExtra(
                "chapter_name",
                topicName
            )

            startActivity(intent)
        }
    }

    private fun getTopicContent(
        topic: String
    ): String {

        return when (topic) {

            "Physics" -> {

                """
PHYSICS

Physics helps us understand how objects move and interact.

IMPORTANT TOPICS:
• Motion
• Force
• Energy
• Gravity

MOTION:
Movement of objects from one place to another.

FORCE:
Push or pull acting on objects.

ENERGY:
Ability to do work.

GRAVITY:
Force pulling objects toward Earth.

FORMULAS:
Speed = Distance ÷ Time
Force = Mass × Acceleration

REAL LIFE USES:
• Vehicles
• Electricity
• Machines
• Space Science

EXAM TIPS:
• Learn formulas carefully
• Practice numerical problems
• Understand SI Units

MOST ASKED QUESTIONS:
• Define force
• Explain gravity
• State SI units
                """.trimIndent()
            }

            "Chemistry" -> {

                """
CHEMISTRY

Chemistry studies substances and reactions.

IMPORTANT TOPICS:
• Atoms
• Molecules
• Reactions
• Acids & Bases

ATOMS:
Smallest unit of matter.

MOLECULES:
Combination of atoms.

REACTIONS:
Substances changing into new substances.

ACIDS & BASES:
Important chemical substances.

REAL LIFE USES:
• Medicines
• Cooking
• Industries
• Agriculture

EXAM TIPS:
• Learn formulas and symbols
• Practice balancing equations

MOST ASKED QUESTIONS:
• Define atom
• What is molecule?
• Explain chemical reaction
                """.trimIndent()
            }

            "Biology" -> {

                """
BIOLOGY

Biology studies living organisms.

IMPORTANT TOPICS:
• Cells
• Plants
• Human Body
• Genetics

CELLS:
Basic unit of life.

PLANTS:
Prepare food using photosynthesis.

HUMAN BODY:
Contains organs and systems.

GENETICS:
Study of heredity.

REAL LIFE USES:
• Medicine
• Agriculture
• Health Science

EXAM TIPS:
• Draw neat diagrams
• Learn functions of organs

MOST ASKED QUESTIONS:
• Define cell
• Explain photosynthesis
• Name body systems
                """.trimIndent()
            }

            "Algebra" -> {

                """
ALGEBRA

Algebra uses variables and equations.

IMPORTANT TOPICS:
• Variables
• Equations
• Expressions

VARIABLE:
Symbol representing value.

EQUATION:
Mathematical equality.

FORMULAS:
a + b = b + a

REAL LIFE USES:
• Banking
• Engineering
• Computer Science

EXAM TIPS:
• Practice equations daily
• Learn formulas carefully
                """.trimIndent()
            }

            "Geometry" -> {

                """
GEOMETRY

Geometry studies shapes and measurements.

IMPORTANT TOPICS:
• Triangles
• Circles
• Angles

FORMULAS:
Area = Length × Breadth
Area of Triangle = 1/2 × Base × Height

REAL LIFE USES:
• Architecture
• Construction
• Design

EXAM TIPS:
• Practice diagrams
• Memorize formulas
                """.trimIndent()
            }

            "Trigonometry" -> {

                """
TRIGONOMETRY

Trigonometry studies angles and ratios.

IMPORTANT TOPICS:
• Sine
• Cosine
• Tangent

FORMULAS:
sin θ = Opposite/Hypotenuse
cos θ = Adjacent/Hypotenuse

REAL LIFE USES:
• Navigation
• Construction
• Astronomy

EXAM TIPS:
• Learn trigonometric values
• Practice problems regularly
                """.trimIndent()
            }

            "History" -> {

                """
HISTORY

History studies past events and civilizations.

IMPORTANT TOPICS:
• Ancient Civilizations
• Freedom Movement
• Empires

IMPORTANT EVENTS:
• Indian Independence
• Mughal Empire
• Maurya Empire

EXAM TIPS:
• Remember years and events
• Learn important leaders
                """.trimIndent()
            }

            "Geography" -> {

                """
GEOGRAPHY

Geography studies Earth and environment.

IMPORTANT TOPICS:
• Mountains
• Rivers
• Climate

EXAMPLES:
• Himalayas
• Ganga River
• Monsoon Climate

EXAM TIPS:
• Practice maps
• Learn landforms carefully
                """.trimIndent()
            }

            "Civics" -> {

                """
CIVICS

Civics studies rights and government.

IMPORTANT TOPICS:
• Democracy
• Constitution
• Rights

IMPORTANT FACTS:
• India is largest democracy
• Constitution started in 1950

EXAM TIPS:
• Learn fundamental rights
• Understand democracy concepts
                """.trimIndent()
            }

            else -> {

                """
Detailed explanation coming soon.
                """.trimIndent()
            }
        }
    }
}