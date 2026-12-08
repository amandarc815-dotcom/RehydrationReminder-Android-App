// Write by Amanda C

package com.bignerdranch.android.rehydrationreminder
//import the necessary libraries
import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() { //create a new class called MainActivity that extends AppCompatActivity
    private lateinit var userDao: UserDao //declare a private variable userDao of type UserDao

    @SuppressLint("MissingInflatedId") // Suppress the warning for missing ID
    override fun onCreate(savedInstanceState: Bundle?) { //Creat a new activity and override the onCreate method
        super.onCreate(savedInstanceState) //Creat a superclass constructor for the activity
        setContentView(R.layout.activity_main) //Set the layout for the activity

        val db = AppDatabase.getDatabase(this)  // Initialize the database
        userDao = db.userDao() // Initialize the userDao

        // Initialize UI elements
        val usernameField = findViewById<EditText>(R.id.username)
        val passwordField = findViewById<EditText>(R.id.password)

        val createAccount = findViewById<TextView>(R.id.createAccount)

        val genderRadioGroup = findViewById<RadioGroup>(R.id.genderRadioGroup)
        val ageSpinner = findViewById<Spinner>(R.id.ageSpinner)

        val loginButton = findViewById<Button>(R.id.loginButton)

        val emptyAdapter = ArrayAdapter<String>(this, android.R.layout.simple_spinner_item, arrayOf()) // Create an empty adapter for the age spinner
        ageSpinner.adapter = emptyAdapter // Set the empty adapter to the age spinner

        genderRadioGroup.setOnCheckedChangeListener { _, checkedId -> // Set a listener for the gender radio group
            val allAges = resources.getStringArray(R.array.ages_arrays).toMutableList() // Get the age groups from the string array

            val filteredAges = when (checkedId) { //Filter the age groups based on the selected gender by user
                R.id.maleRadioButton -> allAges.filter { it != "Pregnancy and Breastfeeding" } //If select male all ages except Pregnancy and breastfeeding
                else -> allAges //else all ags are show in the spinner
            }
            val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, filteredAges)
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item) // Set the dropdown view for the adapter
            ageSpinner.adapter = adapter // Set the adapter to the age spinner
        }

        // Set click listener for login button
        loginButton.setOnClickListener {
            val username = usernameField.text.toString()
            val password = passwordField.text.toString()

            // Validate input fields make sure the fields are not empty
            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(this@MainActivity,"The fields cannot be empty.", Toast.LENGTH_SHORT)
                    .show()
                return@setOnClickListener // Exit the function if any field is empty
            }

            // Check if the user exists in the database
            lifecycleScope.launch {
                val user = userDao.getUser(username, password) // Get the user from the database
                runOnUiThread { // Run the code on the main thread
                    if (user == null) {
                        Toast.makeText(this@MainActivity, "Wrong username or password, please try again!", Toast.LENGTH_SHORT).show()
                        return@runOnUiThread // Exit the function if the user does not exist in the database
                    }

                    //Check if a gender is selected
                    val selectedGenderId = genderRadioGroup.checkedRadioButtonId
                    if (selectedGenderId == -1) {
                        Toast.makeText(this@MainActivity, "Please select a gender", Toast.LENGTH_SHORT).show()
                        return@runOnUiThread
                    }

                    // Get the selected gender and age from the UI
                    val selectedGender = findViewById<RadioButton>(selectedGenderId).text.toString()
                    val selectedAge = ageSpinner.selectedItem.toString()

                    Toast.makeText(
                        this@MainActivity,
                        "You have logged in Successfully!",
                        Toast.LENGTH_SHORT
                    ).show()

                    // Open MessageActivity based on the selected gender and age
                    val intent = Intent(this@MainActivity, MessagesActivity::class.java).apply {
                        putExtra("gender", selectedGender)
                        putExtra("age", selectedAge)
                    }
                    startActivity(intent) // Open MessageActivity
                }
            }
        }
        //Set a click listener for the createAccount TextView
        createAccount.setOnClickListener {
            val intent = Intent(this, RegistrationActivity::class.java)
            startActivity(intent)
        }
    }
}


