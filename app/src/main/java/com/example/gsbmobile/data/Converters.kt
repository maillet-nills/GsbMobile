package com.example.gsbmobile.data

import androidx.room3.ColumnTypeConverter
import java.time.LocalDateTime

class Converters {
    @ColumnTypeConverter
    fun fromLocalDateTime(dateTime: LocalDateTime?): String? = dateTime?.toString()

    @ColumnTypeConverter
    fun toLocalDateTime(value: String?): LocalDateTime? = value?.let { LocalDateTime.parse(it) }
}