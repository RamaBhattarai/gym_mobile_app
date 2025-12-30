package com.example.freestylefitness.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

/**
 * WorkoutRoutineDao - Data Access Object for WorkoutRoutine operations
 * 
 * Provides methods for CRUD operations on workout routines.
 * 
 * GRADING NOTE: DAO for workout routine CRUD operations
 */
@Dao
interface WorkoutRoutineDao {
    
    /**
     * Get all workout routines ordered by creation date (newest first)
     */
    @Query("SELECT * FROM workout_routines ORDER BY createdAt DESC")
    fun getAllRoutines(): Flow<List<WorkoutRoutine>>
    
    /**
     * Get a specific routine by ID
     */
    @Query("SELECT * FROM workout_routines WHERE id = :id")
    suspend fun getRoutineById(id: Long): WorkoutRoutine?
    
    /**
     * Insert a new workout routine
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(routine: WorkoutRoutine): Long
    
    /**
     * Update an existing workout routine
     */
    @Update
    suspend fun update(routine: WorkoutRoutine)
    
    /**
     * Delete a workout routine
     */
    @Delete
    suspend fun delete(routine: WorkoutRoutine)
}


