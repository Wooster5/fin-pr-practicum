package com.example.sprint3.ui.search

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForwardIos
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.sprint3.R
import com.example.sprint3.domain.model.Track
import com.example.sprint3.presentation.SearchState
import com.example.sprint3.presentation.SearchViewModel

@Composable
fun SearchScreen(
    searchViewModel: SearchViewModel,
    onTrackClick: (Track) -> Unit,
    onBackClick: () -> Unit,
) {
    val state by searchViewModel.state.collectAsStateWithLifecycle()
    var query by rememberSaveable { mutableStateOf("") }
    val focusManager = LocalFocusManager.current

    fun submitQuery() {
        if (query.isNotBlank()) {
            searchViewModel.searchTracks(query)
            focusManager.clearFocus()
        }
    }

    Column(Modifier.fillMaxSize().statusBarsPadding()) {
        TrackScreenHeader(stringResource(R.string.search_title), onBackClick)
        OutlinedTextField(
            value = query,
            onValueChange = { query = it },
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
            singleLine = true,
            shape = RoundedCornerShape(8.dp),
            placeholder = { Text(stringResource(R.string.search_placeholder)) },
            leadingIcon = {
                IconButton(onClick = ::submitQuery, enabled = query.isNotBlank()) {
                    Icon(Icons.Default.Search, stringResource(R.string.cd_search))
                }
            },
            trailingIcon = {
                if (query.isNotEmpty()) {
                    IconButton(onClick = {
                        query = ""
                        searchViewModel.clearSearch()
                    }) {
                        Icon(Icons.Default.Clear, stringResource(R.string.cd_clear))
                    }
                }
            },
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
            keyboardActions = KeyboardActions(onSearch = { submitQuery() }),
        )
        SearchResults(
            state = state,
            modifier = Modifier.weight(1f).fillMaxWidth().padding(top = 8.dp),
            onTrackClick = onTrackClick,
        )
    }
}

@Composable
private fun SearchResults(state: SearchState, modifier: Modifier, onTrackClick: (Track) -> Unit) {
    Box(modifier, contentAlignment = Alignment.Center) {
        when (state) {
            SearchState.Initial -> Text(stringResource(R.string.search_initial))
            SearchState.Searching -> CircularProgressIndicator()
            SearchState.Fail -> Text(stringResource(R.string.search_error))
            is SearchState.Success -> {
                if (state.tracks.isEmpty()) {
                    Text(stringResource(R.string.no_tracks_found))
                } else {
                    LazyColumn(Modifier.fillMaxSize()) {
                        items(state.tracks, key = { it.id }) { track ->
                            TrackListItem(track, onClick = { onTrackClick(track) })
                            HorizontalDivider(thickness = 0.5.dp)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun TrackListItem(track: Track, onClick: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth().clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            painterResource(R.drawable.ic_music),
            contentDescription = null,
            modifier = Modifier.size(44.dp),
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Column(Modifier.weight(1f)) {
            Text(track.trackName, maxLines = 1, overflow = TextOverflow.Ellipsis)
            Row(
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = track.artistName,
                    modifier = Modifier.weight(1f, fill = false),
                    style = MaterialTheme.typography.bodySmall,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Text("•", style = MaterialTheme.typography.bodySmall)
                Text(track.trackTime, style = MaterialTheme.typography.bodySmall)
            }
        }
        Icon(
            Icons.AutoMirrored.Filled.ArrowForwardIos,
            contentDescription = null,
            modifier = Modifier.size(16.dp),
        )
    }
}
