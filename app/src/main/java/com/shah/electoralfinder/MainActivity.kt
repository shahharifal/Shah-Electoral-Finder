package com.shah.electoralfinder

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.*
import com.shah.electoralfinder.database.DatabaseCopyHelper
import com.shah.electoralfinder.repository.SearchRepository
import com.shah.electoralfinder.screen.HomeScreen
import com.shah.electoralfinder.ui.theme.ShahElectoralFinderTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        DatabaseCopyHelper(this).copyDatabase()

        val repository = SearchRepository(this)

        setContent {
            ShahElectoralFinderTheme {

                var areas by remember {
                    mutableStateOf(repository.getAllAreas())
                }

                HomeScreen(
                    areas = areas,
                    onSearch = { query ->
                        areas =
                            if (query.isBlank()) {
                                repository.getAllAreas()
                            } else {
                                repository.searchAreas(query)
                            }
                    }
                )
            }
        }
    }
}