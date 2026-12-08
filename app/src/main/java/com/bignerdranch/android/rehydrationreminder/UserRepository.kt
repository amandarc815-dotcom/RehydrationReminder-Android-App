// Write by Amanda C

package com.bignerdranch.android.rehydrationreminder

class UserRepository(private val userDao: UserDao) { //create a new class called UserRepository that takes a UserDao as a parameter
    suspend fun insertUser(user: User) = userDao.insertUser(user)
    suspend fun getUser(username: String, password: String): User? = userDao.getUser(username, password)
}

