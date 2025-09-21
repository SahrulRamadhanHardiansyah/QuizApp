package com.example.quizapp.Activity

import android.content.Intent
import android.os.Bundle
import android.view.Window
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.bitmap.RoundedCorners
import com.bumptech.glide.request.RequestOptions
import com.example.quizapp.Adapter.QuestionAdapter
import com.example.quizapp.Domain.QuestionModel
import com.example.quizapp.R
import com.example.quizapp.databinding.ActivityQuestionBinding

class QuestionActivity : AppCompatActivity(), QuestionAdapter.score {
    private lateinit var binding: ActivityQuestionBinding
    var position: Int = 0
    var receivedList: MutableList<QuestionModel> = mutableListOf()
    var allScore = 0

    private val questionAdapter by lazy {
        QuestionAdapter(this)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityQuestionBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // status bar fit
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { view, windowInsets ->
            val insets = windowInsets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(insets.left, insets.top, insets.right, insets.bottom)
            WindowInsetsCompat.CONSUMED
        }

        val window: Window = this@QuestionActivity.window
        window.statusBarColor = ContextCompat.getColor(this@QuestionActivity, R.color.gray)

        receivedList = intent.getParcelableArrayListExtra<QuestionModel>("list")!!.toMutableList()

        binding.questionList.apply {
            layoutManager = LinearLayoutManager(this@QuestionActivity)
            adapter = questionAdapter
        }

        binding.apply {
            backBtn.setOnClickListener { finish() }

            updateQuestionUI()

            rightArrow.setOnClickListener {
                if (progressBar.progress == 10) {
                    val intent = Intent(this@QuestionActivity, ScoreActivity::class.java)
                    intent.putExtra("Score", allScore)
                    startActivity(intent)
                    finish()
                    return@setOnClickListener
                }
                position++
                updateQuestionUI()
            }

            leftArrow.setOnClickListener {
                if (progressBar.progress == 1) {
                    return@setOnClickListener
                }
                position--
                updateQuestionUI()
            }
        }
    }

    private fun updateQuestionUI() {
        val currentQuestion = receivedList[position]
        binding.apply {
            progressBar.progress = position + 1
            questionNumberTxt.text = "Question ${position + 1}/10"
            questionTxt.text = currentQuestion.question

            val drawableResourceId: Int = root.resources.getIdentifier(
                currentQuestion.picPath, "drawable", root.context.packageName
            )

            Glide.with(this@QuestionActivity)
                .load(drawableResourceId)
                .centerCrop()
                .apply(RequestOptions.bitmapTransform(RoundedCorners(60)))
                .into(pic)

            loadAnswer()
        }
    }


    private fun loadAnswer() {
        val currentQuestion = receivedList[position]
        val users: MutableList<String> = mutableListOf()
        users.add(currentQuestion.answer1.toString())
        users.add(currentQuestion.answer2.toString())
        users.add(currentQuestion.answer3.toString())
        users.add(currentQuestion.answer4.toString())

        if (currentQuestion.clickedAnswer != null) {
            users.add(currentQuestion.clickedAnswer.toString())
        }

        // Update data di adapter yang sudah ada
        questionAdapter.correctAnswer = currentQuestion.correctAnswer.toString()
        questionAdapter.questionScore = currentQuestion.score
        questionAdapter.differ.submitList(users)
    }

    override fun amount(number: Int, clickedAnswer: String) {
        allScore += number
        receivedList[position].clickedAnswer = clickedAnswer
    }
}