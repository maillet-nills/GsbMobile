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

/**
 * Base de données Room de l’application.
 */
@ColumnTypeConverters(Converters::class)
@Database (entities = [User::class, Professional::class, Appointment::class], version = 3)
abstract class AppDatabase : RoomDatabase() {
    /**
     * @return le DAO des utilisateurs
     */
    abstract fun userDao() : UserDao
    /**
     * @return le DAO des professionnels
     */
    abstract fun professionalDao(): ProfessionalDao
    /**
     * @return le DAO des rendez-vous
     */
    abstract fun appointmentDao(): AppointmentDao

    /**
     * Conserve l’instance unique de la base.
     */
    companion object {
        @Volatile
        private var instance: AppDatabase? = null

        /**
         * Retourne l’instance unique de la base et la crée au premier appel.
         *
         * @param context contexte Android
         * @return la base de données
         */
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