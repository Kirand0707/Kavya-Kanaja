package com.example.kavyakanaja

import androidx.compose.runtime.*
import com.example.kavyakanaja.ui.theme.KavyaKanajaTheme
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.example.kavyakanaja.navigation.AppNavigation

// Poem Data Model updated to include full content



class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            var darkTheme by remember {

                mutableStateOf(false)
            }

            KavyaKanajaTheme(
                darkTheme = darkTheme
            ) {

                AppNavigation(
                    darkTheme = darkTheme,

                    onThemeChange = {
                        darkTheme = it
                    }
                )
            }
        }
    }
}

/**
 * Handles navigation between Home and Detail screens
 */







/**
 * A choice of 3 templates (Themes) for the Kavya-Kanaja UI.
 * Implementation in Jetpack Compose.
 */



// --- TEMPLATE 1: ELEGANCE (Warm, Literary) ---

