// Write by Amanda C

package com.bignerdranch.android.rehydrationreminder

//import the necessary libraries
import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

//create a new class called AppDatabase that extends RoomDatabase
@Database(entities = [User::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() { //Declare the abstract class AppDatabase that extends RoomDatabase
    abstract fun userDao(): UserDao

    companion object { //Define a companion object to create a singleton instance of the database
        @Volatile //
        private var INSTANCE: AppDatabase? = null //Create a private variable INSTANCE of type AppDatabase

        //Create a function getDatabase that returns an instance of AppDatabase
        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) { //Check if INSTANCE is null
                val instance = Room.databaseBuilder( //If INSTANCE is null, create a new instance of AppDatabase
                    context.applicationContext,
                    AppDatabase::class.java, //Set the database name to "user_database"
                    "user_database"
                )
                    .fallbackToDestructiveMigration() // Recreate the database if schema mismatches
                    .build()
                INSTANCE = instance
                instance //Return the instance
            }
        }
    }
}
