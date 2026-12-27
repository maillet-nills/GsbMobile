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

    @Test
    fun findByMail_afterInsertion_returnsProfessional() = runTest {
        dao.insertProfessional(paul)

        val result = dao.findByMail("paul.pierre@hopital-de-toulouse.fr")

        assertEquals(paul, result)
    }

    @Test
    fun findByMail_unknownEmail_returnsNull() = runTest {
        dao.insertProfessional(paul)

        val result = dao.findByMail("inconnu@hopital.fr")

        assertNull(result)
    }

    @Test
    fun findByMail_ignoreCase() = runTest {
        dao.insertProfessional(paul)

        val result = dao.findByMail("PAUL.PIERRE@HOPITAL-DE-TOULOUSE.FR")

        assertEquals(paul, result)
    }

    @Test
    fun findByMail_doesntTreatJokerCharacters() = runTest {
        dao.insertProfessional(paul)

        val withPercent = dao.findByMail("%")
        val withUnderscore = dao.findByMail("paul_pierre@hopital-de-toulouse.fr")

        assertNull(withPercent)
        assertNull(withUnderscore)
    }

    @Test
    fun findById_returnsProfessional() = runTest {
        dao.insertProfessional(paul)

        val result = dao.findById(1)

        assertEquals(paul, result)
    }

    @Test
    fun findById_unknownId_returnsNull() = runTest {

        val result = dao.findById(3)

        assertNull(result)
    }
}