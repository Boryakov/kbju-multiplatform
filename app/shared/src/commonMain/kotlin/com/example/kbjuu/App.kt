package com.example.kbjuu

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.kbjuu.screens.MainScreen
import com.example.kbjuu.screens.SecondScreen
import com.example.kbjuu.screens.ThirdScreen

// Список экранов
enum class Screen {
    MAIN,
    SECOND,
    THIRD,
}

@Composable
fun App() {
    MaterialTheme {
        // Храним текущий открытый экран
        var currentScreen by remember { mutableStateOf(Screen.MAIN) }

        // В зависимости от состояния показываем нужный экран
        when (currentScreen) {
            Screen.MAIN -> MainScreen(
                onNavigateToSecond = { currentScreen = Screen.SECOND } ,
                onThirdScreen = { currentScreen = Screen.THIRD }
            )
            Screen.SECOND -> SecondScreen(
                onBack = { currentScreen = Screen.MAIN }
            )
            Screen.THIRD -> ThirdScreen(
                onBack = { currentScreen = Screen.MAIN }
            )
        }
    }
}