package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.LibraryMusic
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.MasteryLevel
import com.example.data.Song
import com.example.ui.RepertoireUiState
import com.example.ui.components.CompactSongRow
import com.example.ui.components.SongCard
import com.example.ui.components.getInstrumentIcon

@Composable
fun RepertoireListScreen(
    uiState: RepertoireUiState,
    onSearchQueryChanged: (String) -> Unit,
    onInstrumentSelected: (String) -> Unit,
    onMasterySelected: (String) -> Unit,
    onToggleFavoritesOnly: () -> Unit,
    onToggleViewMode: () -> Unit,
    onSongClick: (Song) -> Unit,
    onToggleFavorite: (Song) -> Unit,
    onRecordPlayed: (Song) -> Unit,
    onAddSongClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val instrumentsList = listOf(
        "Tümü",
        "Akustik Gitar",
        "Klasik Gitar",
        "Elektro Gitar",
        "Bas Gitar",
        "Bağlama / Saz",
        "Piyano",
        "Ukulele",
        "Keman",
        "Ney / Flüt",
        "Klarnet",
        "Ud / Cümbüş",
        "Bateri / Davul",
        "Kanun",
        "Saksafon",
        "Vokal"
    )
    val masteryList = listOf("Tümü", MasteryLevel.EZBERE.code, MasteryLevel.NOTAYLA.code, MasteryLevel.PRATIK_LAZIM.code, MasteryLevel.OGRENIYORUM.code)

    val listState = rememberLazyListState()

    // Detect if user scrolled down into list
    val isScrolled by remember {
        derivedStateOf {
            listState.firstVisibleItemIndex > 0 || listState.firstVisibleItemScrollOffset > 30
        }
    }

    var forceShowSearch by remember { mutableStateOf(false) }

    // When scrolled, search bar shrinks/collapses unless search is active or manually triggered
    val isSearchExpanded = !isScrolled || forceShowSearch || uiState.searchQuery.isNotEmpty()

    Box(modifier = modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp)
        ) {
            Spacer(modifier = Modifier.height(4.dp))

            // iOS Apple Style Control Bar Row (Summary & View Switcher / Collapsed Search)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "${uiState.filteredSongs.size} Şarkı",
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp
                        )
                    )
                    val ezbereCount = uiState.songs.count { it.masteryLevel == MasteryLevel.EZBERE.code }
                    Text(
                        text = "$ezbereCount ezbere biliniyor",
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    )
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    // Small Search Icon Button (visible when search bar is collapsed on scroll)
                    if (!isSearchExpanded) {
                        Surface(
                            shape = CircleShape,
                            color = MaterialTheme.colorScheme.surfaceVariant,
                            modifier = Modifier
                                .clip(CircleShape)
                                .clickable { forceShowSearch = true }
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Search,
                                contentDescription = "Aramayı Aç",
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier
                                    .padding(8.dp)
                                    .size(20.dp)
                            )
                        }
                    }

                    // iOS View Mode Toggle Segmented Control Button (List vs Detailed Card)
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant,
                        border = androidx.compose.foundation.BorderStroke(
                            0.5.dp,
                            MaterialTheme.colorScheme.outline.copy(alpha = 0.3f)
                        ),
                        modifier = Modifier
                            .testTag("view_mode_toggle")
                            .clip(RoundedCornerShape(20.dp))
                            .clickable { onToggleViewMode() }
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = if (uiState.isCompactListView) Icons.Filled.List else Icons.Filled.GridView,
                                contentDescription = "Görünüm Modu",
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = if (uiState.isCompactListView) "Liste" else "Detaylı",
                                style = MaterialTheme.typography.labelMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            )
                        }
                    }
                }
            }

            // Animated Search Field (Collapses smoothly when scrolling up)
            AnimatedVisibility(
                visible = isSearchExpanded,
                enter = expandVertically() + fadeIn(),
                exit = shrinkVertically() + fadeOut()
            ) {
                Column {
                    Spacer(modifier = Modifier.height(6.dp))
                    OutlinedTextField(
                        value = uiState.searchQuery,
                        onValueChange = onSearchQueryChanged,
                        placeholder = { Text("Şarkı adı, sanatçı veya ipucu ara...", fontSize = 14.sp) },
                        leadingIcon = {
                            Icon(
                                Icons.Filled.Search,
                                contentDescription = "Ara",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        },
                        trailingIcon = {
                            if (uiState.searchQuery.isNotEmpty()) {
                                IconButton(onClick = { onSearchQueryChanged("") }) {
                                    Icon(Icons.Filled.Clear, contentDescription = "Temizle")
                                }
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("search_input"),
                        singleLine = true,
                        shape = RoundedCornerShape(20.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // iOS-Style Minimal Filter Chips (Horizontal Scroll)
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                item {
                    FilterChip(
                        selected = uiState.showFavoritesOnly,
                        onClick = onToggleFavoritesOnly,
                        label = { Text("Favoriler", fontSize = 12.sp) },
                        leadingIcon = {
                            Icon(
                                if (uiState.showFavoritesOnly) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                                contentDescription = "Favori Filtre",
                                modifier = Modifier.size(14.dp)
                            )
                        },
                        shape = RoundedCornerShape(16.dp),
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                            selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    )
                }

                items(instrumentsList) { inst ->
                    FilterChip(
                        selected = uiState.selectedInstrument.equals(inst, ignoreCase = true),
                        onClick = { onInstrumentSelected(inst) },
                        label = {
                            Text(if (inst == "Tümü") "Tüm Enstrümanlar" else inst, fontSize = 12.sp)
                        },
                        leadingIcon = if (inst != "Tümü") {
                            {
                                Icon(
                                    imageVector = getInstrumentIcon(inst),
                                    contentDescription = inst,
                                    modifier = Modifier.size(14.dp)
                                )
                            }
                        } else null,
                        shape = RoundedCornerShape(16.dp)
                    )
                }
            }

            // Mastery Filter Row
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(top = 2.dp)
            ) {
                items(masteryList) { code ->
                    val label = if (code == "Tümü") "Tüm Seviyeler" else MasteryLevel.fromCode(code).label
                    FilterChip(
                        selected = uiState.selectedMastery.equals(code, ignoreCase = true),
                        onClick = { onMasterySelected(code) },
                        label = { Text(label, fontSize = 12.sp) },
                        shape = RoundedCornerShape(16.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Song List
            if (uiState.filteredSongs.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(32.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(
                            imageVector = Icons.Filled.LibraryMusic,
                            contentDescription = "Şarkı Yok",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f),
                            modifier = Modifier.size(52.dp)
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = if (uiState.songs.isEmpty()) "Henüz şarkı eklenmedi" else "Sonuç bulunamadı",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "Sağ alttaki + butonuna basarak yeni şarkı ekleyebilirsiniz.",
                            style = MaterialTheme.typography.bodyMedium.copy(
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        )
                    }
                }
            } else {
                LazyColumn(
                    state = listState,
                    modifier = Modifier
                        .fillMaxSize()
                        .testTag("song_list"),
                    contentPadding = PaddingValues(bottom = 88.dp),
                    verticalArrangement = Arrangement.spacedBy(if (uiState.isCompactListView) 8.dp else 12.dp)
                ) {
                    items(
                        items = uiState.filteredSongs,
                        key = { it.id }
                    ) { song ->
                        if (uiState.isCompactListView) {
                            // Minimalist iOS Compact Row: Ton, Şarkı title & artist, Çalabilme Düzeyi
                            CompactSongRow(
                                song = song,
                                onClick = { onSongClick(song) },
                                onToggleFavorite = { onToggleFavorite(song) }
                            )
                        } else {
                            // Detailed Card
                            SongCard(
                                song = song,
                                onClick = { onSongClick(song) },
                                onToggleFavorite = { onToggleFavorite(song) },
                                onRecordPlayed = { onRecordPlayed(song) }
                            )
                        }
                    }
                }
            }
        }

        // Floating Action Button to Add New Song
        FloatingActionButton(
            onClick = onAddSongClick,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(24.dp)
                .testTag("add_song_fab"),
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary,
            shape = CircleShape
        ) {
            Icon(Icons.Filled.Add, contentDescription = "Şarkı Ekle")
        }
    }
}
