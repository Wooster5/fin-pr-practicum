package com.example.sprint3.data.network

import com.example.sprint3.data.NetworkClient
import com.example.sprint3.data.dto.BaseResponse
import com.example.sprint3.data.dto.TrackDto
import com.example.sprint3.data.dto.TrackSearchResponse
import com.example.sprint3.data.dto.TracksSearchRequest
import kotlinx.coroutines.delay

class LocalNetworkClient : NetworkClient {
    private val tracks = listOf(
        TrackDto(1, "Yesterday (Remastered 2009)", "The Beatles", 125_000),
        TrackDto(2, "Here Comes The Sun (Remastered...)", "The Beatles", 187_000),
        TrackDto(3, "No Reply", "The Beatles", 152_000),
        TrackDto(4, "Let It Be", "The Beatles", 243_000),
        TrackDto(5, "Girl", "The Beatles", 138_000),
        TrackDto(6, "Michelle", "The Beatles", 167_000),
        TrackDto(7, "Eleanor Rigby", "The Beatles", 198_000),
        TrackDto(8, "Come Together", "The Beatles", 259_000),
    )

    override suspend fun doRequest(dto: Any): BaseResponse {
        delay(3_000)
        return when (dto) {
            is TracksSearchRequest -> TrackSearchResponse(tracks.filter { track ->
                track.trackName.contains(dto.expression, ignoreCase = true) ||
                    track.artistName.contains(dto.expression, ignoreCase = true)
            })
            is Long -> TrackSearchResponse(tracks.filter { it.id == dto })
            else -> BaseResponse(400)
        }
    }
}
