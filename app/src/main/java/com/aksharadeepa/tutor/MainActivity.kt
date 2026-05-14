package com.aksharadeepa.tutor

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.aksharadeepa.tutor.databinding.ActivityMainBinding
import com.aksharadeepa.tutor.model.Subject
import com.aksharadeepa.tutor.ui.progress.ProgressManager
import com.aksharadeepa.tutor.ui.subjects.ChapterActivity
import com.aksharadeepa.tutor.ui.subjects.SubjectAdapter

class MainActivity : AppCompatActivity() {

    private lateinit var binding:
            ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding =
            ActivityMainBinding.inflate(layoutInflater)

        setContentView(binding.root)

        setupSubjects()

        setupSummary()
    }

    private fun setupSubjects() {

        val subjectList = listOf(

            Subject(
                1,
                "Science"
            ),

            Subject(
                2,
                "Social Science"
            ),

            Subject(
                3,
                "Mathematics"
            )
        )

        val adapter =
            SubjectAdapter(subjectList)

        binding.subjectRecyclerView.layoutManager =
            LinearLayoutManager(this)

        binding.subjectRecyclerView.adapter =
            adapter

        adapter.setOnItemClickListener { subject ->

            val intent =
                Intent(
                    this,
                    ChapterActivity::class.java
                )

            intent.putExtra(
                "subjectName",
                subject.name
            )

            startActivity(intent)
        }
    }

    private fun setupSummary() {

        val progressManager =
            ProgressManager(this)

        binding.summaryTitleText.text =
            "Performance Summary"

        binding.summaryText.text =

            "Weak Subject: ${
                progressManager.getWeakSubject()
            }\n\n" +

                    "Complete more quizzes to improve overall progress."
    }
}