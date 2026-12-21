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
class UserDaoTest {

    private lateinit var db: AppDatabase
    private lateinit var dao: UserDao

    private val alice = User(id = 1, "Martin", "Alice", email = "alice.martin@gsb.fr", hashedPassword = "hash-alice")

    @Before
    fun createDatabase() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        db = Room.inMemoryDatabaseBuilder<AppDatabase>(context)
            .setDriver(BundledSQLiteDriver())
            .build()
        dao = db.userDao()
    }

    @After
    fun closeDatabase() {
        db.close()
    }

    @Test
    fun findByMail_afterInsertion_returnsUser() = runTest {
        dao.insertUser(alice)

        val result = dao.findByMail("alice.martin@gsb.fr")

        assertEquals(alice, result)
    }

    @Test
    fun findByMail_unknownEmail_returnsNull() = runTest {
        dao.insertUser(alice)

        val result = dao.findByMail("inconnu@gsb.fr")

        assertNull(result)
    }

    @Test
    fun findByMail_ignoreCase() = runTest {
        dao.insertUser(alice)

        val result = dao.findByMail("ALICE.MARTIN@GSB.FR")

        assertEquals(alice, result)
    }

    @Test
    fun findByMail_doesntTreatJokerCharacters() = runTest {
        dao.insertUser(alice)

        val withPercent = dao.findByMail("%")
        val withUnderscore = dao.findByMail("alice_martin@gsb.fr")

        assertNull(withPercent)
        assertNull(withUnderscore)
    }

    @Test
    fun findPwdByMail_returnsHash() = runTest {
        dao.insertUser(alice)

        val result = dao.findPwdByMail("alice.martin@gsb.fr")

        assertEquals("hash-alice", result)
    }

    @Test
    fun findPwdByMail_unknownEmail_returnsNull() = runTest {
        val result = dao.findPwdByMail("inconnu@gsb.fr")

        assertNull(result)
    }
}