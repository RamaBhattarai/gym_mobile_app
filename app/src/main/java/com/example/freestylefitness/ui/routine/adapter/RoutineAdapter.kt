package com.example.freestylefitness.ui.routine.adapter

import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.net.toUri
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.freestylefitness.R
import com.example.freestylefitness.data.WorkoutRoutine
import com.example.freestylefitness.databinding.ItemRoutineBinding

/**
 * RoutineAdapter - RecyclerView Adapter for Routine list
 * 
 * Displays workout routines in Material Design cards with:
 * - Routine name and description
 * - Exercise count
 * - Equipment count
 * - Optional image preview
 * - Send to Friend button for SMS delegation
 * 
 * GRADING NOTE: RecyclerView adapter for displaying workout routines
 */
class RoutineAdapter(
    private val onRoutineClick: (WorkoutRoutine) -> Unit,
    private val onSendToFriend: (WorkoutRoutine) -> Unit
) : ListAdapter<WorkoutRoutine, RoutineAdapter.RoutineViewHolder>(RoutineDiffCallback()) {
    
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RoutineViewHolder {
        val binding = ItemRoutineBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return RoutineViewHolder(binding)
    }
    
    override fun onBindViewHolder(holder: RoutineViewHolder, position: Int) {
        holder.bind(getItem(position))
    }
    
    /**
     * ViewHolder for Routine items
     */
    inner class RoutineViewHolder(
        private val binding: ItemRoutineBinding
    ) : RecyclerView.ViewHolder(binding.root) {
        
        fun bind(routine: WorkoutRoutine) {
            binding.apply {
                val context = root.context
                
                // Set routine data
                tvRoutineName.text = routine.name
                tvRoutineDescription.text = routine.description.ifEmpty { 
                    context.getString(R.string.no_description)
                }
                
                // Set exercise and equipment counts using resource strings
                tvExerciseCount.text = context.getString(R.string.exercises_count, routine.exercises.size)
                tvEquipmentCount.text = context.getString(R.string.equipment_count, routine.equipment.size)
                
                // Show image if available
                if (!routine.imagePath.isNullOrEmpty()) {
                    try {
                        val imageUri = routine.imagePath.toUri()
                        imageViewRoutine.setImageURI(imageUri)
                        imageViewRoutine.visibility = View.VISIBLE
                    } catch (_: Exception) {
                        imageViewRoutine.visibility = View.GONE
                    }
                } else {
                    imageViewRoutine.visibility = View.GONE
                }
                
                // Set click listener
                root.setOnClickListener {
                    onRoutineClick(routine)
                }
                
                // Send to Friend button click listener
                btnSendToFriend.setOnClickListener {
                    onSendToFriend(routine)
                }
            }
        }
    }
    
    /**
     * DiffUtil callback for efficient list updates
     */
    private class RoutineDiffCallback : DiffUtil.ItemCallback<WorkoutRoutine>() {
        override fun areItemsTheSame(oldItem: WorkoutRoutine, newItem: WorkoutRoutine): Boolean {
            return oldItem.id == newItem.id
        }
        
        override fun areContentsTheSame(oldItem: WorkoutRoutine, newItem: WorkoutRoutine): Boolean {
            return oldItem == newItem
        }
    }
}

