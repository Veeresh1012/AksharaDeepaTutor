package com.aksharadeepa.tutor.ui.subjects

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.aksharadeepa.tutor.databinding.ActivityChapterBinding
import com.aksharadeepa.tutor.model.Chapter

class ChapterActivity : AppCompatActivity() {

    private lateinit var binding:
            ActivityChapterBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding =
            ActivityChapterBinding.inflate(layoutInflater)

        setContentView(binding.root)

        val subjectName =
            intent.getStringExtra("subjectName")
                ?: ""

        title = subjectName

        setupRecyclerView(subjectName)
    }

    private fun setupRecyclerView(
        subjectName: String
    ) {

        val chapterList =
            getChapters(subjectName)

        val adapter =
            ChapterAdapter(chapterList)

        binding.chapterRecyclerView.layoutManager =
            LinearLayoutManager(this)

        binding.chapterRecyclerView.adapter =
            adapter

        adapter.setOnItemClickListener { chapter ->

            val intent =
                Intent(
                    this,
                    TopicDetailActivity::class.java
                )

            intent.putExtra(
                "chapterName",
                chapter.title
            )

            startActivity(intent)
        }
    }

    private fun getChapters(
        subjectName: String
    ): List<Chapter> {

        return when (subjectName) {

            "Science" -> listOf(

                Chapter(
                    1,
                    "Science",
                    "Physics",
                    "Learn motion, force, energy and laws of physics",
                    10
                ),

                Chapter(
                    2,
                    "Science",
                    "Chemistry",
                    "Learn atoms, reactions, acids and compounds",
                    10
                ),

                Chapter(
                    3,
                    "Science",
                    "Biology",
                    "Learn cells, organs, plants and human body",
                    10
                )
            )

            "Mathematics" -> listOf(

                Chapter(
                    4,
                    "Mathematics",
                    "Algebra",
                    "Learn equations, variables and expressions",
                    10
                ),

                Chapter(
                    5,
                    "Mathematics",
                    "Geometry",
                    "Learn shapes, angles, area and perimeter",
                    10
                ),

                Chapter(
                    6,
                    "Mathematics",
                    "Trigonometry",
                    "Learn sine, cosine and tangent concepts",
                    10
                )
            )

            else -> listOf(

                Chapter(
                    7,
                    "Social Science",
                    "History",
                    "Learn independence movement and kings",
                    10
                ),

                Chapter(
                    8,
                    "Social Science",
                    "Geography",
                    "Learn earth, maps, climate and resources",
                    10
                ),

                Chapter(
                    9,
                    "Social Science",
                    "Civics",
                    "Learn democracy, rights and constitution",
                    10
                )
            )
        }
    }
}