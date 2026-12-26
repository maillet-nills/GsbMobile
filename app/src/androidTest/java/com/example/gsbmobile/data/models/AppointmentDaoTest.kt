package com.example.gsbmobile.data.models

import android.content.Context
import androidx.room3.Room
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.gsbmobile.data.AppDatabase
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import java.time.LocalDateTime

@RunWith(AndroidJUnit4::class)
class AppointmentDaoTest {

    private lateinit var db: AppDatabase
    private lateinit var userDao: UserDao
    private lateinit var professionalDao: ProfessionalDao
    private lateinit var appointmentDao: AppointmentDao

    private val user = User(1, "Martin", "Jean", "jean.martin@gsb.fr", "123456789")
    private val paul = Professional(
        1,
        "Pierre",
        "Paul",
        "paul.pierre@hopital-de-toulouse.fr",
        "05 12 13 14 15",
        "Toulouse",
        "31000",
        "Généraliste"
    )
    private val chris = Professional(
        2,
        "Gros",
        "Chris",
        "chris.gros@hopital-de-marseille.fr",
        "05 16 17 18 19",
        "Marseille",
        "13000",
        "Dentiste"
    )

    private val app1 = Appointment(1, LocalDateTime.of(2026,12,23,18,15), 1, 2)
    private val app2 = Appointment(2, LocalDateTime.of(2027,2,4,15,30), 1, 1)

    @Before
    fun createDatabase() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        db = Room.inMemoryDatabaseBuilder<AppDatabase>(context)
            .setDriver(BundledSQLiteDriver())
            .build()
        userDao = db.userDao()
        professionalDao = db.professionalDao()
        appointmentDao = db.appointmentDao()
    }

    @After
    fun closeDatabase() {
        db.close()
    }

    @Test
    fun getAllAppointments_afterInsertion_returnsAppointments() = runTest {
        userDao.insertUser(user)
        professionalDao.insertProfessional(paul)
        professionalDao.insertProfessional(chris)

        val expectation: List<Appointment> = listOf(app1, app2)

        appointmentDao.insertAppointment(app1)
        appointmentDao.insertAppointment(app2)

        val result: List<Appointment> = appointmentDao.getAllAppointments()

        assertEquals(expectation, result)

    }

    @Test
    fun getAllAppointments_afterDeletion_returnsAppointments() = runTest {
        userDao.insertUser(user)
        professionalDao.insertProfessional(paul)
        professionalDao.insertProfessional(chris)

        val expectation: List<Appointment> = listOf(app2)

        appointmentDao.insertAppointment(app1)
        appointmentDao.insertAppointment(app2)

        appointmentDao.deleteAppointment(app1)

        val result: List<Appointment> = appointmentDao.getAllAppointments()

        assertEquals(expectation, result)
    }

    @Test
    fun findByDate_returnsAppointments() = runTest {
        userDao.insertUser(user)
        professionalDao.insertProfessional(paul)
        professionalDao.insertProfessional(chris)

        val expectation: List<Appointment> = listOf(app2)

        appointmentDao.insertAppointment(app1)
        appointmentDao.insertAppointment(app2)

        val result: List<Appointment> = appointmentDao.findByDate(LocalDateTime.of(2027,2,4,15,30))

        assertEquals(expectation, result)
    }

    @Test
    fun findByDate_unknownDate_returnsEmptyList() = runTest {
        userDao.insertUser(user)
        professionalDao.insertProfessional(paul)
        professionalDao.insertProfessional(chris)

        appointmentDao.insertAppointment(app1)
        appointmentDao.insertAppointment(app2)

        val result: List<Appointment> = appointmentDao.findByDate(LocalDateTime.now())

        assertEquals(emptyList<Appointment>(), result)
    }

    @Test
    fun getAllAppointments_checkOnProfessionalDeletion_returnsAppointments() = runTest {
        userDao.insertUser(user)
        professionalDao.insertProfessional(paul)
        professionalDao.insertProfessional(chris)
        appointmentDao.insertAppointment(app1)
        appointmentDao.insertAppointment(app2)
        professionalDao.deleteProfessional(chris)

        val expectation: List<Appointment> = listOf(app2)


        val result: List<Appointment> = appointmentDao.getAllAppointments()

        assertEquals(expectation, result)
    }

}