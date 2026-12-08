// Write by Amanda C

package com.bignerdranch.android.rehydrationreminder

//import the necessary libraries
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity


//create a new class called MessagesActivity that extends AppCompatActivity
class MessagesActivity : AppCompatActivity() {

    //Creat a new activity and override the onCreate method
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_messages) //Set the layout for the messages activity to be displayed


        // Initialize UI elements to display the messages
        val rehydrationText: TextView = findViewById(R.id.rehydrationText)
        val btnBack: Button = findViewById(R.id.btnBack)


        // Get the selected gender and age from the intent
        val gender = intent.getStringExtra("gender")
        val age = intent.getStringExtra("age")
        val waterIntake = getWaterIntakeFromArrays(gender ?: "", age ?: "")


        // Display the water intake recommendation dynamically
        rehydrationText.text = "The recommended water intake for $gender $age is: $waterIntake"

        // Set a click listener for the back button
        btnBack.setOnClickListener {
            finish()
        }
    }

    // Get the water intake recommendation based on the selected gender and age
    private fun getWaterIntakeFromArrays(gender: String, age: String): String {
        val ageArray = resources.getStringArray(R.array.ages_arrays)
        val vaoulesMale = resources.getStringArray(R.array.vaoules_Male)
        val vaoulesFemale = resources.getStringArray(R.array.vaoules_Female)


        val index = ageArray.indexOf(age) // Find the index of the selected age in the ages array


        // Return the corresponding water intake based on the gender and age
        return if (index != -1) {
            if (gender == "Male") vaoulesMale[index] //If select male all ages except preganacey and breastfeeding
            else vaoulesFemale[index] //Else all ags are show in the spinner
        } else {
            "Invalid gender or age selection" //If none of the above is selected, then display an error message
        }
    }
}
