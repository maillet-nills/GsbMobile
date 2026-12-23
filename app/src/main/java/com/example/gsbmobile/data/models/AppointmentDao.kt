package com.example.gsbmobile.data.models

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.Query
import java.sql.Date
import java.time.LocalDateTime

@Dao
interface AppointmentDao {

    @Query(
        """
            SELECT * FROM Appointment;
        """
    )
    suspend fun getAllAppointments(): List<Appointment>

    @Query(
        """
            SELECT * FROM Appointment
            WHERE date = :date;
        """
    )
    suspend fun findByDate(date: LocalDateTime): List<Appointment>

    @Insert
    suspend fun insertAppointment(appointment: Appointment)

    @Delete
    suspend fun deleteAppointment(appointment: Appointment)

}