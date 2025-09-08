package com.example.hilttutorial3

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.hilttutorial3.database.DatabaseAdapter
import com.example.hilttutorial3.database.DatabaseService
import com.example.hilttutorial3.hilt.ResponseInterceptorAnnotation
import com.example.hilttutorial3.network.NetworkService
import com.example.hilttutorial3.stats.StatsViewModel
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {
    @Inject
    lateinit var databaseAdapter: DatabaseAdapter
    // @Inject lateinit var networkAdapter: NetworkAdapter
    @ResponseInterceptorAnnotation
    @Inject
    lateinit var networkService1: NetworkService
    @ResponseInterceptorAnnotation
    @Inject
    lateinit var networkService2: NetworkService
    @ResponseInterceptorAnnotation
    @Inject
    lateinit var networkService3: NetworkService

    private val statsViewModel: StatsViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        Log.d(TAG, "DatabaseAdapter: $databaseAdapter")
        databaseAdapter.log("Hello My Nguyen")

        // networkAdapter.log("Interface binding")
        networkService1.performNetwork()
        networkService2.performNetwork()
        networkService3.performNetwork()

        statsViewModel.liveData.observe(this) {
            Log.d(TAG, "Incoming stat: $it")
        }
        statsViewModel.startStatsCollection()
    }

    @Inject
    fun directToDatabase(service: DatabaseService) {
        service.log("Method injection")
    }
}