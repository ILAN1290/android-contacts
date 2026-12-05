package ru.yandex.practicum.contacts.ui.navigation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import ru.yandex.practicum.contacts.ui.activity.MainScreen
import ru.yandex.practicum.contacts.ui.view_model.SearchScreen
import ru.yandex.practicum.contacts.ui.view_model.SearchViewModel
import ru.yandex.practicum.contacts.ui.setting.SettingsScreen

@Composable
fun ContactsHost(
    navController: NavHostController,
    searchViewModel: SearchViewModel,
    modifier: Modifier = Modifier,
    startDestination: String = Screen.Main.route
) {
    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {

        // Главный экран
        composable(Screen.Main.route) {
            MainScreen(
                onSearchClick = {
                    navController.navigate(Screen.Search.route)
                },
                onSettingsClick = {
                    navController.navigate(Screen.Settings.route)
                }
            )
        }

        // Поиск
        composable(Screen.Search.route) {
            SearchScreen(
                viewModel = searchViewModel,
                onTrackClick = {
                    navController.navigate(Screen.Details.route)
                }
            )
        }

        // Заглушка деталей трека
        composable(Screen.Details.route) {
            DetailsPlaceholder(
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        // Настройки
        composable(Screen.Settings.route) {
            SettingsScreen(
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}

@Composable
private fun DetailsPlaceholder(
    onBackClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Детали трека")

        Spacer(modifier = Modifier.height(12.dp))

        Text(text = "Экран будет реализован позже")

        Spacer(modifier = Modifier.height(24.dp))

        Button(onClick = onBackClick) {
            Text("Назад")
        }
    }
}