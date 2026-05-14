package com.aksharadeepa.tutor.ui.subjects

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.aksharadeepa.tutor.databinding.ActivityTopicDetailBinding
import com.aksharadeepa.tutor.ui.quiz.QuizActivity

class TopicDetailActivity : AppCompatActivity() {

    private lateinit var binding:
            ActivityTopicDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding =
            ActivityTopicDetailBinding.inflate(layoutInflater)

        setContentView(binding.root)

        val chapterName =
            intent.getStringExtra("chapterName")
                ?: ""

        title = chapterName

        binding.topicTitle.text =
            chapterName

        binding.topicNotes.text =
            getNotes(chapterName)

        binding.startQuizButton.setOnClickListener {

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
        }
    }

    private fun getNotes(
        chapterName: String
    ): String {

        return when (chapterName) {

            "Physics" ->

                "• Force is a push or pull.\n\n" +
                        "• Speed = Distance / Time.\n\n" +
                        "• Newton is SI unit of force.\n\n" +
                        "• Energy cannot be created or destroyed."

            "Chemistry" ->

                "• Water formula is H2O.\n\n" +
                        "• Acids have pH less than 7.\n\n" +
                        "• Atoms combine to form molecules.\n\n" +
                        "• Chemical reactions form new substances."

            "Biology" ->

                "• Cell is basic unit of life.\n\n" +
                        "• Plants prepare food by photosynthesis.\n\n" +
                        "• Human body contains organ systems.\n\n" +
                        "• Nutrition is important for growth."

            "Algebra" ->

                "• Variables are represented using letters.\n\n" +
                        "• Equations contain '=' symbol.\n\n" +
                        "• Solve equations step-by-step.\n\n" +
                        "• Algebra helps represent relationships."

            "Geometry" ->

                "• Triangle angles add to 180°.\n\n" +
                        "• Square has 4 equal sides.\n\n" +
                        "• Circle radius is half diameter.\n\n" +
                        "• Shapes are measured using formulas."

            "Trigonometry" ->

                "• sin, cos and tan are trigonometric ratios.\n\n" +
                        "• sin 90° = 1.\n\n" +
                        "• cos 0° = 1.\n\n" +
                        "• Used in height and distance problems."

            "History" ->

                "• India got independence in 1947.\n\n" +
                        "• Freedom fighters sacrificed for nation.\n\n" +
                        "• British ruled India for many years.\n\n" +
                        "• Historical events shape society."

            "Geography" ->

                "• Earth has continents and oceans.\n\n" +
                        "• Climate affects environment.\n\n" +
                        "• Maps help locate places.\n\n" +
                        "• Resources are important for development."

            else ->

                "• Government makes laws.\n\n" +
                        "• Citizens have rights and duties.\n\n" +
                        "• Democracy allows voting.\n\n" +
                        "• Constitution is supreme law."
        }
    }
}