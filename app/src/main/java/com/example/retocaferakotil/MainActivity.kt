package com.example.retocaferakotil

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.retocaferakotil.ui.theme.RetoCaferaKotilTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RetoCaferaKotilTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    CafeteraApp(paddingValues = innerPadding)
                }
            }
        }
    }
}