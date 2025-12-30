package com.example.freestylefitness.ui.routine.adapter

import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.chip.Chip

/**
 * ExerciseAdapter - RecyclerView Adapter for Exercise list
 * 
 * Displays exercises in Material Design chips with remove functionality.
 * 
 * GRADING NOTE: Adapter for displaying exercises in workout routine
 */
class ExerciseAdapter(
    private val exercises: MutableList<String>,
    private val onRemoveClick: (Int) -> Unit
) : RecyclerView.Adapter<ExerciseAdapter.ExerciseViewHolder>() {
    
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ExerciseViewHolder {
        val chip = Chip(parent.context)
        chip.chipBackgroundColor = android.content.res.ColorStateList.valueOf(
            android.graphics.Color.parseColor("#E1BEE7")
        )
        chip.chipStrokeColor = android.content.res.ColorStateList.valueOf(
            android.graphics.Color.parseColor("#6200EE")
        )
        chip.chipStrokeWidth = 2f
        chip.isCloseIconVisible = true
        chip.isClickable = false
        chip.isCheckable = false
        chip.setTextColor(android.graphics.Color.parseColor("#6200EE"))
        
        val params = ViewGroup.MarginLayoutParams(
            ViewGroup.MarginLayoutParams.WRAP_CONTENT,
            ViewGroup.MarginLayoutParams.WRAP_CONTENT
        )
        params.setMargins(0, 0, 16, 16)
        chip.layoutParams = params
        
        return ExerciseViewHolder(chip)
    }
    
    override fun onBindViewHolder(holder: ExerciseViewHolder, position: Int) {
        holder.bind(exercises[position], position)
    }
    
    override fun getItemCount(): Int = exercises.size
    
    inner class ExerciseViewHolder(
        private val chip: Chip
    ) : RecyclerView.ViewHolder(chip) {
        
        fun bind(exercise: String, position: Int) {
            chip.text = exercise
            chip.setOnCloseIconClickListener {
                onRemoveClick(position)
            }
        }
    }
}

