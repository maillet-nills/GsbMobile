package com.example.gsbmobile.data.models

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.Query

@Dao
interface ProfessionalDao {
    @Query(
        """
        SELECT * FROM Professional
        """
    )
    suspend fun getAllProfessionals(): List<Professional>

    @Query(
        """
        SELECT * FROM Professional
        WHERE id = :id COLLATE NOCASE LIMIT 1
        """
    )
    suspend fun findById(id: Int): Professional?

    @Query(
        """
        SELECT * FROM Professional
        WHERE email = :email COLLATE NOCASE LIMIT 1
        """
    )
    suspend fun findByMail(email: String): Professional?

    @Query(
        """
        SELECT * FROM Professional 
        WHERE city LIKE :city || '%' AND postal_code LIKE :postalCode || '%'
        """
    )
    suspend fun findByCityOrPostalCode(city: String, postalCode: String): List<Professional>

    @Insert
    suspend fun insertProfessional(professional: Professional)

    @Delete
    suspend fun deleteProfessional(professional: Professional)
}