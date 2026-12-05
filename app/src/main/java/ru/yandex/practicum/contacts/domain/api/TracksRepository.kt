package ru.yandex.practicum.contacts.domain.api

import ru.yandex.practicum.contacts.domain.model.Track

interface TracksRepository {
    suspend fun searchTracks(expression: String): List<Track>
}