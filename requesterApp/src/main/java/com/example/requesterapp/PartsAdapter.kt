package com.example.requesterapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.common.model.Part

class PartsAdapter(
    private val parts: List<Part>
) : RecyclerView.Adapter<PartsAdapter.PartViewHolder>() {

    private val selectedPartIds = mutableSetOf<Int>()

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PartViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_part, parent, false)
        return PartViewHolder(view)
    }

    override fun onBindViewHolder(holder: PartViewHolder, position: Int) {
        holder.bind(parts[position])
    }

    override fun getItemCount(): Int = parts.size

    fun getSelectedParts(): List<Part> {
        return parts.filter { selectedPartIds.contains(it.id) }
    }

    fun clearSelection() {
        selectedPartIds.clear()
        notifyDataSetChanged()
    }

    inner class PartViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val nameTextView: TextView = itemView.findViewById(R.id.partNameTextView)
        private val detailsTextView: TextView = itemView.findViewById(R.id.partDetailsTextView)
        private val checkBox: CheckBox = itemView.findViewById(R.id.partCheckBox)

        fun bind(part: Part) {
            nameTextView.text = part.name
            detailsTextView.text = "${part.catalogNumber} | Stock: ${part.quantityInStock}"
            checkBox.setOnCheckedChangeListener(null)
            checkBox.isChecked = selectedPartIds.contains(part.id)
            checkBox.setOnCheckedChangeListener { _, isChecked ->
                if (isChecked) {
                    selectedPartIds.add(part.id)
                } else {
                    selectedPartIds.remove(part.id)
                }
            }
            itemView.setOnClickListener {
                checkBox.isChecked = !checkBox.isChecked
            }
        }
    }
}
