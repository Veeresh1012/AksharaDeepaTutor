package com.aksharadeepa.tutor.content

object ChapterContent {

    fun getContent(
        chapter: String
    ): String {

        return when (chapter) {

            "Physics" -> {

                """
                PHYSICS

                Introduction:
                Physics is the branch of science that studies matter, motion, energy, and force.

                Key Concepts:
                • Motion
                • Force
                • Energy
                • Gravity

                Important Formula:
                Force = Mass × Acceleration

                Real Life Example:
                A football moves when kicked because force is applied.

                Summary:
                Physics helps us understand how objects behave in the real world.
                """.trimIndent()
            }

            "Chemistry" -> {

                """
                CHEMISTRY

                Introduction:
                Chemistry studies substances and chemical reactions.

                Key Concepts:
                • Atoms
                • Molecules
                • Reactions
                • Acids and Bases

                Important Point:
                Chemical reactions create new substances.

                Real Life Example:
                Rusting of iron is a chemical reaction.

                Summary:
                Chemistry explains how materials interact and change.
                """.trimIndent()
            }

            "Biology" -> {

                """
                BIOLOGY

                Introduction:
                Biology is the study of living organisms.

                Key Concepts:
                • Cells
                • Human Body
                • Plants
                • Genetics

                Important Point:
                Cells are the basic unit of life.

                Real Life Example:
                Plants prepare food using photosynthesis.

                Summary:
                Biology helps us understand life and living organisms.
                """.trimIndent()
            }

            "Algebra" -> {

                """
                ALGEBRA

                Introduction:
                Algebra uses symbols and variables to solve problems.

                Key Concepts:
                • Variables
                • Equations
                • Expressions

                Important Formula:
                a + b = b + a

                Real Life Example:
                Algebra is used in banking and engineering.

                Summary:
                Algebra simplifies mathematical problem solving.
                """.trimIndent()
            }

            "Geometry" -> {

                """
                GEOMETRY

                Introduction:
                Geometry studies shapes, sizes, and angles.

                Key Concepts:
                • Triangles
                • Circles
                • Angles

                Important Formula:
                Area of Rectangle = Length × Breadth

                Real Life Example:
                Geometry is used in architecture and design.

                Summary:
                Geometry helps measure and design structures.
                """.trimIndent()
            }

            "Trigonometry" -> {

                """
                TRIGONOMETRY

                Introduction:
                Trigonometry studies relationships between angles and sides.

                Key Concepts:
                • Sine
                • Cosine
                • Tangent

                Important Formula:
                sin²θ + cos²θ = 1

                Real Life Example:
                Used in navigation and construction.

                Summary:
                Trigonometry helps calculate distances and angles.
                """.trimIndent()
            }

            "History" -> {

                """
                HISTORY

                Introduction:
                History studies past events and civilizations.

                Key Concepts:
                • Ancient Civilizations
                • Freedom Movements
                • Empires

                Important Point:
                History teaches lessons from past events.

                Real Life Example:
                Indian Independence Movement.

                Summary:
                History helps understand cultural and political development.
                """.trimIndent()
            }

            "Geography" -> {

                """
                GEOGRAPHY

                Introduction:
                Geography studies Earth and its environments.

                Key Concepts:
                • Mountains
                • Rivers
                • Climate

                Important Point:
                Earth has different landforms and climates.

                Real Life Example:
                Monsoon climate in India.

                Summary:
                Geography explains Earth’s physical features.
                """.trimIndent()
            }

            "Civics" -> {

                """
                CIVICS

                Introduction:
                Civics studies government, rights, and responsibilities.

                Key Concepts:
                • Democracy
                • Constitution
                • Rights

                Important Point:
                Citizens have both rights and duties.

                Real Life Example:
                Voting in elections.

                Summary:
                Civics teaches responsible citizenship.
                """.trimIndent()
            }

            else -> {

                """
                Study material coming soon.
                """.trimIndent()
            }
        }
    }
}