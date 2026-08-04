package com.example.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface SetlistDao {
    @Query("SELECT * FROM setlists ORDER BY createdAtTimestamp DESC")
    fun getAllSetlists(): Flow<List<Setlist>>

    @Query("SELECT * FROM setlists WHERE id = :id")
    fun getSetlistById(id: Int): Flow<Setlist?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSetlist(setlist: Setlist): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(setlists: List<Setlist>)

    @Update
    suspend fun updateSetlist(setlist: Setlist)

    @Delete
    suspend fun deleteSetlist(setlist: Setlist)

    @Query("SELECT COUNT(*) FROM setlists")
    suspend fun getSetlistCount(): Int
}
