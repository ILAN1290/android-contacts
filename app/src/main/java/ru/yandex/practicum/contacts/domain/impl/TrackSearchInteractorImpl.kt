package ru.yandex.practicum.contacts.domain.impl

import ru.yandex.practicum.contacts.domain.api.TrackSearchInteractor
import ru.yandex.practicum.contacts.domain.api.TracksRepository
import ru.yandex.practicum.contacts.domain.model.Track

class TrackSearchInteractorImpl(private val repository: TracksRepository) : TrackSearchInteractor {
    override suspend fun searchTracks(expression: String): List<Track> {
        return repository.searchTracks(expression)
    }
}