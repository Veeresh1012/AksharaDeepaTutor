package com.aksharadeepa.tutor.ui.subjects

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.aksharadeepa.tutor.databinding.ItemSubjectBinding
import com.aksharadeepa.tutor.model.Subject
import com.aksharadeepa.tutor.ui.progress.ProgressManager

class SubjectAdapter(
    private val subjectList: List<Subject>
) : RecyclerView.Adapter<SubjectAdapter.SubjectViewHolder>() {

    private var listener:
            ((Subject) -> Unit)? = null

    inner class SubjectViewHolder(
        val binding: ItemSubjectBinding
    ) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): SubjectViewHolder {

        val binding =
            ItemSubjectBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )

        return SubjectViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: SubjectViewHolder,
        position: Int
    ) {

        val subject =
            subjectList[position]

        holder.binding.subjectNameText.text =
            subject.name

        val progressManager =
            ProgressManager(holder.itemView.context)

        when (subject.name) {

            "Science" -> {

                holder.binding.progressText.text =
                    "80% Completed"

                holder.binding.subjectProgressBar.progress =
                    80
            }

            "Mathematics" -> {

                holder.binding.progressText.text =
                    "45% Completed"

                holder.binding.subjectProgressBar.progress =
                    45
            }

            else -> {

                holder.binding.progressText.text =
                    "60% Completed"

                holder.binding.subjectProgressBar.progress =
                    60
            }
        }

        holder.binding.weakAreaText.text =
            "Weak Area: ${
                progressManager.getWeakTopic(
                    subject.name
                )
            }"

        holder.itemView.setOnClickListener {

            listener?.invoke(subject)
        }
    }

    override fun getItemCount(): Int {

        return subjectList.size
    }

    fun setOnItemClickListener(
        listener: (Subject) -> Unit
    ) {

        this.listener = listener
    }
}