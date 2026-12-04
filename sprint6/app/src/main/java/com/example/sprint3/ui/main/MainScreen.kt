package com.example.sprint3.ui.main

import com.example.sprint3.R

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun MainScreen(
    onSearchClick: () -> Unit,
    onSettingsClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .statusBarsPadding()
    ) {
        // Верхняя панель
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
                .background(Color(0xFF3975E8))
                .padding(horizontal = 12.dp),
            contentAlignment = Alignment.CenterStart
        ) {
            Text(
                text = stringResource(R.string.app_name),
                color = Color.White,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium
            )
        }

        MainMenuItem(
            icon = "⌕",
            title = stringResource(R.string.menu_search),
            onClick = onSearchClick
        )

        MainMenuItem(
            icon = "▤",
            title = stringResource(R.string.menu_playlists),
            onClick = {}
        )

        MainMenuItem(
            icon = "♡",
            title = stringResource(R.string.menu_favorites),
            onClick = {}
        )

        MainMenuItem(
            icon = "⚙",
            title = stringResource(R.string.menu_settings),
            onClick = onSettingsClick
        )
    }
}

@Composable
private fun MainMenuItem(
    icon: String,
    title: String,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(48.dp)
            .clickable(onClick = onClick)
            .padding(horizontal = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(icon, fontSize = 20.sp)
        Spacer(modifier = Modifier.width(8.dp))
        Text(title, fontSize = 14.sp)
        Spacer(modifier = Modifier.weight(1f))
        Text("›", fontSize = 24.sp, color = Color.LightGray)
    }
}
