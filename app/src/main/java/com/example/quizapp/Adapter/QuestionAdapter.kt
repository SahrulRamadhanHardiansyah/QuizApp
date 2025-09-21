package com.example.quizapp.Adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.AsyncListDiffer
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import com.example.quizapp.R
import com.example.quizapp.databinding.ViewholderQuestionBinding

class QuestionAdapter(
    val returnScore: score
) : RecyclerView.Adapter<QuestionAdapter.Viewholder>() {

    var correctAnswer: String = ""
    var questionScore: Int = 0

    interface score {
        fun amount(number: Int, clickedAnswer: String)
    }

    inner class Viewholder(val binding: ViewholderQuestionBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Viewholder {
        val inflater = LayoutInflater.from(parent.context)
        val binding = ViewholderQuestionBinding.inflate(inflater, parent, false)
        return Viewholder(binding)
    }

    override fun onBindViewHolder(holder: Viewholder, position: Int) {
        val binding = holder.binding
        val answerText = differ.currentList[position]
        binding.answerTxt.text = answerText

        var correctPos = 0
        when (correctAnswer) {
            "a" -> correctPos = 0
            "b" -> correctPos = 1
            "c" -> correctPos = 2
            "d" -> correctPos = 3
        }

        // Reset tampilan ke default untuk menghindari bug recycling
        binding.answerTxt.setBackgroundResource(R.drawable.gray_background)
        binding.answerTxt.setTextColor(ContextCompat.getColor(binding.root.context, R.color.navy_blue))
        binding.answerTxt.setCompoundDrawablesRelativeWithIntrinsicBounds(null, null, null, null)

        // menampilkan jawaban yang sudah dipilih
        if (differ.currentList.size == 5) {
            val clickedAnswer = differ.currentList[4]
            var clickedPos = -1
            when (clickedAnswer) {
                "a" -> clickedPos = 0
                "b" -> clickedPos = 1
                "c" -> clickedPos = 2
                "d" -> clickedPos = 3
            }

            if (correctPos == position) { // Selalu tandai jawaban benar
                binding.answerTxt.setBackgroundResource(R.drawable.green_background)
                binding.answerTxt.setTextColor(ContextCompat.getColor(binding.root.context, R.color.white))
                val drawable = ContextCompat.getDrawable(binding.root.context, R.drawable.tick)
                binding.answerTxt.setCompoundDrawablesRelativeWithIntrinsicBounds(null, null, drawable, null)
            }

            if (clickedPos == position && clickedPos != correctPos) { // Tandai jawaban salah yg diklik
                binding.answerTxt.setBackgroundResource(R.drawable.red_background)
                binding.answerTxt.setTextColor(ContextCompat.getColor(binding.root.context, R.color.white))
                val drawable = ContextCompat.getDrawable(binding.root.context, R.drawable.thieves)
                binding.answerTxt.setCompoundDrawablesRelativeWithIntrinsicBounds(null, null, drawable, null)
            }
        }

        if (position == 4) {
            binding.root.visibility = View.GONE
        }

        holder.itemView.setOnClickListener {
            if (differ.currentList.size == 5) return@setOnClickListener

            var str = ""
            when (position) {
                0 -> str = "a"
                1 -> str = "b"
                2 -> str = "c"
                3 -> str = "d"
            }

            val newList = differ.currentList.toMutableList()
            newList.add(str)
            differ.submitList(newList)

            if (correctPos == position) {
                returnScore.amount(questionScore, str)
            } else {
                returnScore.amount(0, str)
            }
        }
    }

    private val differCallback = object : DiffUtil.ItemCallback<String>() {
        override fun areItemsTheSame(oldItem: String, newItem: String): Boolean {
            return oldItem == newItem
        }
        override fun areContentsTheSame(oldItem: String, newItem: String): Boolean {
            return oldItem == newItem
        }
    }

    val differ = AsyncListDiffer(this, differCallback)
    override fun getItemCount() = differ.currentList.size
}