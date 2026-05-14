package com.aksharadeepa.tutor.ui.progress

import android.content.Context

class ProgressManager(
    private val context: Context
) {

    private val prefs =
        context.getSharedPreferences(
            "student_progress",
            Context.MODE_PRIVATE
        )

    fun saveQuizScore(
        chapterName: String,
        score: Int
    ) {

        prefs.edit()
            .putInt(chapterName, score)
            .apply()
    }

    fun getQuizScore(
        chapterName: String
    ): Int {

        return prefs.getInt(
            chapterName,
            0
        )
    }

    fun isChapterCompleted(
        chapterName: String
    ): Boolean {

        return getQuizScore(
            chapterName
        ) > 0
    }

    fun getScienceProgress(): Int {

        val chapters = listOf(
            "Physics",
            "Chemistry",
            "Biology"
        )

        return calculateProgress(chapters)
    }

    fun getMathProgress(): Int {

        val chapters = listOf(
            "Algebra",
            "Geometry",
            "Trigonometry"
        )

        return calculateProgress(chapters)
    }

    fun getSocialScienceProgress(): Int {

        val chapters = listOf(
            "History",
            "Geography",
            "Civics"
        )

        return calculateProgress(chapters)
    }

    private fun calculateProgress(
        chapters: List<String>
    ): Int {

        var completed = 0

        chapters.forEach {

            if (isChapterCompleted(it)) {

                completed++
            }
        }

        return (completed * 100) / chapters.size
    }

    fun getWeakSubject(): String {

        val science =
            getScienceProgress()

        val maths =
            getMathProgress()

        val social =
            getSocialScienceProgress()

        return when {

            maths < science &&
                    maths < social -> "Mathematics"

            social < science &&
                    social < maths -> "Social Science"

            else -> "Science"
        }
    }

    fun getWeakTopic(
        subject: String
    ): String {

        val chapterList =
            when (subject) {

                "Science" -> listOf(
                    "Physics",
                    "Chemistry",
                    "Biology"
                )

                "Mathematics" -> listOf(
                    "Algebra",
                    "Geometry",
                    "Trigonometry"
                )

                else -> listOf(
                    "History",
                    "Geography",
                    "Civics"
                )
            }

        var weakTopic =
            chapterList[0]

        var lowestScore =
            getQuizScore(chapterList[0])

        chapterList.forEach { chapter ->

            val score =
                getQuizScore(chapter)

            if (score < lowestScore) {

                lowestScore = score

                weakTopic = chapter
            }
        }

        return weakTopic
    }
}