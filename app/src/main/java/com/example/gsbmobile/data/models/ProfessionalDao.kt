package com.example.gsbmobile.data.models

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.Query

/**
 * Opérations sur la table des professionnels.
 */
@Dao
interface ProfessionalDao {
    /**
     * @return la liste de tous les professionnels
     */
    @Query(
        """
        SELECT * FROM Professional
        """
    )
    suspend fun getAllProfessionals(): List<Professional>

    /**
     * Recherche un professionnel par son identifiant.
     *
     * @param id identifiant recherché
     * @return le professionnel, ou `null`
     */
    @Query(
        """
        SELECT * FROM Professional
        WHERE id = :id COLLATE NOCASE LIMIT 1
        """
    )
    suspend fun findById(id: Int): Professional?

    /**
     * Recherche un professionnel par son adresse mail.
     *
     * @param email adresse recherchée
     * @return le professionnel, ou `null`
     */
    @Query(
        """
        SELECT * FROM Professional
        WHERE email = :email COLLATE NOCASE LIMIT 1
        """
    )
    suspend fun findByMail(email: String): Professional?

    /**
     * Recherche par début de ville et de code postal. Un critère vide ne filtre pas.
     *
     * @param city début de la ville
     * @param postalCode début du code postal
     * @return les professionnels correspondants
     */
    @Query(
        """
        SELECT * FROM Professional 
        WHERE city LIKE :city || '%' AND postal_code LIKE :postalCode || '%'
        """
    )
    suspend fun findByCityOrPostalCode(city: String, postalCode: String): List<Professional>

    /**
     * Enregistre un professionnel.
     *
     * @param professional professionnel à enregistrer
     */
    @Insert
    suspend fun insertProfessional(professional: Professional)

    /**
     * Supprime un professionnel et, en cascade, ses rendez-vous.
     *
     * @param professional professionnel à supprimer
     */
    @Delete
    suspend fun deleteProfessional(professional: Professional)
}