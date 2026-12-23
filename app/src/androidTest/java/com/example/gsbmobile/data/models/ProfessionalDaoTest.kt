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
import org.junit.Assert.assertNull
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class ProfessionalDaoTest {
    private lateinit var db: AppDatabase
    private lateinit var dao: ProfessionalDao

    private val paul = Professional(1, "Pierre", "Paul", "Généraliste", "paul.pierre@hopital-de-toulouse.fr", "Toulouse", "31000")
    private val chris = Professional(2, "Gros", "Chris", "Dentiste", "chris.gros@hopital-de-marseille.fr", "Marseille", "13000")

    @Before
    fun createDatabase() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        db = Room.inMemoryDatabaseBuilder<AppDatabase>(context)
            .setDriver(BundledSQLiteDriver())
            .build()
        dao = db.professionalDao()
    }

    @After
    fun closeDatabase() {
        db.close()
    }

    @Test
    fun getAllProfessionals_afterInsertion_returnsProfessionals() = runTest {
        val expectation: List<Professional> = listOf(paul, chris)

        dao.insertProfessional(paul)
        dao.insertProfessional(chris)

        val result: List<Professional>? = dao.getAllProfessionals()

        assertEquals(expectation, result)

    }

    @Test
    fun getAllProfessionals_afterDeletion_returnsProfessionals() = runTest {
        val expectation: List<Professional> = listOf(chris)

        dao.insertProfessional(paul)
        dao.insertProfessional(chris)

        dao.deleteProfessional(paul)

        val result: List<Professional>? = dao.getAllProfessionals()

        assertEquals(expectation, result)
    }

    @Test
    fun findByCityOrPostalCode_returnsProfessionals() = runTest {
        val expectation: List<Professional> = listOf(paul)

        dao.insertProfessional(paul)
        dao.insertProfessional(chris)

        val result: List<Professional>? = dao.findByCityOrPostalCode("Toulouse", "31000")

        assertEquals(expectation, result)
    }

    @Test
    fun findByCityOrPostalCode_unknownCityOrPostalCode_returnsEmptyList() = runTest {
        dao.insertProfessional(paul)
        dao.insertProfessional(chris)

        val result: List<Professional> = dao.findByCityOrPostalCode("Paris", "75000")

        assertEquals(emptyList<Professional>(), result)
    }
}