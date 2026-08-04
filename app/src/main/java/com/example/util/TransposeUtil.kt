package com.example.util

object TransposeUtil {
    private val NOTES_FLAT = arrayOf("C", "Db", "D", "Eb", "E", "F", "Gb", "G", "Ab", "A", "Bb", "B")
    private val NOTES_SHARP = arrayOf("C", "C#", "D", "D#", "E", "F", "F#", "G", "G#", "A", "A#", "B")

    /**
     * Transposes a single key signature string (e.g., "Am", "F#m", "G Major", "C#")
     * by [semitones] (+1, -1, +2, etc.)
     */
    fun transposeKey(key: String, semitones: Int): String {
        if (key.isBlank() || semitones == 0) return key

        // Extract base root note (e.g., "C#", "Bb", "A") and suffix (e.g., "m", "maj7", " Minör")
        val rootRegex = Regex("^([A-G][#b]?)(\\s*.*)")
        val match = rootRegex.find(key.trim()) ?: return key

        val rootNote = match.groupValues[1]
        val suffix = match.groupValues[2]

        val transposedRoot = transposeSingleNote(rootNote, semitones)
        return "$transposedRoot$suffix"
    }

    /**
     * Transposes all chords found in a block of chord/tab text (e.g., "Am - F - G - C")
     */
    fun transposeChordsText(text: String, semitones: Int): String {
        if (text.isBlank() || semitones == 0) return text

        // Match chord patterns like Am, C#m7, Bbmaj7, F#/G, Dm7b5
        val chordRegex = Regex("\\b([A-G][#b]?)(m|maj|min|dim|aug|sus\\d*|add\\d*|\\d+)*(?=\\b|/|-|\\s|$)")

        return chordRegex.replace(text) { matchResult ->
            val root = matchResult.groupValues[1]
            val rest = matchResult.value.substring(root.length)
            val transposedRoot = transposeSingleNote(root, semitones)
            "$transposedRoot$rest"
        }
    }

    private fun transposeSingleNote(note: String, semitones: Int): String {
        var index = NOTES_SHARP.indexOf(note)
        if (index == -1) {
            index = NOTES_FLAT.indexOf(note)
        }
        if (index == -1) return note // Not a standard note name

        val newIndex = (index + semitones).mod(12)
        // Use sharp notation for transposed result unless original was flat
        val useFlat = note.contains("b")
        return if (useFlat) NOTES_FLAT[newIndex] else NOTES_SHARP[newIndex]
    }
}
