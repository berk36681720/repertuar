package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "setlists")
data class Setlist(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String, // e.g., "Yaz Konseri - Ana Sahne", "Akustik Bar Programı"
    val eventDate: String = "", // e.g., "15 Ağustos 2026"
    val venueNote: String = "", // e.g., "Mekan: IF Performance Hall • 45 Dakika"
    val songIdsCsv: String = "", // Comma-separated song IDs, e.g., "1,3,5,2"
    val createdAtTimestamp: Long = System.currentTimeMillis()
) {
    fun getSongIdList(): List<Int> {
        if (songIdsCsv.isBlank()) return emptyList()
        return songIdsCsv.split(",")
            .mapNotNull { it.trim().toIntOrNull() }
    }

    companion object {
        fun createCsvFromIds(ids: List<Int>): String {
            return ids.joinToString(",")
        }
    }
}
