package com.example.gsbmobile.data.models

import androidx.room3.Dao
import androidx.room3.Insert
import androidx.room3.Query

/**
 * Opérations sur la table des utilisateurs.
 */
@Dao
interface UserDao {
    /**
     * Recherche un utilisateur par son adresse mail.
     *
     * @param email adresse recherchée
     * @return l’utilisateur, ou `null`
     */
    @Query(
        """
        SELECT * FROM user
        WHERE email = :email COLLATE NOCASE LIMIT 1
        """
    )
    suspend fun findByMail(email: String): User?

    /**
     * Récupère l’empreinte du mot de passe d’un utilisateur.
     *
     * @param email adresse de l’utilisateur
     * @return l’empreinte BCrypt, ou `null`
     */
    @Query(
        """
        SELECT hashed_password FROM user
        WHERE email LIKE :email LIMIT 1
        """
    )
    suspend fun findPwdByMail(email: String): String?

    /**
     * Enregistre un utilisateur.
     *
     * @param user utilisateur à enregistrer
     */
    @Insert
    suspend fun insertUser(user: User)
}