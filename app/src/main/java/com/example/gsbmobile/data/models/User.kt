package com.example.gsbmobile.data.models

import androidx.room3.ColumnInfo
import androidx.room3.Entity
import androidx.room3.PrimaryKey

/**
 * Visiteur médical utilisant l’application.
 *
 * @property id identifiant généré par la base
 * @property lastName nom
 * @property firstName prénom
 * @property email adresse mail
 * @property hashedPassword empreinte BCrypt du mot de passe
 */
@Entity
data class User(
    @PrimaryKey(autoGenerate = true) val id: Int,
    @ColumnInfo(name = "last_name") val lastName: String,
    @ColumnInfo(name = "first_name") val firstName: String,
    @ColumnInfo(name = "email") val email: String,
    @ColumnInfo(name = "hashed_password") val hashedPassword: String,
)
