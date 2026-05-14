package com.aksharadeepa.tutor.ui.quiz

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.aksharadeepa.tutor.databinding.ActivityQuizBinding
import com.aksharadeepa.tutor.model.QuizQuestion

class QuizActivity : AppCompatActivity() {

    private lateinit var binding:
            ActivityQuizBinding

    private lateinit var questionList:
            List<QuizQuestion>

    private var currentQuestionIndex = 0

    private var score = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding =
            ActivityQuizBinding.inflate(layoutInflater)

        setContentView(binding.root)

        val chapterName =
            intent.getStringExtra("chapterName")
                ?: ""

        title = "$chapterName Quiz"

        questionList =
            getQuestions(chapterName)

        showQuestion()

        binding.startQuizButton.setOnClickListener {

            checkAnswer()
        }
    }

    private fun showQuestion() {

        if (currentQuestionIndex >= questionList.size) {

            val intent =
                Intent(
                    this,
                    QuizResultActivity::class.java
                )

            intent.putExtra(
                "score",
                score
            )

            intent.putExtra(
                "total",
                questionList.size
            )

            startActivity(intent)

            finish()

            return
        }

        val question =
            questionList[currentQuestionIndex]

        binding.questionNumberText.text =
            "Question ${currentQuestionIndex + 1}/${questionList.size}"

        binding.questionText.text =
            question.question

        binding.option1.text =
            question.options[0]

        binding.option2.text =
            question.options[1]

        binding.option3.text =
            question.options[2]

        binding.option4.text =
            question.options[3]

        binding.radioGroupOptions.clearCheck()
    }

    private fun checkAnswer() {

        val selectedId =
            binding.radioGroupOptions.checkedRadioButtonId

        if (selectedId == -1) {

            Toast.makeText(
                this,
                "Please select an answer",
                Toast.LENGTH_SHORT
            ).show()

            return
        }

        val selectedAnswerIndex =
            when (selectedId) {

                binding.option1.id -> 0

                binding.option2.id -> 1

                binding.option3.id -> 2

                else -> 3
            }

        val correctAnswer =
            questionList[currentQuestionIndex]
                .correctAnswer

        if (selectedAnswerIndex == correctAnswer) {

            score++
        }

        currentQuestionIndex++

        showQuestion()
    }

    private fun getQuestions(
        chapterName: String
    ): List<QuizQuestion> {

        return when (chapterName) {

            "Physics" -> physicsQuestions()

            "Chemistry" -> chemistryQuestions()

            "Biology" -> biologyQuestions()

            "Algebra" -> algebraQuestions()

            "Geometry" -> geometryQuestions()

            "Trigonometry" -> trigonometryQuestions()

            "History" -> historyQuestions()

            "Geography" -> geographyQuestions()

            else -> civicsQuestions()
        }
    }

    private fun physicsQuestions() = listOf(

        QuizQuestion(
            "What is force?",
            listOf(
                "Push or pull",
                "Mass",
                "Energy",
                "Power"
            ),
            0
        ),

        QuizQuestion(
            "SI unit of force?",
            listOf(
                "Newton",
                "Volt",
                "Watt",
                "Joule"
            ),
            0
        ),

        QuizQuestion(
            "Speed formula?",
            listOf(
                "Distance/Time",
                "Mass×Volume",
                "Force×Area",
                "Current×Voltage"
            ),
            0
        ),

        QuizQuestion(
            "Gravity pulls objects?",
            listOf(
                "Down",
                "Up",
                "Sideways",
                "None"
            ),
            0
        ),

        QuizQuestion(
            "Energy can be?",
            listOf(
                "Transferred",
                "Destroyed",
                "Lost forever",
                "Removed"
            ),
            0
        ),

        QuizQuestion(
            "Motion means?",
            listOf(
                "Movement",
                "Sleep",
                "Heat",
                "Light"
            ),
            0
        ),

        QuizQuestion(
            "Earth revolves around?",
            listOf(
                "Sun",
                "Moon",
                "Mars",
                "Jupiter"
            ),
            0
        ),

        QuizQuestion(
            "Unit of work?",
            listOf(
                "Joule",
                "Volt",
                "Newton",
                "Meter"
            ),
            0
        ),

        QuizQuestion(
            "Which is renewable?",
            listOf(
                "Solar",
                "Coal",
                "Petrol",
                "Diesel"
            ),
            0
        ),

        QuizQuestion(
            "Light travels fastest in?",
            listOf(
                "Vacuum",
                "Water",
                "Air",
                "Glass"
            ),
            0
        )
    )

    private fun chemistryQuestions() = listOf(

        QuizQuestion(
            "Water formula?",
            listOf(
                "H2O",
                "CO2",
                "O2",
                "NaCl"
            ),
            0
        ),

        QuizQuestion(
            "Acids have pH?",
            listOf(
                "Less than 7",
                "More than 7",
                "Equal to 7",
                "None"
            ),
            0
        ),

        QuizQuestion(
            "Atoms form?",
            listOf(
                "Molecules",
                "Cells",
                "Organs",
                "Tissues"
            ),
            0
        ),

        QuizQuestion(
            "NaCl is?",
            listOf(
                "Salt",
                "Sugar",
                "Water",
                "Acid"
            ),
            0
        ),

        QuizQuestion(
            "Gas essential for breathing?",
            listOf(
                "Oxygen",
                "Hydrogen",
                "Nitrogen",
                "Helium"
            ),
            0
        ),

        QuizQuestion(
            "Chemical reaction creates?",
            listOf(
                "New substance",
                "Light only",
                "Nothing",
                "Sound only"
            ),
            0
        ),

        QuizQuestion(
            "Rust forms on?",
            listOf(
                "Iron",
                "Gold",
                "Silver",
                "Copper"
            ),
            0
        ),

        QuizQuestion(
            "Symbol of Sodium?",
            listOf(
                "Na",
                "S",
                "So",
                "Sn"
            ),
            0
        ),

        QuizQuestion(
            "Liquid metal?",
            listOf(
                "Mercury",
                "Iron",
                "Copper",
                "Gold"
            ),
            0
        ),

        QuizQuestion(
            "Most abundant gas?",
            listOf(
                "Nitrogen",
                "Oxygen",
                "Hydrogen",
                "CO2"
            ),
            0
        )
    )

    private fun biologyQuestions() = listOf(

        QuizQuestion(
            "Basic unit of life?",
            listOf(
                "Cell",
                "Atom",
                "Tissue",
                "Organ"
            ),
            0
        ),

        QuizQuestion(
            "Plants prepare food by?",
            listOf(
                "Photosynthesis",
                "Respiration",
                "Digestion",
                "Fermentation"
            ),
            0
        ),

        QuizQuestion(
            "Human heart pumps?",
            listOf(
                "Blood",
                "Water",
                "Air",
                "Oxygen"
            ),
            0
        ),

        QuizQuestion(
            "Largest organ in body?",
            listOf(
                "Skin",
                "Heart",
                "Liver",
                "Lung"
            ),
            0
        ),

        QuizQuestion(
            "Humans breathe using?",
            listOf(
                "Lungs",
                "Kidneys",
                "Brain",
                "Skin"
            ),
            0
        ),

        QuizQuestion(
            "Green pigment in plants?",
            listOf(
                "Chlorophyll",
                "Hemoglobin",
                "Melanin",
                "Protein"
            ),
            0
        ),

        QuizQuestion(
            "Bones provide?",
            listOf(
                "Support",
                "Light",
                "Energy",
                "Heat"
            ),
            0
        ),

        QuizQuestion(
            "Blood is pumped by?",
            listOf(
                "Heart",
                "Lungs",
                "Kidney",
                "Brain"
            ),
            0
        ),

        QuizQuestion(
            "Vitamin from sunlight?",
            listOf(
                "Vitamin D",
                "Vitamin A",
                "Vitamin C",
                "Vitamin K"
            ),
            0
        ),

        QuizQuestion(
            "Plants release?",
            listOf(
                "Oxygen",
                "Nitrogen",
                "Hydrogen",
                "Smoke"
            ),
            0
        )
    )

    private fun algebraQuestions() = listOf(

        QuizQuestion(
            "What is x in x + 2 = 5?",
            listOf(
                "3",
                "5",
                "2",
                "7"
            ),
            0
        ),

        QuizQuestion(
            "Value of 2x when x=4?",
            listOf(
                "8",
                "6",
                "4",
                "2"
            ),
            0
        ),

        QuizQuestion(
            "x² means?",
            listOf(
                "x × x",
                "x + x",
                "2x",
                "x - x"
            ),
            0
        ),

        QuizQuestion(
            "Solve: 10 - x = 6",
            listOf(
                "4",
                "6",
                "10",
                "16"
            ),
            0
        ),

        QuizQuestion(
            "Simplify: x + x",
            listOf(
                "2x",
                "x²",
                "0",
                "1"
            ),
            0
        ),

        QuizQuestion(
            "Variable means?",
            listOf(
                "Unknown value",
                "Known value",
                "Shape",
                "Planet"
            ),
            0
        ),

        QuizQuestion(
            "5x when x=2?",
            listOf(
                "10",
                "5",
                "2",
                "7"
            ),
            0
        ),

        QuizQuestion(
            "Equation contains?",
            listOf(
                "=",
                "+ only",
                "- only",
                "%"
            ),
            0
        ),

        QuizQuestion(
            "Algebra is part of?",
            listOf(
                "Mathematics",
                "Science",
                "Biology",
                "History"
            ),
            0
        ),

        QuizQuestion(
            "x - 5 = 2, x=?",
            listOf(
                "7",
                "5",
                "2",
                "10"
            ),
            0
        )
    )

    private fun geometryQuestions() = listOf(

        QuizQuestion(
            "Triangle has how many sides?",
            listOf(
                "3",
                "4",
                "5",
                "2"
            ),
            0
        ),

        QuizQuestion(
            "Angles in triangle total?",
            listOf(
                "180",
                "360",
                "90",
                "270"
            ),
            0
        ),

        QuizQuestion(
            "Square has equal?",
            listOf(
                "Sides",
                "Circles",
                "Angles only",
                "None"
            ),
            0
        ),

        QuizQuestion(
            "Rectangle has?",
            listOf(
                "4 sides",
                "3 sides",
                "5 sides",
                "6 sides"
            ),
            0
        ),

        QuizQuestion(
            "Circle radius is?",
            listOf(
                "Half diameter",
                "Double diameter",
                "Area",
                "Perimeter"
            ),
            0
        ),

        QuizQuestion(
            "Area measures?",
            listOf(
                "Surface",
                "Length",
                "Weight",
                "Time"
            ),
            0
        ),

        QuizQuestion(
            "Perimeter measures?",
            listOf(
                "Boundary",
                "Area",
                "Volume",
                "Weight"
            ),
            0
        ),

        QuizQuestion(
            "Shape with 4 equal sides?",
            listOf(
                "Square",
                "Triangle",
                "Circle",
                "Oval"
            ),
            0
        ),

        QuizQuestion(
            "Polygon means?",
            listOf(
                "Closed shape",
                "Open shape",
                "Line",
                "Point"
            ),
            0
        ),

        QuizQuestion(
            "Diameter passes through?",
            listOf(
                "Center",
                "Corner",
                "Edge",
                "Height"
            ),
            0
        )
    )

    private fun trigonometryQuestions() = listOf(

        QuizQuestion(
            "sin 90° = ?",
            listOf(
                "1",
                "0",
                "-1",
                "90"
            ),
            0
        ),

        QuizQuestion(
            "cos 0° = ?",
            listOf(
                "1",
                "0",
                "90",
                "-1"
            ),
            0
        ),

        QuizQuestion(
            "tan 45° = ?",
            listOf(
                "1",
                "0",
                "45",
                "2"
            ),
            0
        ),

        QuizQuestion(
            "Trigonometry studies?",
            listOf(
                "Angles",
                "Plants",
                "Cells",
                "Maps"
            ),
            0
        ),

        QuizQuestion(
            "sin means?",
            listOf(
                "Sine",
                "Cosine",
                "Tangent",
                "Angle"
            ),
            0
        ),

        QuizQuestion(
            "cos means?",
            listOf(
                "Cosine",
                "Circle",
                "Count",
                "Corner"
            ),
            0
        ),

        QuizQuestion(
            "tan means?",
            listOf(
                "Tangent",
                "Triangle",
                "Total",
                "Top"
            ),
            0
        ),

        QuizQuestion(
            "Used in?",
            listOf(
                "Height & distance",
                "Cooking",
                "Biology",
                "History"
            ),
            0
        ),

        QuizQuestion(
            "sin²A + cos²A = ?",
            listOf(
                "1",
                "0",
                "2",
                "A"
            ),
            0
        ),

        QuizQuestion(
            "Triangle based math?",
            listOf(
                "Trigonometry",
                "Biology",
                "Chemistry",
                "History"
            ),
            0
        )
    )

    private fun historyQuestions() = listOf(

        QuizQuestion(
            "India got independence in?",
            listOf(
                "1947",
                "1950",
                "1930",
                "1962"
            ),
            0
        ),

        QuizQuestion(
            "Father of Nation?",
            listOf(
                "Mahatma Gandhi",
                "Nehru",
                "Bose",
                "Patel"
            ),
            0
        ),

        QuizQuestion(
            "British ruled?",
            listOf(
                "India",
                "Japan",
                "Russia",
                "Brazil"
            ),
            0
        ),

        QuizQuestion(
            "History studies?",
            listOf(
                "Past events",
                "Future",
                "Plants",
                "Space"
            ),
            0
        ),

        QuizQuestion(
            "Freedom fighters fought for?",
            listOf(
                "Independence",
                "Games",
                "Money",
                "Food"
            ),
            0
        ),

        QuizQuestion(
            "Taj Mahal built by?",
            listOf(
                "Shah Jahan",
                "Akbar",
                "Babar",
                "Ashoka"
            ),
            0
        ),

        QuizQuestion(
            "Ashoka was?",
            listOf(
                "King",
                "Scientist",
                "Doctor",
                "Teacher"
            ),
            0
        ),

        QuizQuestion(
            "National movement was against?",
            listOf(
                "British",
                "French",
                "Japan",
                "China"
            ),
            0
        ),

        QuizQuestion(
            "Constitution came in?",
            listOf(
                "1950",
                "1947",
                "1960",
                "1935"
            ),
            0
        ),

        QuizQuestion(
            "Red Fort is in?",
            listOf(
                "Delhi",
                "Mumbai",
                "Mysore",
                "Goa"
            ),
            0
        )
    )

    private fun geographyQuestions() = listOf(

        QuizQuestion(
            "Largest continent?",
            listOf(
                "Asia",
                "Europe",
                "Africa",
                "Australia"
            ),
            0
        ),

        QuizQuestion(
            "Earth has how many poles?",
            listOf(
                "2",
                "1",
                "4",
                "6"
            ),
            0
        ),

        QuizQuestion(
            "India is in?",
            listOf(
                "Asia",
                "Europe",
                "Africa",
                "America"
            ),
            0
        ),

        QuizQuestion(
            "Blue planet?",
            listOf(
                "Earth",
                "Mars",
                "Moon",
                "Jupiter"
            ),
            0
        ),

        QuizQuestion(
            "Largest ocean?",
            listOf(
                "Pacific",
                "Indian",
                "Atlantic",
                "Arctic"
            ),
            0
        ),

        QuizQuestion(
            "Map shows?",
            listOf(
                "Locations",
                "Cells",
                "Equations",
                "Atoms"
            ),
            0
        ),

        QuizQuestion(
            "Climate affects?",
            listOf(
                "Environment",
                "Equations",
                "Computers",
                "Engines"
            ),
            0
        ),

        QuizQuestion(
            "Mount Everest is?",
            listOf(
                "Mountain",
                "River",
                "Desert",
                "Forest"
            ),
            0
        ),

        QuizQuestion(
            "River water flows to?",
            listOf(
                "Sea",
                "Mountain",
                "Moon",
                "Forest"
            ),
            0
        ),

        QuizQuestion(
            "Resources help?",
            listOf(
                "Development",
                "Destruction",
                "Pollution",
                "Silence"
            ),
            0
        )
    )

    private fun civicsQuestions() = listOf(

        QuizQuestion(
            "India is a?",
            listOf(
                "Democracy",
                "Kingdom",
                "Empire",
                "Colony"
            ),
            0
        ),

        QuizQuestion(
            "Citizens can?",
            listOf(
                "Vote",
                "Rule alone",
                "Ignore laws",
                "Break rules"
            ),
            0
        ),

        QuizQuestion(
            "Constitution is?",
            listOf(
                "Supreme law",
                "Story book",
                "Map",
                "Novel"
            ),
            0
        ),

        QuizQuestion(
            "Government makes?",
            listOf(
                "Laws",
                "Mountains",
                "Rivers",
                "Planets"
            ),
            0
        ),

        QuizQuestion(
            "Democracy means?",
            listOf(
                "People rule",
                "King rule",
                "Army rule",
                "No laws"
            ),
            0
        ),

        QuizQuestion(
            "Citizens have?",
            listOf(
                "Rights and duties",
                "No duties",
                "No rights",
                "Only taxes"
            ),
            0
        ),

        QuizQuestion(
            "Voting age in India?",
            listOf(
                "18",
                "16",
                "21",
                "25"
            ),
            0
        ),

        QuizQuestion(
            "Parliament is in?",
            listOf(
                "Delhi",
                "Mumbai",
                "Mysore",
                "Goa"
            ),
            0
        ),

        QuizQuestion(
            "President is?",
            listOf(
                "Head of State",
                "Judge",
                "Teacher",
                "Doctor"
            ),
            0
        ),

        QuizQuestion(
            "Laws maintain?",
            listOf(
                "Order",
                "Silence",
                "Heat",
                "Darkness"
            ),
            0
        )
    )
}