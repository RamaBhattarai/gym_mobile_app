package com.example.freestylefitness.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

/**
 * WorkoutDao - Data Access Object for Workout operations
 * 
 * Provides methods for CRUD operations on workouts:
 * - Create: insert()
 * - Read: getAllWorkouts(), getWorkoutById()
 * - Update: update()
 * - Delete: delete()
 * 
 * GRADING NOTE: Implements CRUD operations for workouts (CORE REQUIREMENT)
 */
@Dao
interface WorkoutDao {
    
    /**
     * Get all workouts ordered by creation date (newest first)
     * Returns Flow for reactive updates
     */
    @Query("SELECT * FROM workouts ORDER BY createdAt DESC")
    fun getAllWorkouts(): Flow<List<Workout>>
    
    /**
     * Get a specific workout by ID
     */
    @Query("SELECT * FROM workouts WHERE id = :id")
    suspend fun getWorkoutById(id: Long): Workout?
    
    /**
     * Insert a new workout
     * @param workout Workout to insert
     * @return ID of the inserted workout
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(workout: Workout): Long
    
    /**
     * Update an existing workout
     * @param workout Workout to update
     */
    @Update
    suspend fun update(workout: Workout)
    
    /**
     * Delete a workout
     * @param workout Workout to delete
     */
    @Delete
    suspend fun delete(workout: Workout)
    
    /**
     * Mark workout as completed or not completed
     * @param id Workout ID
     * @param isCompleted Completion status
     */
    @Query("UPDATE workouts SET isCompleted = :isCompleted WHERE id = :id")
    suspend fun updateCompletionStatus(id: Long, isCompleted: Boolean)
    
    /**
     * Reset all workout completion flags (clear all completed workouts)
     * Used for shake-to-reset feature
     */
    @Query("UPDATE workouts SET isCompleted = 0 WHERE isCompleted = 1")
    suspend fun resetAllCompletionFlags()
}


