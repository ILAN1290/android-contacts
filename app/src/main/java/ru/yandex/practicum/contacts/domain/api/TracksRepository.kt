package ru.yandex.practicum.contacts.domain.api

import ru.yandex.practicum.contacts.domain.model.Track

interface TracksRepository {
    suspend fun searchTracksContains(expression: String): List<Track>
}