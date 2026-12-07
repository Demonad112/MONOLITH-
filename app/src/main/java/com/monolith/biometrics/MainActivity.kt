package com.monolith.biometrics

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.monolith.biometrics.ui.MonolithApp
import com.monolith.biometrics.ui.theme.MonolithTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MonolithTheme {
                MonolithApp()
            }
        }
    }
}
