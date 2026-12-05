package ru.yandex.practicum.contacts.ui.activity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import ru.yandex.practicum.contacts.ui.theme.ContactsTheme
import ru.yandex.practicum.contacts.ui.view_model.TrackViewModel
import kotlin.getValue

class TrackActivity : ComponentActivity() {
    private val viewModel by viewModels<TrackViewModel> { TrackViewModel.getViewModelFactory("123") }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ContactsTheme() {
                viewModel
            }
        }
    }
}