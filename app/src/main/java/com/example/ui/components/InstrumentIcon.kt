package com.example.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Album
import androidx.compose.material.icons.filled.AudioFile
import androidx.compose.material.icons.filled.GraphicEq
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.Piano
import androidx.compose.material.icons.filled.QueueMusic
import androidx.compose.material.icons.filled.Radio
import androidx.compose.ui.graphics.vector.ImageVector

fun getInstrumentIcon(instrument: String): ImageVector {
    return when {
        instrument.contains("Gitar", ignoreCase = true) -> Icons.Filled.MusicNote
        instrument.contains("Bağlama", ignoreCase = true) || instrument.contains("Saz", ignoreCase = true) -> Icons.Filled.GraphicEq
        instrument.contains("Piyano", ignoreCase = true) || instrument.contains("Org", ignoreCase = true) -> Icons.Filled.Piano
        instrument.contains("Vokal", ignoreCase = true) -> Icons.Filled.Mic
        instrument.contains("Keman", ignoreCase = true) -> Icons.Filled.AudioFile
        instrument.contains("Ukulele", ignoreCase = true) -> Icons.Filled.MusicNote
        instrument.contains("Bateri", ignoreCase = true) || instrument.contains("Davul", ignoreCase = true) -> Icons.Filled.Radio
        instrument.contains("Flüt", ignoreCase = true) || instrument.contains("Ney", ignoreCase = true) || instrument.contains("Klarnet", ignoreCase = true) || instrument.contains("Saksafon", ignoreCase = true) -> Icons.Filled.QueueMusic
        else -> Icons.Filled.Album
    }
}

