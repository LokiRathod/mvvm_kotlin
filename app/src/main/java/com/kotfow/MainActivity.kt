package com.kotfow

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Surface
import com.kotfow.ui.AppNavHost
import com.kotfow.ui.theme.KotFowTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            KotFowTheme {
                Surface {
                    AppNavHost()
                }
            }
        }
    }
}
