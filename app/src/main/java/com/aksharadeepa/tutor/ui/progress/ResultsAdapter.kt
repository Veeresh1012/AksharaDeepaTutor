package com.aksharadeepa.tutor.ui.progress

import android.view.LayoutInflater
import android.view.ViewGroup

import androidx.recyclerview.widget.RecyclerView

import com.aksharadeepa.tutor.databinding.ItemResultBinding
import com.aksharadeepa.tutor.model.QuizResult

class ResultsAdapter(
    private val resultList:
    List<QuizResult>
) : RecyclerView.Adapter<ResultsAdapter.ResultViewHolder>() {

    inner class ResultViewHolder(
        val binding: ItemResultBinding
    ) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ResultViewHolder {

        val binding =
            ItemResultBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )

        return ResultViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: ResultViewHolder,
        position: Int
    ) {

        val result = resultList[position]

        holder.binding.chapterNameText.text =
            result.chapterName

        holder.binding.scoreText.text =
            "Score: ${result.score}/${result.total}"
    }

    override fun getItemCount(): Int {

        return resultList.size
    }
}