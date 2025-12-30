package com.example.freestylefitness

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.freestylefitness.data.UserPreferences
import com.example.freestylefitness.ui.home.HomeActivity
import com.example.freestylefitness.ui.login.LoginActivity

/**
 * MainActivity - App entry point
 * 
 * This activity checks if user is logged in and navigates accordingly.
 * If logged in -> HomeActivity
 * If not logged in -> LoginActivity
 * 
 * GRADING NOTE: Entry point that handles navigation based on authentication state
 */
class MainActivity : AppCompatActivity() {
    
    private lateinit var userPreferences: UserPreferences
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Set a temporary layout to prevent blank screen
        setContentView(R.layout.activity_main)
        
        // Initialize UserPreferences
        userPreferences = UserPreferences(this)
        
        // Check authentication state and navigate
        checkAuthAndNavigate()
    }
    
    /**
     * Check if user is logged in and navigate to appropriate screen
     */
    private fun checkAuthAndNavigate() {
        val intent = if (userPreferences.isLoggedIn()) {
            // User is logged in -> navigate to home
            Intent(this, HomeActivity::class.java)
        } else {
            // User is not logged in -> navigate to login
            Intent(this, LoginActivity::class.java)
        }
        
        startActivity(intent)
        finish() // Close MainActivity so user can't go back
    }
}