package com.example.gsbmobile.data.models

import androidx.room3.Dao
import androidx.room3.Insert
import androidx.room3.Query

@Dao
interface UserDao {
    @Query(
        """
        SELECT * FROM user
        WHERE email = :email COLLATE NOCASE LIMIT 1
        """
    )
    suspend fun findByMail(email: String): User?

    @Query(
        """
        SELECT hashed_password FROM user
        WHERE email LIKE :email LIMIT 1
        """
    )
    suspend fun findPwdByMail(email: String): String?

    @Insert
    suspend fun insertUser(user: User)
}