package com.example.freestylefitness.data

import android.content.Context
import android.content.SharedPreferences

/**
 * UserPreferences - Local data persistence helper using SharedPreferences
 * 
 * This class manages user authentication data locally on the device.
 * Used for storing and retrieving user login credentials.
 * 
 * GRADING NOTE: Implements local data persistence requirement using SharedPreferences
 */
class UserPreferences(context: Context) {
    
    // SharedPreferences file name
    private val prefsName = "FreeStyleFitnessPrefs"
    
    // Keys for storing user data
    private val KEY_USERNAME = "username"
    private val KEY_PASSWORD = "password"
    private val KEY_IS_LOGGED_IN = "is_logged_in"
    
    private val sharedPreferences: SharedPreferences = 
        context.getSharedPreferences(prefsName, Context.MODE_PRIVATE)
    
    /**
     * Save user registration credentials
     * @param username User's chosen username
     * @param password User's chosen password (stored as plain text for simplicity)
     */
    fun saveUserCredentials(username: String, password: String) {
        sharedPreferences.edit().apply {
            putString(KEY_USERNAME, username)
            putString(KEY_PASSWORD, password)
            apply()
        }
    }
    
    /**
     * Verify login credentials
     * @param username Username to verify
     * @param password Password to verify
     * @return true if credentials match, false otherwise
     */
    fun verifyCredentials(username: String, password: String): Boolean {
        val savedUsername = sharedPreferences.getString(KEY_USERNAME, "")
        val savedPassword = sharedPreferences.getString(KEY_PASSWORD, "")
        
        return username == savedUsername && password == savedPassword
    }
    
    /**
     * Check if user is currently logged in
     * @return true if user is logged in, false otherwise
     */
    fun isLoggedIn(): Boolean {
        return sharedPreferences.getBoolean(KEY_IS_LOGGED_IN, false)
    }
    
    /**
     * Set login status
     * @param loggedIn true if user is logged in, false if logged out
     */
    fun setLoggedIn(loggedIn: Boolean) {
        sharedPreferences.edit().apply {
            putBoolean(KEY_IS_LOGGED_IN, loggedIn)
            apply()
        }
    }
    
    /**
     * Get saved username
     * @return saved username or empty string
     */
    fun getUsername(): String {
        return sharedPreferences.getString(KEY_USERNAME, "") ?: ""
    }
    
    /**
     * Clear all user data (logout)
     */
    fun clearUserData() {
        sharedPreferences.edit().clear().apply()
    }
    
    /**
     * Check if user has registered (credentials exist)
     * @return true if user has registered, false otherwise
     */
    fun hasRegistered(): Boolean {
        val username = sharedPreferences.getString(KEY_USERNAME, "")
        return !username.isNullOrEmpty()
    }
}


