package com.example.ui.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.LibraryMusic
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.Notes
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.data.MasteryLevel
import com.example.data.Song

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AddEditSongDialog(
    song: Song?,
    onSave: (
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
    ) -> Unit,
    onDismiss: () -> Unit
) {
    var currentStep by remember { mutableIntStateOf(1) } // 1, 2, 3, 4

    var title by remember { mutableStateOf(song?.title ?: "") }
    var artist by remember { mutableStateOf(song?.artist ?: "") }
    var instrument by remember { mutableStateOf(song?.instrument ?: "Akustik Gitar") }
    var masteryLevel by remember { mutableStateOf(song?.masteryLevel ?: MasteryLevel.EZBERE.code) }
    var keySignature by remember { mutableStateOf(song?.keySignature ?: "Am") }
    var capoTuning by remember { mutableStateOf(song?.capoTuning ?: "") }
    var tempoBpm by remember { mutableIntStateOf(song?.tempoBpm ?: 120) }
    var timeSignature by remember { mutableStateOf(song?.timeSignature ?: "4/4") }
    var genre by remember { mutableStateOf(song?.genre ?: "Pop") }
    var chordsOrTabs by remember { mutableStateOf(song?.chordsOrTabs ?: "") }
    var performanceTips by remember { mutableStateOf(song?.performanceTips ?: "") }
    var notes by remember { mutableStateOf(song?.notes ?: "") }

    var isError by remember { mutableStateOf(false) }

    val instrumentsList = listOf(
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
    val genresList = listOf("Anadolu Rock", "Rock", "Pop", "Türk Halk Müziği", "Jazz", "Klasik", "Metal")

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth(0.95f)
                .fillMaxHeight(0.92f)
                .clip(RoundedCornerShape(24.dp))
                .testTag("add_edit_song_dialog"),
            color = MaterialTheme.colorScheme.background
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
            ) {
                // Header & Wizard Step Indicator
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = if (song == null) "Şarkı Ekleme Sihirbazı" else "Şarkıyı Düzenle",
                            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
                        )
                        Text(
                            text = "Adım $currentStep / 4: ${
                                when (currentStep) {
                                    1 -> "Temel Bilgiler"
                                    2 -> "Ton & Akort"
                                    3 -> "Zorluk & Hazırlık"
                                    else -> "İpuçları & Akorlar"
                                }
                            }",
                            style = MaterialTheme.typography.labelLarge.copy(
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.SemiBold
                            )
                        )
                    }

                    IconButton(onClick = onDismiss, modifier = Modifier.testTag("close_add_edit_button")) {
                        Icon(Icons.Filled.Close, contentDescription = "Kapat")
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Progress Bar
                LinearProgressIndicator(
                    progress = { currentStep / 4f },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp)
                        .clip(RoundedCornerShape(3.dp)),
                    color = MaterialTheme.colorScheme.primary,
                    trackColor = MaterialTheme.colorScheme.surfaceVariant
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Scrollable Wizard Body Content
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                ) {
                    AnimatedContent(
                        targetState = currentStep,
                        transitionSpec = { fadeIn() togetherWith fadeOut() },
                        label = "WizardStepTransition"
                    ) { step ->
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .verticalScroll(rememberScrollState()),
                            verticalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            when (step) {
                                1 -> {
                                    // STEP 1: Basic Info
                                    Text(
                                        text = "1. Şarkı ve Sanatçı Bilgileri",
                                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                                    )

                                    OutlinedTextField(
                                        value = title,
                                        onValueChange = {
                                            title = it
                                            isError = false
                                        },
                                        label = { Text("Şarkı Adı *") },
                                        placeholder = { Text("örn. Akdeniz Akşamları") },
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .testTag("song_title_input"),
                                        isError = isError,
                                        singleLine = true
                                    )

                                    OutlinedTextField(
                                        value = artist,
                                        onValueChange = { artist = it },
                                        label = { Text("Sanatçı / Grup / Besteci") },
                                        placeholder = { Text("örn. Haluk Levent") },
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .testTag("song_artist_input"),
                                        singleLine = true
                                    )

                                    Text(
                                        text = "Çalınacak Enstrüman",
                                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold)
                                    )
                                    FlowRow(
                                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                                        verticalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        instrumentsList.forEach { inst ->
                                            FilterChip(
                                                selected = instrument.equals(inst, ignoreCase = true),
                                                onClick = { instrument = inst },
                                                label = { Text(inst) },
                                                leadingIcon = {
                                                    Icon(
                                                        imageVector = getInstrumentIcon(inst),
                                                        contentDescription = inst,
                                                        modifier = Modifier.size(16.dp)
                                                    )
                                                }
                                            )
                                        }
                                    }

                                    Text(
                                        text = "Müzik Türü",
                                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold)
                                    )
                                    FlowRow(
                                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                                        verticalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        genresList.forEach { g ->
                                            FilterChip(
                                                selected = genre.equals(g, ignoreCase = true),
                                                onClick = { genre = g },
                                                label = { Text(g) }
                                            )
                                        }
                                    }
                                }

                                2 -> {
                                    // STEP 2: Key & Tuning Details
                                    Text(
                                        text = "2. Ton, Akort ve Ritim Detayları",
                                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                                    )

                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                                    ) {
                                        OutlinedTextField(
                                            value = keySignature,
                                            onValueChange = { keySignature = it },
                                            label = { Text("Orijinal Ton (Key)") },
                                            modifier = Modifier
                                                .weight(1f)
                                                .testTag("song_key_input"),
                                            placeholder = { Text("örn. Am, Em, G") },
                                            singleLine = true
                                        )

                                        OutlinedTextField(
                                            value = capoTuning,
                                            onValueChange = { capoTuning = it },
                                            label = { Text("Kapo / Akort") },
                                            modifier = Modifier
                                                .weight(1f)
                                                .testTag("song_capo_input"),
                                            placeholder = { Text("örn. Kapo 2, Drop D") },
                                            singleLine = true
                                        )
                                    }

                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                                    ) {
                                        OutlinedTextField(
                                            value = timeSignature,
                                            onValueChange = { timeSignature = it },
                                            label = { Text("Ritim / Ölçü") },
                                            modifier = Modifier.weight(1f),
                                            placeholder = { Text("4/4, 2/4, 6/8") },
                                            singleLine = true
                                        )

                                        OutlinedTextField(
                                            value = tempoBpm.toString(),
                                            onValueChange = { tempoBpm = it.toIntOrNull() ?: 120 },
                                            label = { Text("Tempo (BPM)") },
                                            modifier = Modifier.weight(1f),
                                            singleLine = true
                                        )
                                    }
                                }

                                3 -> {
                                    // STEP 3: Mastery Level / Difficulty
                                    Text(
                                        text = "3. Hazırlık & Zorluk Seviyesi",
                                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                                    )
                                    Text(
                                        text = "Bu şarkıyı sahnede veya arkadaş ortamında nasıl çalıyorsunuz?",
                                        style = MaterialTheme.typography.bodySmall.copy(
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    )

                                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                        MasteryLevel.entries.forEach { level ->
                                            Surface(
                                                color = if (masteryLevel == level.code)
                                                    MaterialTheme.colorScheme.primaryContainer
                                                else
                                                    MaterialTheme.colorScheme.surfaceVariant,
                                                shape = RoundedCornerShape(12.dp),
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .clip(RoundedCornerShape(12.dp))
                                            ) {
                                                Row(
                                                    verticalAlignment = Alignment.CenterVertically,
                                                    modifier = Modifier.padding(12.dp)
                                                ) {
                                                    RadioButton(
                                                        selected = masteryLevel == level.code,
                                                        onClick = { masteryLevel = level.code }
                                                    )
                                                    Spacer(modifier = Modifier.width(8.dp))
                                                    Column {
                                                        Text(
                                                            text = level.label,
                                                            style = MaterialTheme.typography.bodyLarge.copy(
                                                                fontWeight = FontWeight.Bold
                                                            )
                                                        )
                                                        Text(
                                                            text = level.description,
                                                            style = MaterialTheme.typography.bodySmall.copy(
                                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                                            )
                                                        )
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }

                                4 -> {
                                    // STEP 4: Tips, Notes & Chords
                                    Text(
                                        text = "4. Performans İpuçları & Akorlar",
                                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                                    )

                                    OutlinedTextField(
                                        value = performanceTips,
                                        onValueChange = { performanceTips = it },
                                        label = { Text("Performans & Sahne İpuçları") },
                                        placeholder = { Text("Girişte soloda 3. perdeden başla, nakaratta ritmi sertleştir.") },
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(100.dp)
                                            .testTag("song_tips_input"),
                                        leadingIcon = {
                                            Icon(Icons.Filled.Lightbulb, contentDescription = "İpucu")
                                        }
                                    )

                                    OutlinedTextField(
                                        value = notes,
                                        onValueChange = { notes = it },
                                        label = { Text("Kişisel Notlar") },
                                        placeholder = { Text("Ton ses aralığıma tam uyuyor, ritmi 120 BPM tam ideal.") },
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(90.dp)
                                            .testTag("song_notes_input"),
                                        leadingIcon = {
                                            Icon(Icons.Filled.Notes, contentDescription = "Notlar")
                                        }
                                    )

                                    OutlinedTextField(
                                        value = chordsOrTabs,
                                        onValueChange = { chordsOrTabs = it },
                                        label = { Text("Akorlar / Tab / Şarkı Sözleri") },
                                        placeholder = { Text("Intro: Am - F - G - C\nVerse: Am - Dm...") },
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(130.dp)
                                            .testTag("song_chords_input")
                                    )
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Navigation Footer Controls (Geri / İleri / Kaydet)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (currentStep > 1) {
                        OutlinedButton(
                            onClick = { currentStep-- },
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Icon(Icons.Filled.ArrowBack, contentDescription = "Geri")
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Geri")
                        }
                    } else {
                        Spacer(modifier = Modifier.width(1.dp))
                    }

                    if (currentStep < 4) {
                        Button(
                            onClick = {
                                if (currentStep == 1 && title.isBlank()) {
                                    isError = true
                                } else {
                                    currentStep++
                                }
                            },
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text("İleri", fontWeight = FontWeight.Bold)
                            Spacer(modifier = Modifier.width(6.dp))
                            Icon(Icons.Filled.ArrowForward, contentDescription = "İleri")
                        }
                    } else {
                        Button(
                            onClick = {
                                if (title.isBlank()) {
                                    currentStep = 1
                                    isError = true
                                } else {
                                    onSave(
                                        title,
                                        artist.ifBlank { "Anonim" },
                                        instrument,
                                        masteryLevel,
                                        keySignature.ifBlank { "C" },
                                        capoTuning,
                                        tempoBpm,
                                        timeSignature,
                                        genre,
                                        chordsOrTabs,
                                        performanceTips,
                                        notes
                                    )
                                }
                            },
                            modifier = Modifier.testTag("save_song_button"),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Icon(Icons.Filled.Check, contentDescription = "Kaydet")
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Kaydet", fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}
