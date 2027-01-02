// ui/App.kt
package com.nadianh.emptycompose.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.nadianh.emptycompose.ui.screens.HomeScreen

@Composable
fun App() {
    HomeScreen()
}

@Preview(showBackground = true)
@Composable
fun AppPreview() {
    App()
}
