package com.example.k66

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.k66.navigation.AppNavGraph
import com.example.k66.ui.theme.k66Theme
import kotlinx.coroutines.runBlocking

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val app = application as NobelApp
        val startRoute = runBlocking {
            if (app.tokenDataStore.getToken() != null) "prizes" else "login"
        }

        enableEdgeToEdge()
        setContent {
            k66Theme {
                AppNavGraph(app, startRoute)
            }
        }
    }
}
