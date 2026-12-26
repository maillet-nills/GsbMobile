package com.example.gsbmobile.data

import android.content.Context
import androidx.room3.ColumnTypeConverters
import androidx.room3.Database
import androidx.room3.Room
import androidx.room3.RoomDatabase
import androidx.sqlite.driver.AndroidSQLiteDriver
import com.example.gsbmobile.data.models.Appointment
import com.example.gsbmobile.data.models.AppointmentDao
import com.example.gsbmobile.data.models.Professional
import com.example.gsbmobile.data.models.ProfessionalDao
import com.example.gsbmobile.data.models.User
import com.example.gsbmobile.data.models.UserDao

@ColumnTypeConverters(Converters::class)
@Database (entities = [User::class, Professional::class, Appointment::class], version = 3)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao() : UserDao
    abstract fun professionalDao(): ProfessionalDao
    abstract fun appointmentDao(): AppointmentDao

    companion object {
        @Volatile
        private var instance: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return instance ?: synchronized(this) {
                instance ?: Room.databaseBuilder<AppDatabase>(
                    context.applicationContext,
                    "gsb-database"
                )
                    .setDriver(AndroidSQLiteDriver())
                    .fallbackToDestructiveMigration(dropAllTables = true)
                    .build()
                    .also { instance = it }
            }
        }
    }
}