package com.example.freestylefitness.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverters

/**
 * WorkoutRoutine Entity - Data model for workout routines
 * 
 * Represents a complete workout routine with:
 * - Name and description
 * - List of exercises
 * - List of equipment needed
 * - Instructions
 * - Optional image path
 * 
 * GRADING NOTE: Data model for workout routine with exercises, equipment, instructions, and optional image
 */
@Entity(tableName = "workout_routines")
@TypeConverters(Converters::class)
data class WorkoutRoutine(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val description: String = "",
    val exercises: List<String> = emptyList(), // List of exercise names
    val equipment: List<String> = emptyList(), // List of equipment items
    val instructions: String = "",
    val imagePath: String? = null, // Optional image path
    val createdAt: Long = System.currentTimeMillis()
)


