package com.aksharadeepa.tutor.ui.subjects

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup

import androidx.recyclerview.widget.RecyclerView

import com.aksharadeepa.tutor.databinding.ItemConceptBinding
import com.aksharadeepa.tutor.model.Concept

class ConceptAdapter(
    private val conceptList:
    List<Concept>
) : RecyclerView.Adapter<ConceptAdapter.ConceptViewHolder>() {

    inner class ConceptViewHolder(
        val binding: ItemConceptBinding
    ) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ConceptViewHolder {

        val binding =
            ItemConceptBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )

        return ConceptViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: ConceptViewHolder,
        position: Int
    ) {

        val concept =
            conceptList[position]

        holder.binding.conceptTitleText.text =
            concept.title

        holder.binding.conceptExplanationText.text =
            concept.explanation

        holder.itemView.setOnClickListener {

            val intent =
                Intent(
                    holder.itemView.context,
                    ConceptDetailActivity::class.java
                )

            intent.putExtra(
                "concept_name",
                concept.title
            )

            holder.itemView.context.startActivity(
                intent
            )
        }
    }

    override fun getItemCount(): Int {

        return conceptList.size
    }
}