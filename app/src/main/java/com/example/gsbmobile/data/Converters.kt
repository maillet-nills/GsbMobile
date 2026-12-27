package com.example.gsbmobile.data

import androidx.room3.ColumnTypeConverter
import java.time.LocalDateTime

/**
 * Conversions entre les dates et le texte enregistré en base.
 */
class Converters {
    /**
     * Convertit une date et heure en texte ISO 8601.
     *
     * @param dateTime valeur à convertir
     * @return le texte, ou `null`
     */
    @ColumnTypeConverter
    fun fromLocalDateTime(dateTime: LocalDateTime?): String? = dateTime?.toString()

    /**
     * Reconstruit une date et heure depuis un texte.
     *
     * @param value texte lu en base
     * @return la date et heure, ou `null`
     */
    @ColumnTypeConverter
    fun toLocalDateTime(value: String?): LocalDateTime? = value?.let { LocalDateTime.parse(it) }
}