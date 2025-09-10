package com.example.hilttutorial3

import android.content.Context
import com.example.hilttutorial3.database.DatabaseAdapter
import com.example.hilttutorial3.database.DatabaseService
import org.junit.Test
import org.junit.runner.RunWith
import org.mockito.Mock
import org.mockito.junit.MockitoJUnitRunner
import java.io.ByteArrayOutputStream
import java.io.PrintStream

@RunWith(MockitoJUnitRunner::class)
class DatabaseAdapterTest {
    @Mock
    lateinit var mockContext: Context
    @Mock
    lateinit var mockService: DatabaseService

    @Test
    fun testDatabaseAdapter() {
        val output = ByteArrayOutputStream()
        System.setOut(PrintStream(output))

        val adapter = DatabaseAdapter(mockContext, mockService)
        adapter.log("Unit testing")

        output.flush()
        val lines = String(output.toByteArray())

        assert(lines.contains("Context available"))
        assert(lines.contains("Unit testing"))
        assert(lines.contains("DatabaseService"))
    }
}