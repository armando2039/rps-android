package com.example.rps

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.rps.ui.navigation.AppNavHost
import com.example.rps.ui.theme.RpsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            RpsTheme {
                AppNavHost()
            }
        }
    }
}
