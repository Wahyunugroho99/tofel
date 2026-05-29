package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.remember
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.room.Room
import com.example.data.db.AppDatabase
import com.example.data.repository.ToeflRepository
import com.example.ui.screens.MainAppScreen
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.viewmodel.ToeflViewModel
import com.example.ui.viewmodel.ToeflViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Build localized SQLite database instances
        val db = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "toefl_itp_practice.db"
        ).fallbackToDestructiveMigration().build()

        val repository = ToeflRepository(db.toeflDao())

        setContent {
            MyApplicationTheme {
                // Initialize modern ViewModels using our custom architectural factory
                val factory = remember { ToeflViewModelFactory(repository) }
                val viewmodel: ToeflViewModel = viewModel(factory = factory)

                MainAppScreen(viewModel = viewmodel)
            }
        }
    }
}
