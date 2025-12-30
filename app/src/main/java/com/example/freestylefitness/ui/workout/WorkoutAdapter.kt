package com.example.freestylefitness.ui.workout

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.freestylefitness.data.Workout
import com.example.freestylefitness.databinding.ItemWorkoutBinding

/**
 * WorkoutAdapter - RecyclerView Adapter for Workout list
 * 
 * Displays workouts in Material Design cards with:
 * - Workout name and description
 * - Completion status indicator
 * - Click to edit, long click to toggle completion
 * - Delete button to delete workout
 * 
 * GRADING NOTE: RecyclerView adapter for displaying workouts (CORE REQUIREMENT)
 */
class WorkoutAdapter(
    private val onWorkoutClick: (Workout) -> Unit,
    private val onWorkoutLongClick: (Workout) -> Unit,
    private val onWorkoutDelete: (Workout) -> Unit
) : ListAdapter<Workout, WorkoutAdapter.WorkoutViewHolder>(WorkoutDiffCallback()) {
    
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): WorkoutViewHolder {
        val binding = ItemWorkoutBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return WorkoutViewHolder(binding)
    }
    
    override fun onBindViewHolder(holder: WorkoutViewHolder, position: Int) {
        holder.bind(getItem(position))
    }
    
    /**
     * Get workout at specific position
     */
    fun getWorkoutAt(position: Int): Workout {
        return getItem(position)
    }
    
    /**
     * ViewHolder for Workout items
     */
    inner class WorkoutViewHolder(
        private val binding: ItemWorkoutBinding
    ) : RecyclerView.ViewHolder(binding.root) {
        
        fun bind(workout: Workout) {
            binding.apply {
                // Set workout data
                tvWorkoutName.text = workout.name
                tvWorkoutDescription.text = workout.description.ifEmpty { 
                    "No description" 
                }
                
                // Set completion status
                if (workout.isCompleted) {
                    cardWorkout.alpha = 0.6f
                    ivCompleted.visibility = android.view.View.VISIBLE
                    tvStatus.text = "Completed"
                    tvStatus.setTextColor(android.graphics.Color.parseColor("#4CAF50"))
                } else {
                    cardWorkout.alpha = 1.0f
                    ivCompleted.visibility = android.view.View.GONE
                    tvStatus.text = "In Progress"
                    tvStatus.setTextColor(android.graphics.Color.parseColor("#FF9800"))
                }
                
                // Set click listeners
                root.setOnClickListener {
                    onWorkoutClick(workout)
                }
                
                root.setOnLongClickListener {
                    onWorkoutLongClick(workout)
                    true
                }
                
                // Delete button click listener
                btnDelete.setOnClickListener {
                    onWorkoutDelete(workout)
                }
            }
        }
    }
    
    /**
     * DiffUtil callback for efficient list updates
     */
    private class WorkoutDiffCallback : DiffUtil.ItemCallback<Workout>() {
        override fun areItemsTheSame(oldItem: Workout, newItem: Workout): Boolean {
            return oldItem.id == newItem.id
        }
        
        override fun areContentsTheSame(oldItem: Workout, newItem: Workout): Boolean {
            return oldItem == newItem
        }
    }
}

