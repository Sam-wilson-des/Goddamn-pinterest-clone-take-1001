// MainActivity.kt
package com.nadianh.emptycompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.nadianh.emptycompose.ui.App
import com.nadianh.emptycompose.ui.theme.EmptyComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EmptyComposeTheme {
                App()
            }
        }
    }
}
