package com.example.sprint3.domain.api

import com.example.sprint3.domain.model.Track

interface TracksRepository {
    suspend fun searchTracksContains(expression: String): List<Track>
    suspend fun loadTrackDetail(trackId: Long): Track?
}
