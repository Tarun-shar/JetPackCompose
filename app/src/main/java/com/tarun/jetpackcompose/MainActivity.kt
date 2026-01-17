package com.tarun.jetpackcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.tarun.jetpackcompose.Files.LazyListing
import com.tarun.jetpackcompose.Files.Navigation
import com.tarun.jetpackcompose.Files.ProfileUI
import com.tarun.jetpackcompose.Files.ProfileUITask
import com.tarun.jetpackcompose.ui.theme.JetpackComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JetpackComposeTheme {
//                ProfileUI()
//                CounterApp()
//                HandClick()
//                ProfileUITask()
//                LazyListing()
//                Navigation()

            }


        }
    }
}

