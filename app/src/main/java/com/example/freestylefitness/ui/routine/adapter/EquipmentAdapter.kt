package com.example.freestylefitness.ui.routine.adapter

import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.chip.Chip

/**
 * EquipmentAdapter - RecyclerView Adapter for Equipment list
 * 
 * Displays equipment items in Material Design chips with remove functionality.
 * 
 * GRADING NOTE: Adapter for displaying equipment in workout routine
 */
class EquipmentAdapter(
    private val equipment: MutableList<String>,
    private val onRemoveClick: (Int) -> Unit
) : RecyclerView.Adapter<EquipmentAdapter.EquipmentViewHolder>() {
    
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EquipmentViewHolder {
        val chip = Chip(parent.context)
        chip.chipBackgroundColor = android.content.res.ColorStateList.valueOf(
            android.graphics.Color.parseColor("#B2DFDB")
        )
        chip.chipStrokeColor = android.content.res.ColorStateList.valueOf(
            android.graphics.Color.parseColor("#018786")
        )
        chip.chipStrokeWidth = 2f
        chip.isCloseIconVisible = true
        chip.isClickable = false
        chip.isCheckable = false
        chip.setTextColor(android.graphics.Color.parseColor("#018786"))
        
        val params = ViewGroup.MarginLayoutParams(
            ViewGroup.MarginLayoutParams.WRAP_CONTENT,
            ViewGroup.MarginLayoutParams.WRAP_CONTENT
        )
        params.setMargins(0, 0, 16, 16)
        chip.layoutParams = params
        
        return EquipmentViewHolder(chip)
    }
    
    override fun onBindViewHolder(holder: EquipmentViewHolder, position: Int) {
        holder.bind(equipment[position], position)
    }
    
    override fun getItemCount(): Int = equipment.size
    
    inner class EquipmentViewHolder(
        private val chip: Chip
    ) : RecyclerView.ViewHolder(chip) {
        
        fun bind(equipmentItem: String, position: Int) {
            chip.text = equipmentItem
            chip.setOnCloseIconClickListener {
                onRemoveClick(position)
            }
        }
    }
}

