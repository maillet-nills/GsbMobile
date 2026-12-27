package com.example.gsbmobile.data.models

import androidx.room3.ColumnInfo
import androidx.room3.Entity
import androidx.room3.ForeignKey
import androidx.room3.Index
import androidx.room3.PrimaryKey
import java.time.LocalDateTime

/**
 * Rendez-vous entre un utilisateur et un professionnel.
 *
 * @property id identifiant généré par la base
 * @property date date et heure du rendez-vous
 * @property userId identifiant de l’utilisateur
 * @property professionalId identifiant du professionnel
 */
@Entity (
    foreignKeys = [
        ForeignKey(
            entity = User::class,
            parentColumns = ["id"],
            childColumns = ["user_id"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = Professional::class,
            parentColumns = ["id"],
            childColumns = ["professional_id"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("user_id"), Index("professional_id")]
)
data class Appointment (
    @PrimaryKey(autoGenerate = true) val id: Int,
    @ColumnInfo(name = "date") val date: LocalDateTime,
    @ColumnInfo(name = "user_id") val userId: Int,
    @ColumnInfo(name = "professional_id") val professionalId: Int
)
