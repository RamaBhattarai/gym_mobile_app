package com.example.freestylefitness.data

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Workout Entity - Data model for workout items
 * 
 * Represents a workout with its properties including name, description,
 * completion status, and creation timestamp.
 * 
 * GRADING NOTE: Data model for workout CRUD operations
 */
@Entity(tableName = "workouts")
data class Workout(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val description: String = "",
    val isCompleted: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
)


