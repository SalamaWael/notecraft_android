package com.notecraft

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.notecraft.navigation.NoteCraftNavGraph
import com.notecraft.ui.theme.NoteCraftTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NoteCraftTheme {
                NoteCraftNavGraph()
            }
        }
    }
}
