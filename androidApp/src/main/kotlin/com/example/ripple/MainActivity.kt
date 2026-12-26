package com.example.ripple

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.ripple.ui.navigation.RippleApp
import com.example.ripple.ui.theme.RippleTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        setContent {
            RippleTheme {
                RippleApp()
            }
        }
    }
}

@Preview
@Composable
fun AppAndroidPreview() {
    RippleTheme {
        RippleApp()
    }
}