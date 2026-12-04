package com.example.sprint3.data

import com.example.sprint3.data.network.LocalNetworkClient
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class TracksRepositoryTest {
    private val repository = TracksRepositoryImpl(LocalNetworkClient())

    @Test
    fun searchMatchesArtistIgnoringCase() = runBlocking {
        assertEquals(8, repository.searchTracksContains("bEaTlEs").size)
    }

    @Test
    fun searchMatchesPartialTitleAndFormatsDuration() = runBlocking {
        val track = repository.searchTracksContains("sterday").single()
        assertEquals(1L, track.id)
        assertEquals("02:05", track.trackTime)
        assertEquals(track, repository.loadTrackDetail(track.id))
    }

    @Test
    fun searchWithoutMatchesReturnsEmptyList() = runBlocking {
        assertTrue(repository.searchTracksContains("no such title").isEmpty())
    }
}
