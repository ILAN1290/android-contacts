package ru.yandex.practicum.contacts.ui.view_model

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import ru.yandex.practicum.contacts.domain.api.TrackSearchInteractor

class SearchViewModelFactory(
    private val interactor: TrackSearchInteractor
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(SearchViewModel::class.java)) {
            return SearchViewModel(interactor) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}