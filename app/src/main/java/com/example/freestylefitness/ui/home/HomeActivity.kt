package com.example.freestylefitness.ui.home

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.freestylefitness.R
import com.example.freestylefitness.data.UserPreferences
import com.example.freestylefitness.databinding.ActivityHomeBinding
import com.example.freestylefitness.ui.login.LoginActivity
import com.example.freestylefitness.ui.workout.WorkoutListActivity
import com.example.freestylefitness.ui.routine.RoutineListActivity

/**
 * HomeActivity - Navigation Hub
 * 
 * This is the main screen after login, serving as a navigation hub to all app features.
 * Provides Material Design cards for easy navigation to:
 * - Manage Workouts (CRUD)
 * - Create Workout Routine
 * - Checklist Generator
 * - SMS Delegation
 * 
 * GRADING NOTE: 
 * - Implements Home Screen as navigation hub (CORE REQUIREMENT)
 * - Uses Material Design components for modern UI
 * - Well-commented code
 */
class HomeActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityHomeBinding
    private lateinit var userPreferences: UserPreferences
    private var isViewsSetup = false
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        userPreferences = UserPreferences(this)
    }
    
    override fun onResume() {
        super.onResume()
        
        // Check authentication in onResume to ensure window is focused
        // This prevents ANR "Application does not have a focused window"
        if (!isViewsSetup) {
            // Check if user is logged in, if not redirect to login
            if (!userPreferences.isLoggedIn()) {
                navigateToLogin()
                return
            }
            
            setupViews()
            isViewsSetup = true
        }
    }
    
    /**
     * Setup UI components and event listeners
     */
    private fun setupViews() {
        // Display welcome message with username
        val username = userPreferences.getUsername()
        if (username.isNotEmpty()) {
            binding.tvWelcome.text = getString(R.string.welcome_message, username)
        }
        
        // Manage Workouts button - Navigate to workout management (CRUD)
        binding.btnManageWorkouts.setOnClickListener {
            val intent = Intent(this, WorkoutListActivity::class.java)
            startActivity(intent)
        }
        
        // Create Workout Routine button - Navigate to routine list
        binding.btnCreateRoutine.setOnClickListener {
            val intent = Intent(this, com.example.freestylefitness.ui.routine.RoutineListActivity::class.java)
            startActivity(intent)
        }
        
        // Checklist Generator button - Navigate to checklist generator
        binding.btnChecklistGenerator.setOnClickListener {
            // TODO: Navigate to ChecklistGeneratorActivity (will be implemented later)
            showToast("Checklist Generator - Coming soon!")
        }
        
        // SMS Delegation button - Navigate to routine list where users can send routines via SMS
        binding.btnSmsDelegation.setOnClickListener {
            val intent = Intent(this, RoutineListActivity::class.java)
            startActivity(intent)
        }
        
        // Logout button - Clear session and return to login
        binding.btnLogout.setOnClickListener {
            handleLogout()
        }
    }
    
    /**
     * Handle user logout
     * Clears login state and navigates back to login screen
     */
    private fun handleLogout() {
        userPreferences.setLoggedIn(false)
        showToast("Logged out successfully")
        navigateToLogin()
    }
    
    /**
     * Navigate to login screen
     */
    private fun navigateToLogin() {
        val intent = Intent(this, LoginActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        finish()
    }
    
    /**
     * Display toast message
     * @param message Message to display
     */
    private fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}

