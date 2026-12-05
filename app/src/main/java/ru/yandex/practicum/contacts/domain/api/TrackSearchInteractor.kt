package ru.yandex.practicum.contacts.domain.api

import ru.yandex.practicum.contacts.domain.model.Track

interface TrackSearchInteractor {
    suspend fun searchTracks(expression: String): List<Track>
}