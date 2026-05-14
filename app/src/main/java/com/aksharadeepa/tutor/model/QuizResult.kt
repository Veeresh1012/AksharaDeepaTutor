package com.aksharadeepa.tutor.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "quiz_results")

data class QuizResult(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val chapterName: String,

    val score: Int,

    val total: Int,

    val timestamp: Long
)