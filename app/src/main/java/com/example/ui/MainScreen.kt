package com.example.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Casino
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.LibraryMusic
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.QueueMusic
import androidx.compose.material.icons.outlined.Casino
import androidx.compose.material.icons.outlined.LibraryMusic
import androidx.compose.material.icons.outlined.QueueMusic
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarDefaults
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.AddEditSetlistDialog
import com.example.ui.components.AddEditSongDialog
import com.example.ui.components.SetlistLiveModeDialog
import com.example.ui.components.SongDetailDialog
import com.example.ui.screens.QuickPickScreen
import com.example.ui.screens.RepertoireListScreen
import com.example.ui.screens.SetlistListScreen
import com.example.ui.theme.RepertoireTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(
    viewModel: RepertoireViewModel = androidx.lifecycle.viewmodel.compose.viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    var selectedTab by remember { mutableIntStateOf(0) } // 0: Repertuarım, 1: Setlistler, 2: Ne Çalsam?

    RepertoireTheme(darkTheme = uiState.isDarkTheme) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        Text(
                            text = when (selectedTab) {
                                0 -> "Repertuarım"
                                1 -> "Konser & Sahne Setlistleri"
                                else -> "Pat Diye Ne Çalsam?"
                            },
                            fontWeight = FontWeight.Bold,
                            fontSize = 26.sp,
                            fontFamily = FontFamily.Serif,
                            letterSpacing = 0.3.sp,
                            modifier = Modifier.padding(vertical = 4.dp)
                        )
                    },
                    actions = {
                        IconButton(
                            onClick = viewModel::toggleDarkTheme,
                            modifier = Modifier.testTag("theme_toggle_button")
                        ) {
                            Icon(
                                imageVector = if (uiState.isDarkTheme) Icons.Filled.LightMode else Icons.Filled.DarkMode,
                                contentDescription = "Tema Değiştir",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.background,
                        titleContentColor = MaterialTheme.colorScheme.onBackground
                    )
                )
            },
            bottomBar = {
                NavigationBar(
                    modifier = Modifier.testTag("bottom_navigation_bar"),
                    containerColor = MaterialTheme.colorScheme.surface,
                    contentColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    tonalElevation = 8.dp,
                    windowInsets = NavigationBarDefaults.windowInsets
                ) {
                    // Tab 0: Repertuarım
                    NavigationBarItem(
                        selected = selectedTab == 0,
                        onClick = { selectedTab = 0 },
                        icon = {
                            Icon(
                                imageVector = if (selectedTab == 0) Icons.Filled.LibraryMusic else Icons.Outlined.LibraryMusic,
                                contentDescription = "Repertuarım"
                            )
                        },
                        label = { Text("Repertuarım") },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = MaterialTheme.colorScheme.primary,
                            selectedTextColor = MaterialTheme.colorScheme.primary,
                            indicatorColor = MaterialTheme.colorScheme.surfaceVariant,
                            unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f),
                            unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f)
                        ),
                        modifier = Modifier.testTag("repertoire_tab")
                    )

                    // Tab 1: Setlistler
                    NavigationBarItem(
                        selected = selectedTab == 1,
                        onClick = { selectedTab = 1 },
                        icon = {
                            Icon(
                                imageVector = if (selectedTab == 1) Icons.Filled.QueueMusic else Icons.Outlined.QueueMusic,
                                contentDescription = "Setlistler"
                            )
                        },
                        label = { Text("Setlistler") },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = MaterialTheme.colorScheme.primary,
                            selectedTextColor = MaterialTheme.colorScheme.primary,
                            indicatorColor = MaterialTheme.colorScheme.surfaceVariant,
                            unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f),
                            unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f)
                        ),
                        modifier = Modifier.testTag("setlists_tab")
                    )

                    // Tab 2: Ne Çalsam?
                    NavigationBarItem(
                        selected = selectedTab == 2,
                        onClick = { selectedTab = 2 },
                        icon = {
                            Icon(
                                imageVector = if (selectedTab == 2) Icons.Filled.Casino else Icons.Outlined.Casino,
                                contentDescription = "Rastgele Seç"
                            )
                        },
                        label = { Text("Ne Çalsam?") },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = MaterialTheme.colorScheme.primary,
                            selectedTextColor = MaterialTheme.colorScheme.primary,
                            indicatorColor = MaterialTheme.colorScheme.surfaceVariant,
                            unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f),
                            unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f)
                        ),
                        modifier = Modifier.testTag("quick_pick_tab")
                    )
                }
            }
        ) { paddingValues ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
            ) {
                when (selectedTab) {
                    0 -> RepertoireListScreen(
                        uiState = uiState,
                        onSearchQueryChanged = viewModel::onSearchQueryChanged,
                        onInstrumentSelected = viewModel::onInstrumentSelected,
                        onMasterySelected = viewModel::onMasterySelected,
                        onToggleFavoritesOnly = viewModel::toggleFavoritesOnly,
                        onToggleViewMode = viewModel::toggleViewMode,
                        onSongClick = viewModel::openSongDetail,
                        onToggleFavorite = viewModel::toggleFavorite,
                        onRecordPlayed = { song -> viewModel.recordSongPlayed(song.id) },
                        onAddSongClick = viewModel::openAddSong
                    )
                    1 -> SetlistListScreen(
                        uiState = uiState,
                        onCreateSetlistClick = viewModel::openCreateSetlist,
                        onEditSetlistClick = viewModel::openEditSetlist,
                        onDeleteSetlistClick = viewModel::deleteSetlist,
                        onStartLiveModeClick = viewModel::startSetlistLiveMode
                    )
                    2 -> QuickPickScreen(
                        uiState = uiState,
                        onSpinRandom = viewModel::pickRandomSong,
                        onOpenSongDetail = viewModel::openSongDetail
                    )
                }

                // Song Detail Dialog
                uiState.selectedSongForDetail?.let { song ->
                    SongDetailDialog(
                        song = song,
                        transposeSemitones = uiState.transposeSemitones,
                        onTransposeUp = viewModel::transposeUp,
                        onTransposeDown = viewModel::transposeDown,
                        onResetTranspose = viewModel::resetTranspose,
                        onRecordPlayed = { viewModel.recordSongPlayed(song.id) },
                        onToggleFavorite = { viewModel.toggleFavorite(song) },
                        onEdit = { viewModel.openEditSong(song) },
                        onDelete = { viewModel.deleteSong(song) },
                        onDismiss = viewModel::closeSongDetail
                    )
                }

                // Add/Edit Song Dialog (Wizard)
                if (uiState.isAddEditSheetOpen) {
                    AddEditSongDialog(
                        song = uiState.editingSong,
                        onSave = viewModel::saveSong,
                        onDismiss = viewModel::closeAddEditSheet
                    )
                }

                // Add/Edit Setlist Dialog
                if (uiState.isAddEditSetlistOpen) {
                    AddEditSetlistDialog(
                        setlist = uiState.editingSetlist,
                        allSongs = uiState.songs,
                        onSave = viewModel::saveSetlist,
                        onDismiss = viewModel::closeAddEditSetlist
                    )
                }

                // Setlist Live Mode (Stage Concert View)
                uiState.activeLiveSetlist?.let { activeSetlist ->
                    SetlistLiveModeDialog(
                        setlist = activeSetlist,
                        allSongs = uiState.songs,
                        currentSongIndex = uiState.liveSongIndex,
                        onPreviousSong = viewModel::previousLiveSong,
                        onNextSong = viewModel::nextLiveSong,
                        onRecordPlayed = { songId -> viewModel.recordSongPlayed(songId) },
                        onDismiss = viewModel::closeLiveSetlistMode
                    )
                }
            }
        }
    }
}
