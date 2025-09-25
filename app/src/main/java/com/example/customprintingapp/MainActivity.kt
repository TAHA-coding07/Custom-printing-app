package com.example.customprintingapp

import android.content.Context
import android.os.Bundle
import android.view.MenuItem
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import com.google.android.material.navigation.NavigationView
import androidx.navigation.findNavController
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.navigateUp
import androidx.navigation.ui.setupActionBarWithNavController
import androidx.navigation.ui.setupWithNavController
import androidx.drawerlayout.widget.DrawerLayout
import androidx.appcompat.app.AppCompatActivity
import com.example.customprintingapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var appBarConfiguration: AppBarConfiguration
    private lateinit var binding: ActivityMainBinding
    private lateinit var userNameTextView: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.appBarMain.toolbar)

        val drawerLayout: DrawerLayout = binding.drawerLayout
        val navView: NavigationView = binding.navView
        val navController = findNavController(R.id.nav_host_fragment_content_main)

        appBarConfiguration = AppBarConfiguration(
            setOf(
                R.id.nav_home, R.id.nav_products, R.id.nav_about_us
            ), drawerLayout
        )
        setupActionBarWithNavController(navController, appBarConfiguration)
        navView.setupWithNavController(navController)

        // ** SHRAREDPREFERENCES CODE ADDED BELOW **

        // Find the TextView in the navigation header to display the user's name
        // You'll need to make sure your nav_header_main.xml file has a TextView with this ID.
        userNameTextView = navView.getHeaderView(0).findViewById(R.id.user_name_text)

        // Set up a listener for the "Set User Name" menu item
        navView.setNavigationItemSelectedListener { item ->
            if (item.itemId == R.id.nav_set_name) {
                showSetNameDialog()
                true
            } else {
                // Let the Navigation Component handle all other clicks
                navController.navigate(item.itemId)
                binding.drawerLayout.closeDrawers()
                true
            }
        }

        // Load and display the user's name when the activity is created
        loadUserName()
    }

    override fun onSupportNavigateUp(): Boolean {
        val navController = findNavController(R.id.nav_host_fragment_content_main)
        return navController.navigateUp(appBarConfiguration) || super.onSupportNavigateUp()
    }

    /**
     * Shows an AlertDialog to get a new user name from the user.
     */
    private fun showSetNameDialog() {
        val input = EditText(this).apply {
            hint = "Enter your name"
        }
        AlertDialog.Builder(this)
            .setTitle("Set User Name")
            .setView(input)
            .setPositiveButton("Save") { _, _ ->
                val name = input.text.toString()
                if (name.isNotEmpty()) {
                    saveUserName(name)
                } else {
                    Toast.makeText(this, "Name cannot be empty.", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    /**
     * Saves the user's name to SharedPreferences.
     */
    private fun saveUserName(name: String) {
        // Get a SharedPreferences instance
        val sharedPreferences = getSharedPreferences("AppPrefs", Context.MODE_PRIVATE)
        // Get an editor to write data
        with(sharedPreferences.edit()) {
            putString("USER_NAME", name)
            apply() // Use apply() for asynchronous saving
        }
        userNameTextView.text = name
        Toast.makeText(this, "Name saved successfully!", Toast.LENGTH_SHORT).show()
    }

    /**
     * Loads the user's name from SharedPreferences.
     */
    private fun loadUserName() {
        // Get a SharedPreferences instance
        val sharedPreferences = getSharedPreferences("AppPrefs", Context.MODE_PRIVATE)
        // Retrieve the name, providing a default value if not found
        val name = sharedPreferences.getString("USER_NAME", "Guest")
        userNameTextView.text = name
    }
}