package com.example.data

import kotlinx.coroutines.flow.Flow

class SongRepository(
    private val songDao: SongDao,
    private val setlistDao: SetlistDao
) {
    val allSongs: Flow<List<Song>> = songDao.getAllSongs()
    val allSetlists: Flow<List<Setlist>> = setlistDao.getAllSetlists()

    fun getSongById(id: Int): Flow<Song?> = songDao.getSongById(id)
    fun getSetlistById(id: Int): Flow<Setlist?> = setlistDao.getSetlistById(id)

    suspend fun insertSong(song: Song): Long = songDao.insertSong(song)
    suspend fun updateSong(song: Song) = songDao.updateSong(song)
    suspend fun deleteSong(song: Song) = songDao.deleteSong(song)

    suspend fun recordPlayed(id: Int) = songDao.recordPlayed(id)
    suspend fun toggleFavorite(id: Int, isFavorite: Boolean) = songDao.toggleFavorite(id, isFavorite)

    suspend fun insertSetlist(setlist: Setlist): Long = setlistDao.insertSetlist(setlist)
    suspend fun updateSetlist(setlist: Setlist) = setlistDao.updateSetlist(setlist)
    suspend fun deleteSetlist(setlist: Setlist) = setlistDao.deleteSetlist(setlist)
}
