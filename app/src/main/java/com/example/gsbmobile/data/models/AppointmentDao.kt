package com.example.gsbmobile.data.models

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.Query
import java.sql.Date
import java.time.LocalDateTime

/**
 * Opérations sur la table des rendez-vous.
 */
@Dao
interface AppointmentDao {

    /**
     * Opérations sur la table des rendez-vous.
     */
    @Query(
        """
            SELECT * FROM Appointment;
        """
    )
    suspend fun getAllAppointments(): List<Appointment>

    /**
     * Recherche les rendez-vous ayant exactement cette date et cette heure.
     *
     * @param date date et heure recherchées
     * @return les rendez-vous correspondants
     */
    @Query(
        """
            SELECT * FROM Appointment
            WHERE date = :date;
        """
    )
    suspend fun findByDate(date: LocalDateTime): List<Appointment>

    /**
     * Enregistre un rendez-vous.
     *
     * @param appointment rendez-vous à enregistrer
     */
    @Insert
    suspend fun insertAppointment(appointment: Appointment)

    /**
     * Supprime un rendez-vous.
     *
     * @param appointment rendez-vous à supprimer
     */
    @Delete
    suspend fun deleteAppointment(appointment: Appointment)

}