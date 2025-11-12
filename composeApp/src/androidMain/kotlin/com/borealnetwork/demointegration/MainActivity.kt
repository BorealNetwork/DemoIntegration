package com.borealnetwork.demointegration

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController
import com.borealnetwork.demointegration.di.koinInjection
import org.koin.android.ext.koin.androidContext

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        koinInjection {
            androidContext(this@MainActivity)
        }
        setContent {
            val navController = rememberNavController()
            App(navController)
        }
    }
}

@Preview
@Composable
fun AppAndroidPreview() {
    App(rememberNavController())
}