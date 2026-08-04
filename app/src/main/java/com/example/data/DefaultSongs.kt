package com.example.data

object DefaultSongs {
    fun getInitialSongs(): List<Song> {
        return listOf(
            Song(
                title = "Kum Gibi",
                artist = "Ahmet Kaya",
                instrument = "Akustik Gitar",
                masteryLevel = "EZBERE",
                keySignature = "Am",
                capoTuning = "Kapo 2. Perde",
                tempoBpm = 95,
                timeSignature = "4/4",
                genre = "Anadolu Rock",
                chordsOrTabs = """
[Intro]
Am - F - G - Am (2x)

[Verse 1]
Am                  F
Martılar ağlardı çöplüklerde
G                    Am
Biz seninle gülüşürdük
Am                  Dm
Şehrin sokakları dar gelirdi
G                   Am
Dünyayı yakasımız gelirdi

[Chorus]
Am                  F
Sana şiirler okuyacağım
G                  Am
Sonra kum gibi akıp gideceğim
                """.trimIndent(),
                performanceTips = "Girişte arpej (p-i-m-a-m-i) ritmi ile gir. Nakaratta ritmi 4/4 yavaş pop ritmine yükselt. Ses tonu yükseldiğinde 2. kıtada vokale es ver.",
                notes = "Kapo 2 takınca ses aralığıma çok uygun oluyor. Arkadaş ortamında istek şarkı gelirse her zaman tutar.",
                isFavorite = true,
                playCount = 12
            ),
            Song(
                title = "Senden Daha Güzel",
                artist = "Duman",
                instrument = "Elektro Gitar",
                masteryLevel = "EZBERE",
                keySignature = "Em",
                capoTuning = "Standart (EADGBE)",
                tempoBpm = 132,
                timeSignature = "4/4",
                genre = "Rock",
                chordsOrTabs = """
[Intro Riff]
Em - G - C - D (Güç Akorları / Power Chords)

[Verse]
Em                  G
Kimseyi görmedim ben senden daha güzel
C                   D
Kimseyi tanımadım ben senden daha özel

[Chorus]
Em          G
Mutlu etme beni
C           D
Ağlat beni yine
                """.trimIndent(),
                performanceTips = "Intro riffinde palm mute yap. Nakaratta distortion pedalını aç veya ritmi güçlü bas. Soloda 12. perdeden pentatonik gam geçişi var.",
                notes = "Elektro ile çalarken gain'i orta seviyede tut. Kalabalık gruplarda herkes eşlik eder.",
                isFavorite = true,
                playCount = 18
            ),
            Song(
                title = "Gülpembe",
                artist = "Barış Manço",
                instrument = "Akustik Gitar",
                masteryLevel = "NOTAYLA",
                keySignature = "Dm",
                capoTuning = "Standart",
                tempoBpm = 110,
                timeSignature = "4/4",
                genre = "Anadolu Rock",
                chordsOrTabs = """
[Intro]
Dm - C - Bb - A7

[Verse]
Dm               C
Sen gülünce güller açar Gülpembe
Bb             A7
Bülbüller seni anlatır Gülpembe

[Chorus]
Dm             C
Dudağımda son bir türkü Gülpembe
Bb             A7            Dm
Gözlerimde yaşlar kurudu Gülpembe
                """.trimIndent(),
                performanceTips = "A7 basarken serçe parmağınla Do# notasına basarak bas yürüyüşünü tamamla. Dm -> C -> Bb geçişinde bas notaları takip et (Re -> Do -> Si b).",
                notes = "Nostaljik ve duygusal ortamlar için ideal.",
                isFavorite = false,
                playCount = 6
            ),
            Song(
                title = "Mihriban",
                artist = "Musa Eroğlu / Abdurrahim Karakoç",
                instrument = "Bağlama",
                masteryLevel = "EZBERE",
                keySignature = "La (La Minör)",
                capoTuning = "Sol Saz Akordu (Do-Sol-Re)",
                tempoBpm = 88,
                timeSignature = "4/4",
                genre = "Türk Halk Müziği",
                chordsOrTabs = """
[Açış / Şan]
La - Sol - Fa - Mi (Üst tel süslemeli)

[Sözler]
Sarı saçlarına deli gönlümü
Bağlamışım çözülmüyor Mihriban
Ayrılıktan zor belayı dünyada
Görmemişim görülmüyor Mihriban
                """.trimIndent(),
                performanceTips = "Açışta orta tel tezene vuruşunu aksatma. 'Unutmak kolay mı' kısmında orta telden üst tele hızlı çarpma tekniği uygula.",
                notes = "Bağlama eldeyken en çok istenen türkü. Tezene yönlerine dikkat et.",
                isFavorite = true,
                playCount = 15
            ),
            Song(
                title = "Fly Me to the Moon",
                artist = "Frank Sinatra",
                instrument = "Piyano",
                masteryLevel = "NOTAYLA",
                keySignature = "Am",
                capoTuning = "Standart Akort",
                tempoBpm = 120,
                timeSignature = "4/4 Swing",
                genre = "Jazz",
                chordsOrTabs = """
[Verse]
Am7 - Dm7 - G7 - Cmaj7
Fmaj7 - Bm7b5 - E7 - Am7

[Chorus]
Dm7 - G7 - Cmaj7 - A7
Dm7 - G7 - Cmaj7 - E7
                """.trimIndent(),
                performanceTips = "Sol elde yavaş walking bass veya shell voicings kullan. Swing hissini kaçırmamak için 2. ve 4. vuruşlara vurgu yap.",
                notes = "Piyano başına geçince çalınacak mükemmel caz standardı.",
                isFavorite = false,
                playCount = 4
            ),
            Song(
                title = "Dön Bak Dünyaya",
                artist = "Pinhani",
                instrument = "Ukulele",
                masteryLevel = "PRATIK_LAZIM",
                keySignature = "C",
                capoTuning = "Standart Uke (GCEA)",
                tempoBpm = 105,
                timeSignature = "4/4",
                genre = "Pop / Rock",
                chordsOrTabs = """
[Chords]
C - G - Am - F

[Verse]
C                   G
Dön bak dünyaya, ne var ne yok
Am                  F
Herkes kendi derdinde koşuyor
                """.trimIndent(),
                performanceTips = "Ukulele ritmi: Aşağı - Aşağı Yukarı - Yukarı Aşağı Yukarı (Island Strum).",
                notes = "Sözleri ikinci kıtada biraz karışıyor, pratik yap.",
                isFavorite = false,
                playCount = 3
            ),
            Song(
                title = "Ele Güne Karşı",
                artist = "MFÖ",
                instrument = "Akustik Gitar",
                masteryLevel = "EZBERE",
                keySignature = "A",
                capoTuning = "Standart",
                tempoBpm = 125,
                timeSignature = "4/4",
                genre = "Pop Rock",
                chordsOrTabs = """
[Intro]
A - F#m - Bm - E7

[Verse]
A                   F#m
Ele güne karşı yapayalnız
Bm                  E7
Böyle de olmaz ki
A                   F#m
Nasıl da gittin insafsız
Bm                  E7
Böyle de kalmaz ki
                """.trimIndent(),
                performanceTips = "Şenlikli tempoyu yüksek tut. 'Yapma bunu bana' derken gruptan koro yapmasını iste.",
                notes = "Harika parti ve grup şarkısı!",
                isFavorite = true,
                playCount = 20
            )
        )
    }
}
