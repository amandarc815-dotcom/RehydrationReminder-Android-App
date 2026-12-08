// Write by Amanda C

package com.bignerdranch.android.rehydrationreminder

//import the necessary libraries
import androidx.room.Entity
import androidx.room.PrimaryKey

//create a new class called User that extends Entity
@Entity(tableName = "users")
data class User( //Declare the data class User with the following properties
    @PrimaryKey(autoGenerate = true) val id: Int = 0, //Set the id property as the primary key and auto-generated
    // user data elements
    val username: String,
    val password: String,
    val gender: String,
    val age: Int
)




