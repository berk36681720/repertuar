package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.AppDatabase
import com.example.data.MasteryLevel
import com.example.data.Setlist
import com.example.data.Song
import com.example.data.SongRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class RepertoireUiState(
    val songs: List<Song> = emptyList(),
    val filteredSongs: List<Song> = emptyList(),
    val setlists: List<Setlist> = emptyList(),
    val searchQuery: String = "",
    val selectedInstrument: String = "Tümü",
    val selectedMastery: String = "Tümü",
    val selectedGenre: String = "Tümü",
    val showFavoritesOnly: Boolean = false,
    val selectedSongForDetail: Song? = null,
    val transposeSemitones: Int = 0,
    val randomPickedSong: Song? = null,
    val isSpinningRandom: Boolean = false,
    val isAddEditSheetOpen: Boolean = false,
    val editingSong: Song? = null,
    val isAddEditSetlistOpen: Boolean = false,
    val editingSetlist: Setlist? = null,
    val activeLiveSetlist: Setlist? = null,
    val liveSongIndex: Int = 0,
    val isCompactListView: Boolean = false,
    val isDarkTheme: Boolean = true
)

class RepertoireViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: SongRepository

    private val _searchQuery = MutableStateFlow("")
    private val _selectedInstrument = MutableStateFlow("Tümü")
    private val _selectedMastery = MutableStateFlow("Tümü")
    private val _selectedGenre = MutableStateFlow("Tümü")
    private val _showFavoritesOnly = MutableStateFlow(false)

    private val _selectedSongForDetail = MutableStateFlow<Song?>(null)
    private val _transposeSemitones = MutableStateFlow(0)

    private val _randomPickedSong = MutableStateFlow<Song?>(null)
    private val _isSpinningRandom = MutableStateFlow(false)

    private val _isAddEditSheetOpen = MutableStateFlow(false)
    private val _editingSong = MutableStateFlow<Song?>(null)

    // Setlist flows
    private val _isAddEditSetlistOpen = MutableStateFlow(false)
    private val _editingSetlist = MutableStateFlow<Setlist?>(null)
    private val _activeLiveSetlist = MutableStateFlow<Setlist?>(null)
    private val _liveSongIndex = MutableStateFlow(0)
    private val _isCompactListView = MutableStateFlow(false)
    private val _isDarkTheme = MutableStateFlow(true)

    init {
        val database = AppDatabase.getDatabase(application, viewModelScope)
        repository = SongRepository(database.songDao(), database.setlistDao())
    }

    val uiState: StateFlow<RepertoireUiState> = combine(
        combine(
            repository.allSongs,
            repository.allSetlists,
            _searchQuery,
            _selectedInstrument,
            _selectedMastery
        ) { songs, setlists, query, inst, mastery ->
            Tuple5(songs, setlists, query, inst, mastery)
        },
        combine(
            _selectedGenre,
            _showFavoritesOnly,
            _selectedSongForDetail,
            _transposeSemitones,
            _randomPickedSong
        ) { genre, favs, detail, transpose, random ->
            Tuple5(genre, favs, detail, transpose, random)
        },
        combine(
            _isSpinningRandom,
            _isAddEditSheetOpen,
            _editingSong,
            _isAddEditSetlistOpen,
            _editingSetlist
        ) { spinning, addEditOpen, editingSong, setlistOpen, editingSetlist ->
            Tuple5(spinning, addEditOpen, editingSong, setlistOpen, editingSetlist)
        },
        combine(
            _activeLiveSetlist,
            _liveSongIndex,
            _isCompactListView,
            _isDarkTheme
        ) { liveSetlist, liveIndex, isCompact, isDark ->
            Tuple4(liveSetlist, liveIndex, isCompact, isDark)
        }
    ) { (allSongs, allSetlists, query, instrument, mastery),
        (genre, favoritesOnly, detailSong, semitones, randomSong),
        (isSpinning, isAddEditOpen, editingSong, isAddEditSetlistOpen, editingSetlist),
        (activeLiveSetlist, liveSongIndex, isCompact, isDark) ->

        val filtered = allSongs.filter { song ->
            val matchesQuery = query.isBlank() ||
                    song.title.contains(query, ignoreCase = true) ||
                    song.artist.contains(query, ignoreCase = true) ||
                    song.notes.contains(query, ignoreCase = true) ||
                    song.performanceTips.contains(query, ignoreCase = true)

            val matchesInstrument = instrument == "Tümü" || song.instrument.equals(instrument, ignoreCase = true)
            val matchesMastery = mastery == "Tümü" || song.masteryLevel.equals(mastery, ignoreCase = true)
            val matchesGenre = genre == "Tümü" || song.genre.equals(genre, ignoreCase = true)
            val matchesFavorite = !favoritesOnly || song.isFavorite

            matchesQuery && matchesInstrument && matchesMastery && matchesGenre && matchesFavorite
        }

        RepertoireUiState(
            songs = allSongs,
            filteredSongs = filtered,
            setlists = allSetlists,
            searchQuery = query,
            selectedInstrument = instrument,
            selectedMastery = mastery,
            selectedGenre = genre,
            showFavoritesOnly = favoritesOnly,
            selectedSongForDetail = detailSong,
            transposeSemitones = semitones,
            randomPickedSong = randomSong,
            isSpinningRandom = isSpinning,
            isAddEditSheetOpen = isAddEditOpen,
            editingSong = editingSong,
            isAddEditSetlistOpen = isAddEditSetlistOpen,
            editingSetlist = editingSetlist,
            activeLiveSetlist = activeLiveSetlist,
            liveSongIndex = liveSongIndex,
            isCompactListView = isCompact,
            isDarkTheme = isDark
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = RepertoireUiState()
    )

    fun toggleViewMode() {
        _isCompactListView.value = !_isCompactListView.value
    }

    fun toggleDarkTheme() {
        _isDarkTheme.value = !_isDarkTheme.value
    }

    fun onSearchQueryChanged(query: String) {
        _searchQuery.value = query
    }

    fun onInstrumentSelected(instrument: String) {
        _selectedInstrument.value = instrument
    }

    fun onMasterySelected(mastery: String) {
        _selectedMastery.value = mastery
    }

    fun onGenreSelected(genre: String) {
        _selectedGenre.value = genre
    }

    fun toggleFavoritesOnly() {
        _showFavoritesOnly.value = !_showFavoritesOnly.value
    }

    fun openSongDetail(song: Song) {
        _selectedSongForDetail.value = song
        _transposeSemitones.value = 0
    }

    fun closeSongDetail() {
        _selectedSongForDetail.value = null
        _transposeSemitones.value = 0
    }

    fun transposeUp() {
        _transposeSemitones.value += 1
    }

    fun transposeDown() {
        _transposeSemitones.value -= 1
    }

    fun resetTranspose() {
        _transposeSemitones.value = 0
    }

    fun recordSongPlayed(songId: Int) {
        viewModelScope.launch {
            repository.recordPlayed(songId)
            _selectedSongForDetail.value?.let { current ->
                if (current.id == songId) {
                    _selectedSongForDetail.value = current.copy(
                        playCount = current.playCount + 1,
                        lastPlayedTimestamp = System.currentTimeMillis()
                    )
                }
            }
        }
    }

    fun toggleFavorite(song: Song) {
        viewModelScope.launch {
            repository.toggleFavorite(song.id, !song.isFavorite)
            _selectedSongForDetail.value?.let { current ->
                if (current.id == song.id) {
                    _selectedSongForDetail.value = current.copy(isFavorite = !current.isFavorite)
                }
            }
        }
    }

    fun pickRandomSong(instrumentFilter: String = "Tümü", masteryOnlyEzbere: Boolean = false) {
        viewModelScope.launch {
            _isSpinningRandom.value = true
            kotlinx.coroutines.delay(600)

            val all = uiState.value.songs
            val pool = all.filter { song ->
                val matchInst = instrumentFilter == "Tümü" || song.instrument.equals(instrumentFilter, ignoreCase = true)
                val matchMastery = !masteryOnlyEzbere || song.masteryLevel == MasteryLevel.EZBERE.code
                matchInst && matchMastery
            }.ifEmpty { all }

            _randomPickedSong.value = pool.randomOrNull()
            _isSpinningRandom.value = false
        }
    }

    fun openAddSong() {
        _editingSong.value = null
        _isAddEditSheetOpen.value = true
    }

    fun openEditSong(song: Song) {
        _editingSong.value = song
        _isAddEditSheetOpen.value = true
    }

    fun closeAddEditSheet() {
        _isAddEditSheetOpen.value = false
        _editingSong.value = null
    }

    fun saveSong(
        title: String,
        artist: String,
        instrument: String,
        masteryLevel: String,
        keySignature: String,
        capoTuning: String,
        tempoBpm: Int,
        timeSignature: String,
        genre: String,
        chordsOrTabs: String,
        performanceTips: String,
        notes: String
    ) {
        viewModelScope.launch {
            val existing = _editingSong.value
            val songToSave = if (existing != null) {
                existing.copy(
                    title = title,
                    artist = artist,
                    instrument = instrument,
                    masteryLevel = masteryLevel,
                    keySignature = keySignature,
                    capoTuning = capoTuning,
                    tempoBpm = tempoBpm,
                    timeSignature = timeSignature,
                    genre = genre,
                    chordsOrTabs = chordsOrTabs,
                    performanceTips = performanceTips,
                    notes = notes
                )
            } else {
                Song(
                    title = title,
                    artist = artist,
                    instrument = instrument,
                    masteryLevel = masteryLevel,
                    keySignature = keySignature,
                    capoTuning = capoTuning,
                    tempoBpm = tempoBpm,
                    timeSignature = timeSignature,
                    genre = genre,
                    chordsOrTabs = chordsOrTabs,
                    performanceTips = performanceTips,
                    notes = notes
                )
            }

            if (existing != null) {
                repository.updateSong(songToSave)
                if (_selectedSongForDetail.value?.id == existing.id) {
                    _selectedSongForDetail.value = songToSave
                }
            } else {
                repository.insertSong(songToSave)
            }

            closeAddEditSheet()
        }
    }

    fun deleteSong(song: Song) {
        viewModelScope.launch {
            repository.deleteSong(song)
            if (_selectedSongForDetail.value?.id == song.id) {
                _selectedSongForDetail.value = null
            }
        }
    }

    // Setlist actions
    fun openCreateSetlist() {
        _editingSetlist.value = null
        _isAddEditSetlistOpen.value = true
    }

    fun openEditSetlist(setlist: Setlist) {
        _editingSetlist.value = setlist
        _isAddEditSetlistOpen.value = true
    }

    fun closeAddEditSetlist() {
        _isAddEditSetlistOpen.value = false
        _editingSetlist.value = null
    }

    fun saveSetlist(
        title: String,
        eventDate: String,
        venueNote: String,
        songIds: List<Int>
    ) {
        viewModelScope.launch {
            val existing = _editingSetlist.value
            val csv = Setlist.createCsvFromIds(songIds)

            if (existing != null) {
                val updated = existing.copy(
                    title = title,
                    eventDate = eventDate,
                    venueNote = venueNote,
                    songIdsCsv = csv
                )
                repository.updateSetlist(updated)
            } else {
                val newSetlist = Setlist(
                    title = title,
                    eventDate = eventDate,
                    venueNote = venueNote,
                    songIdsCsv = csv
                )
                repository.insertSetlist(newSetlist)
            }

            closeAddEditSetlist()
        }
    }

    fun deleteSetlist(setlist: Setlist) {
        viewModelScope.launch {
            repository.deleteSetlist(setlist)
            if (_activeLiveSetlist.value?.id == setlist.id) {
                _activeLiveSetlist.value = null
            }
        }
    }

    fun startSetlistLiveMode(setlist: Setlist) {
        _activeLiveSetlist.value = setlist
        _liveSongIndex.value = 0
    }

    fun nextLiveSong() {
        val currentSetlist = _activeLiveSetlist.value ?: return
        val count = currentSetlist.getSongIdList().size
        if (_liveSongIndex.value < count - 1) {
            _liveSongIndex.value += 1
        }
    }

    fun previousLiveSong() {
        if (_liveSongIndex.value > 0) {
            _liveSongIndex.value -= 1
        }
    }

    fun closeLiveSetlistMode() {
        _activeLiveSetlist.value = null
        _liveSongIndex.value = 0
    }
}

// Tuple helper classes for state combination
private data class Tuple5<A, B, C, D, E>(
    val a: A, val b: B, val c: C, val d: D, val e: E
)

private data class Tuple4<A, B, C, D>(
    val a: A, val b: B, val c: C, val d: D
)
