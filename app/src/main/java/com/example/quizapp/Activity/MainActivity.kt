package com.example.quizapp.Activity

import android.content.Intent
import android.os.Bundle
import android.view.Window
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.quizapp.Domain.QuestionModel
import com.example.quizapp.R
import com.example.quizapp.databinding.ActivityMainBinding
import java.util.ArrayList

class MainActivity : AppCompatActivity() {
    lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val mainLayout = binding.mainLayout

        // status bar
        ViewCompat.setOnApplyWindowInsetsListener(mainLayout) { view, windowInsets ->
            val insets = windowInsets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(insets.left, insets.top, insets.right, insets.bottom)
            WindowInsetsCompat.CONSUMED
        }

        val window:Window = this@MainActivity.window
        window.statusBarColor = ContextCompat.getColor(this@MainActivity, R.color.gray)

        binding.apply {
            bottomMenu.setItemSelected(R.id.home)
            bottomMenu.setOnItemSelectedListener {
                if (it == R.id.Board) {
                    startActivity(Intent(this@MainActivity, LeaderActivity::class.java))
                }
            }

            singleBtn.setOnClickListener {
                val intent = Intent(this@MainActivity, LeaderActivity::class.java)
                intent.putParcelableArrayListExtra("list", ArrayList(questionList()))
                startActivity(intent)
            }
        }
    }

    // daftar pertanyaan
    private fun questionList(): MutableList<QuestionModel> {
        val question: MutableList<QuestionModel> = mutableListOf()
        question.add(
            QuestionModel(
                1,
                "Which planet is the largest planet in the solar system?",
                "Earth",
                "Mars",
                "Neptune",
                "Jupiter",
                "d",
                5,
                "q_1",
                null
            )
        )
        question.add(
            QuestionModel(
                2,
                "What is the capital city of Japan?",
                "Seoul",
                "Beijing",
                "Tokyo",
                "Bangkok",
                "c",
                5,
                "q_2",
                null
            )
        )
        question.add(
            QuestionModel(
                3,
                "Who painted the Mona Lisa?",
                "Vincent van Gogh",
                "Leonardo da Vinci",
                "Pablo Picasso",
                "Michelangelo",
                "b",
                5,
                "q_3",
                null
            )
        )
        question.add(
            QuestionModel(
                4,
                "What is the hardest natural substance on Earth?",
                "Gold",
                "Iron",
                "Diamond",
                "Quartz",
                "c",
                5,
                "q_4",
                null
            )
        )
        question.add(
            QuestionModel(
                5,
                "Which element has the chemical symbol 'O'?",
                "Oxygen",
                "Gold",
                "Osmium",
                "Oganesson",
                "a",
                5,
                "q_5",
                null
            )
        )
        question.add(
            QuestionModel(
                6,
                "How many continents are there in the world?",
                "5",
                "6",
                "7",
                "8",
                "c",
                5,
                "q_6",
                null
            )
        )
        question.add(
            QuestionModel(
                7,
                "What is the main ingredient in guacamole?",
                "Tomato",
                "Avocado",
                "Onion",
                "Lime",
                "b",
                5,
                "q_7",
                null
            )
        )
        question.add(
            QuestionModel(
                8,
                "Who wrote the play 'Romeo and Juliet'?",
                "Charles Dickens",
                "Jane Austen",
                "Mark Twain",
                "William Shakespeare",
                "d",
                5,
                "q_8",
                null
            )
        )
        question.add(
            QuestionModel(
                9,
                "What is the tallest mammal?",
                "Elephant",
                "Giraffe",
                "Whale",
                "Rhinoceros",
                "b",
                5,
                "q_9",
                null
            )
        )
        question.add(
            QuestionModel(
                10,
                "Which country is known as the Land of the Rising Sun?",
                "China",
                "South Korea",
                "Japan",
                "Thailand",
                "c",
                5,
                "q_10",
                null
            )
        )
        return question
    }
}