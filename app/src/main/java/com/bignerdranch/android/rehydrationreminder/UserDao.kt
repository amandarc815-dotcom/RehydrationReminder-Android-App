// Write by Amanda C

package com.bignerdranch.android.rehydrationreminder

//import the necessary libraries
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao //annotation to mark the interface UserDao as a Data Access Object
interface UserDao { //Declare the interface UserDao
    @Insert
    suspend fun insertUser(user: User) //Declare a suspend function insert User that takes a User object as a parameter

    //Declare a suspend function getUser that takes a username and password as parameters
    @Query("SELECT * FROM users WHERE username = :username AND password = :password")
    suspend fun getUser(username: String, password: String): User?
}
