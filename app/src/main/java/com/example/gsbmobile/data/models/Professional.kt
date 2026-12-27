package com.example.gsbmobile.data.models

import androidx.room3.ColumnInfo
import androidx.room3.Entity
import androidx.room3.PrimaryKey

/**
 * Professionnel de santé enregistré par le visiteur médical.
 *
 * @property id identifiant généré par la base
 * @property lastName nom
 * @property firstName prénom
 * @property email adresse mail
 * @property phone numéro de téléphone
 * @property city ville
 * @property postalCode code postal
 * @property profession type de professionnel
 */
@Entity
data class Professional (
    @PrimaryKey(autoGenerate = true) val id: Int,
    @ColumnInfo(name = "last_name") val lastName: String,
    @ColumnInfo(name = "first_name") val firstName: String,
    @ColumnInfo(name = "email") val email: String,
    @ColumnInfo(name = "phone") val phone: String,
    @ColumnInfo(name = "city") val city: String,
    @ColumnInfo(name = "postal_code") val postalCode: String,
    @ColumnInfo(name = "profession") val profession: String
)