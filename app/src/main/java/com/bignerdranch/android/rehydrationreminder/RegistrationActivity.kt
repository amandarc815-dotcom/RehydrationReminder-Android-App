// Write by Amanda C
package com.bignerdranch.android.rehydrationreminder

//import the necessary libraries
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch


//create a new class called RegistrationActivity that extends AppCompatActivity
class RegistrationActivity : AppCompatActivity() {
    private lateinit var userDao: UserDao //declare a private variable userDao of type UserDao

    //Creat a new activity and override the onCreate method
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState) //Creat a superclass constructor for the activity
        setContentView(R.layout.activity_registration) //Set the layout for the registration activity to be displayed

        // Initialize the database
        val db = AppDatabase.getDatabase(this)
        userDao = db.userDao()

        // Initialize UI elements
        val usernameField = findViewById<EditText>(R.id.creat_username)
        val passwordField = findViewById<EditText>(R.id.creat_password)
        val loginButton = findViewById<Button>(R.id.registerButton)

        //Set a click listener, so that when the user clicks the register button, the users can login.
        loginButton.setOnClickListener {
            val username = usernameField.text.toString()
            val password = passwordField.text.toString()

            // Validate input fields
            lifecycleScope.launch {
                val newUser = User(username = username, password = password, gender = "gender", age = 0) // Create a new user with the entered details
                userDao.insertUser(newUser) // Insert the new user into the database

                // Display a success toast messages
                Toast.makeText(
                    this@RegistrationActivity,
                    "Account Created Successfully",
                    Toast.LENGTH_SHORT
                ).show()
                finish() // Close the registration activity
            }
        }
    }
}





