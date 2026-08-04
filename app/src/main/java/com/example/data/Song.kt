package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "songs")
data class Song(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val artist: String,
    val instrument: String, // e.g. "Akustik Gitar", "Klasik Gitar", "Bağlama", "Piyano", "Ukulele", "Vokal"
    val masteryLevel: String, // "EZBERE" (5/5), "NOTAYLA" (4/5), "PRATIK_LAZIM" (3/5), "OGRENIYORUM" (2/5)
    val keySignature: String, // e.g. "Am", "Em", "G", "Dm", "C"
    val capoTuning: String = "", // e.g. "Kapo 2", "Standart", "Drop D"
    val tempoBpm: Int = 120,
    val timeSignature: String = "4/4", // e.g. "4/4", "2/4", "6/8", "9/8"
    val genre: String = "Pop", // e.g. "Anadolu Rock", "Pop", "Türk Halk Müziği", "Klasik Rock", "Jazz"
    val chordsOrTabs: String = "",
    val performanceTips: String = "",
    val notes: String = "",
    val isFavorite: Boolean = false,
    val lastPlayedTimestamp: Long = System.currentTimeMillis(),
    val playCount: Int = 0
)

enum class MasteryLevel(
    val code: String,
    val label: String,
    val description: String,
    val rating: Int
) {
    EZBERE("EZBERE", "Ezbere Biliyorum", "Sahnede / Anında Çalmaya Hazır", 5),
    NOTAYLA("NOTAYLA", "Akora / Notaya Bakarak", "Hızlıca Söz/Akor Görünce Çalınır", 4),
    PRATIK_LAZIM("PRATIK_LAZIM", "Pratik Lazım (Paslanmış)", "Tekrar Edilirse Hatırlanır", 3),
    OGRENIYORUM("OGRENIYORUM", "Öğrenim Aşamasında", "Çalışması Devam Ediyor", 2);

    companion object {
        fun fromCode(code: String): MasteryLevel {
            return entries.find { it.code.equals(code, ignoreCase = true) } ?: NOTAYLA
        }
    }
}
