package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.core.configureAppCheck
import com.example.ui.navigation.CyberSurakshaApp
import com.example.ui.theme.CyberSurakshaTheme
import com.example.ui.viewmodel.CyberViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Configure Firebase App Check with launch intent before rendering UI or ViewModels.
        configureAppCheck(this, intent)

        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(android.graphics.Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(android.graphics.Color.TRANSPARENT)
        )

        setContent {
            val cyberViewModel: CyberViewModel = viewModel()
            val settings by cyberViewModel.settings.collectAsStateWithLifecycle()

            CyberSurakshaTheme(darkTheme = settings.darkTheme) {
                CyberSurakshaApp(viewModel = cyberViewModel)
            }
        }
    }
}
