package com.example.sprint3.data

import com.example.sprint3.data.dto.TrackDto
import com.example.sprint3.data.dto.TrackSearchResponse
import com.example.sprint3.data.dto.TracksSearchRequest
import com.example.sprint3.domain.api.TracksRepository
import com.example.sprint3.domain.model.Track
import java.io.IOException
import java.util.Locale

class TracksRepositoryImpl(private val networkClient: NetworkClient) : TracksRepository {
    override suspend fun searchTracksContains(expression: String): List<Track> =
        requestTracks(TracksSearchRequest(expression))

    override suspend fun loadTrackDetail(trackId: Long): Track? =
        requestTracks(trackId).singleOrNull()

    private suspend fun requestTracks(request: Any): List<Track> {
        val response = networkClient.doRequest(request)
        if (response !is TrackSearchResponse || response.resultCode != 200) {
            throw IOException("Track request failed: ${response.resultCode}")
        }
        return response.results.map { it.toTrack() }
    }

    private fun TrackDto.toTrack(): Track {
        val seconds = trackTimeMillis / 1_000
        val duration = String.format(Locale.ROOT, "%02d:%02d", seconds / 60, seconds % 60)
        return Track(id, trackName, artistName, duration)
    }
}
