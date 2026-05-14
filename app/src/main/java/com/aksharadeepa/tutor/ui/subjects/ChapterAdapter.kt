package com.aksharadeepa.tutor.ui.subjects

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.aksharadeepa.tutor.databinding.ItemChapterBinding
import com.aksharadeepa.tutor.model.Chapter
import com.aksharadeepa.tutor.ui.progress.ProgressManager

class ChapterAdapter(

    private val chapterList: List<Chapter>

) : RecyclerView.Adapter<ChapterAdapter.ChapterViewHolder>() {

    private var listener:
            ((Chapter) -> Unit)? = null

    fun setOnItemClickListener(
        listener: (Chapter) -> Unit
    ) {
        this.listener = listener
    }

    inner class ChapterViewHolder(
        val binding: ItemChapterBinding
    ) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ChapterViewHolder {

        val binding =
            ItemChapterBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )

        return ChapterViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: ChapterViewHolder,
        position: Int
    ) {

        val chapter =
            chapterList[position]

        holder.binding.chapterTitleText.text =
            chapter.title

        holder.binding.chapterDescriptionText.text =
            chapter.description

        holder.binding.questionCountText.text =
            "${chapter.questionCount} Practice Questions"

        val progressManager =
            ProgressManager(holder.itemView.context)

        val score =
            progressManager.getQuizScore(
                chapter.title
            )

        if (score > 0) {

            holder.binding.completionText.text =
                "✓ Completed • Score: $score/10"

            holder.binding.completionText.setTextColor(
                Color.parseColor("#2E7D32")
            )

            holder.binding.root.setCardBackgroundColor(
                Color.parseColor("#E8F5E9")
            )

        } else {

            holder.binding.completionText.text =
                "Not Attempted"

            holder.binding.completionText.setTextColor(
                Color.parseColor("#D32F2F")
            )

            holder.binding.root.setCardBackgroundColor(
                Color.parseColor("#FFFFFF")
            )
        }

        holder.binding.startQuizButton.setOnClickListener {

            listener?.invoke(chapter)
        }
    }

    override fun getItemCount(): Int {

        return chapterList.size
    }
}