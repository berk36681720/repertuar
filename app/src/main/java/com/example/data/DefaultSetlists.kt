package com.example.data

object DefaultSetlists {
    fun getInitialSetlists(): List<Setlist> {
        return listOf(
            Setlist(
                title = "Yaz Festivali - Ana Sahne",
                eventDate = "22 Ağustos 2026",
                venueNote = "Mekan: Açık Hava Tiyatrosu • Süre: ~45 Dakika",
                songIdsCsv = "2,7,1,3", // Senden Daha Güzel, Ele Güne Karşı, Kum Gibi, Gülpembe
            ),
            Setlist(
                title = "Akustik Bar Programı (1. Set)",
                eventDate = "Cuma Gecesi 21:30",
                venueNote = "Mekan: Kadıköy Sahne • Akustik Gitar & Vokal",
                songIdsCsv = "1,3,7,6" // Kum Gibi, Gülpembe, Ele Güne Karşı, Dön Bak Dünyaya
            )
        )
    }
}
