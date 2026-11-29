package com.example.data.model

import com.example.R

object LevelCatalog {

    val chapters: List<SeasonChapter> = listOf(
        SeasonChapter(
            id = SeasonId.SPRING,
            title = "Spring Blossom",
            location = "Shiraz & Alamut Valley",
            cefrBand = "Beginner · A1–A2",
            description = "Pomegranate orchards and sunlit blossoms welcome you with essential everyday English words.",
            backgroundRes = R.drawable.img_season_spring
        ),
        SeasonChapter(
            id = SeasonId.SUMMER,
            title = "Caspian Summer",
            location = "Gilan Coast & Tea Hills",
            cefrBand = "Intermediate · A2–B1",
            description = "Mist-kissed tea terraces and tranquil sea breezes introduce expressive travel and nature vocabulary.",
            backgroundRes = R.drawable.img_season_summer
        ),
        SeasonChapter(
            id = SeasonId.AUTUMN,
            title = "Hyrcanian Autumn",
            location = "Golden Beech Forests",
            cefrBand = "Upper-Intermediate · B1–B2",
            description = "Walk ancient amber trails while mastering nuanced descriptive verbs, nouns, and adjectives.",
            backgroundRes = R.drawable.img_season_autumn
        ),
        SeasonChapter(
            id = SeasonId.WINTER,
            title = "Snowy Damavand",
            location = "Alborz Alpine Peaks",
            cefrBand = "Advanced · B2–C1",
            description = "Ascend Iran's highest summit through refined literary, academic, and high-level vocabulary.",
            backgroundRes = R.drawable.img_season_winter
        )
    )

    val levels: List<PuzzleLevel> = listOf(
        // ==================== SEASON 1: SPRING BLOSSOM (A1-A2) ====================
        PuzzleLevel(
            levelNumber = 1,
            seasonId = SeasonId.SPRING,
            title = "Orchard Awakening",
            cefrLevel = "A1",
            wheelLetters = listOf('B', 'L', 'O', 'O', 'M'),
            gridRows = 6,
            gridCols = 5,
            placedWords = listOf(
                PlacedWord("BLOOM", 2, 0, WordDirection.HORIZONTAL),
                PlacedWord("BOOM", 2, 0, WordDirection.VERTICAL),
                PlacedWord("LOOM", 0, 2, WordDirection.VERTICAL),
                PlacedWord("MOB", 5, 0, WordDirection.HORIZONTAL)
            ),
            bonusWords = setOf("LOB", "MOO", "BOO")
        ),
        PuzzleLevel(
            levelNumber = 2,
            seasonId = SeasonId.SPRING,
            title = "Shiraz Courtyard",
            cefrLevel = "A1",
            wheelLetters = listOf('P', 'E', 'T', 'A', 'L'),
            gridRows = 6,
            gridCols = 7,
            placedWords = listOf(
                PlacedWord("PETAL", 0, 1, WordDirection.HORIZONTAL),
                PlacedWord("PLATE", 0, 1, WordDirection.VERTICAL),
                PlacedWord("TALE", 0, 3, WordDirection.VERTICAL),
                PlacedWord("LEAP", 2, 3, WordDirection.HORIZONTAL),
                PlacedWord("PALE", 2, 6, WordDirection.VERTICAL)
            ),
            bonusWords = setOf("LATE", "PLEA", "PEAL", "TAPE", "EAT", "TEA", "APE", "LAP", "TAP", "PAT", "LET", "PET")
        ),
        PuzzleLevel(
            levelNumber = 3,
            seasonId = SeasonId.SPRING,
            title = "Persian Garden",
            cefrLevel = "A2",
            wheelLetters = listOf('G', 'A', 'R', 'D', 'E', 'N'),
            gridRows = 8,
            gridCols = 6,
            placedWords = listOf(
                PlacedWord("GARDEN", 3, 0, WordDirection.HORIZONTAL),
                PlacedWord("EARN", 0, 5, WordDirection.VERTICAL),
                PlacedWord("GRAND", 3, 0, WordDirection.VERTICAL),
                PlacedWord("RANGE", 3, 2, WordDirection.VERTICAL),
                PlacedWord("NEAR", 5, 2, WordDirection.HORIZONTAL)
            ),
            bonusWords = setOf("GRADE", "DANGER", "ANGER", "DEAR", "DARE", "READ", "GEAR", "AGED", "RAGE", "END", "RED", "ARE", "EAR", "RAN", "AND")
        ),
        PuzzleLevel(
            levelNumber = 4,
            seasonId = SeasonId.SPRING,
            title = "Alamut Breeze",
            cefrLevel = "A2",
            wheelLetters = listOf('S', 'P', 'R', 'I', 'N', 'G'),
            gridRows = 6,
            gridCols = 6,
            placedWords = listOf(
                PlacedWord("SPRING", 2, 0, WordDirection.HORIZONTAL),
                PlacedWord("SPIN", 2, 0, WordDirection.VERTICAL),
                PlacedWord("RING", 2, 2, WordDirection.VERTICAL),
                PlacedWord("SING", 0, 4, WordDirection.VERTICAL),
                PlacedWord("GRIP", 5, 2, WordDirection.HORIZONTAL)
            ),
            bonusWords = setOf("GRIN", "SIGN", "SNIP", "PINS", "RIPS", "PIN", "SIP", "RIP", "RIG", "SIN", "GIN")
        ),

        // ==================== SEASON 2: CASPIAN SUMMER (A2-B1) ====================
        PuzzleLevel(
            levelNumber = 5,
            seasonId = SeasonId.SUMMER,
            title = "Caspian Shore",
            cefrLevel = "A2",
            wheelLetters = listOf('I', 'S', 'L', 'A', 'N', 'D'),
            gridRows = 7,
            gridCols = 6,
            placedWords = listOf(
                PlacedWord("SAIL", 0, 2, WordDirection.HORIZONTAL),
                PlacedWord("LAID", 0, 5, WordDirection.VERTICAL),
                PlacedWord("ISLAND", 3, 0, WordDirection.HORIZONTAL),
                PlacedWord("SAND", 3, 1, WordDirection.VERTICAL),
                PlacedWord("DIAL", 6, 1, WordDirection.HORIZONTAL)
            ),
            bonusWords = setOf("LAND", "NAIL", "SNAIL", "SLAIN", "AID", "LAD", "LID", "SAD", "SIN", "AND")
        ),
        PuzzleLevel(
            levelNumber = 6,
            seasonId = SeasonId.SUMMER,
            title = "Gilan Sea Air",
            cefrLevel = "A2",
            wheelLetters = listOf('B', 'R', 'E', 'A', 'T', 'H'),
            gridRows = 8,
            gridCols = 6,
            placedWords = listOf(
                PlacedWord("EARTH", 0, 0, WordDirection.HORIZONTAL),
                PlacedWord("HEAT", 0, 4, WordDirection.VERTICAL),
                PlacedWord("BREATH", 3, 0, WordDirection.HORIZONTAL),
                PlacedWord("BEAR", 3, 0, WordDirection.VERTICAL),
                PlacedWord("HEART", 3, 5, WordDirection.VERTICAL),
                PlacedWord("RATE", 6, 0, WordDirection.HORIZONTAL)
            ),
            bonusWords = setOf("HATE", "HEAR", "HARE", "TEAR", "BATH", "BARE", "BEAT", "HERB", "ART", "EAR", "EAT", "ERA", "HAT", "HER", "RAT", "TAR", "TEA")
        ),
        PuzzleLevel(
            levelNumber = 7,
            seasonId = SeasonId.SUMMER,
            title = "Lahijan Tea Hills",
            cefrLevel = "B1",
            wheelLetters = listOf('W', 'A', 'N', 'D', 'E', 'R'),
            gridRows = 8,
            gridCols = 7,
            placedWords = listOf(
                PlacedWord("DRAW", 0, 2, WordDirection.HORIZONTAL),
                PlacedWord("DAWN", 0, 2, WordDirection.VERTICAL),
                PlacedWord("WANDER", 3, 0, WordDirection.HORIZONTAL),
                PlacedWord("WAND", 3, 0, WordDirection.VERTICAL),
                PlacedWord("DRAWN", 3, 3, WordDirection.VERTICAL),
                PlacedWord("WARN", 6, 3, WordDirection.HORIZONTAL)
            ),
            bonusWords = setOf("WARDEN", "NEAR", "DEAR", "DARE", "READ", "EARN", "WEAR", "WARD", "WADE", "DEAN", "AWE", "NEW", "RAW", "WAR", "AND", "RAN", "END")
        ),
        PuzzleLevel(
            levelNumber = 8,
            seasonId = SeasonId.SUMMER,
            title = "Emerald Cascade",
            cefrLevel = "B1",
            wheelLetters = listOf('S', 'T', 'R', 'E', 'A', 'M'),
            gridRows = 8,
            gridCols = 7,
            placedWords = listOf(
                PlacedWord("STEAM", 0, 2, WordDirection.HORIZONTAL),
                PlacedWord("STAR", 0, 2, WordDirection.VERTICAL),
                PlacedWord("STREAM", 3, 0, WordDirection.HORIZONTAL),
                PlacedWord("SMART", 3, 0, WordDirection.VERTICAL),
                PlacedWord("MATE", 3, 5, WordDirection.VERTICAL),
                PlacedWord("TEAM", 7, 0, WordDirection.HORIZONTAL)
            ),
            bonusWords = setOf("MASTER", "TAME", "REST", "RATE", "TEAR", "SEAT", "MEAT", "EAST", "RATES", "TEAMS", "ARM", "ART", "EAR", "EAT", "ERA", "MAT", "RAT", "SAT", "SEA", "SET", "TEA")
        ),

        // ==================== SEASON 3: HYRCANIAN AUTUMN (B1-B2) ====================
        PuzzleLevel(
            levelNumber = 9,
            seasonId = SeasonId.AUTUMN,
            title = "Ancient Beech Trail",
            cefrLevel = "B1",
            wheelLetters = listOf('F', 'O', 'R', 'E', 'S', 'T'),
            gridRows = 7,
            gridCols = 8,
            placedWords = listOf(
                PlacedWord("SOFT", 0, 2, WordDirection.HORIZONTAL),
                PlacedWord("FOSTER", 0, 4, WordDirection.VERTICAL),
                PlacedWord("FOREST", 2, 0, WordDirection.HORIZONTAL),
                PlacedWord("FROST", 2, 0, WordDirection.VERTICAL),
                PlacedWord("REST", 2, 2, WordDirection.VERTICAL),
                PlacedWord("ROSE", 5, 4, WordDirection.HORIZONTAL)
            ),
            bonusWords = setOf("STORE", "FORTE", "SORT", "FORT", "ROTE", "SORE", "TORE", "FOE", "FOR", "ORE", "ROE", "ROT", "SET", "TOE")
        ),
        PuzzleLevel(
            levelNumber = 10,
            seasonId = SeasonId.AUTUMN,
            title = "Amber Canopy",
            cefrLevel = "B2",
            wheelLetters = listOf('G', 'O', 'L', 'D', 'E', 'N'),
            gridRows = 7,
            gridCols = 6,
            placedWords = listOf(
                PlacedWord("LEND", 0, 2, WordDirection.HORIZONTAL),
                PlacedWord("DONE", 0, 5, WordDirection.VERTICAL),
                PlacedWord("GOLDEN", 2, 0, WordDirection.HORIZONTAL),
                PlacedWord("GLEN", 2, 0, WordDirection.VERTICAL),
                PlacedWord("LODGE", 2, 2, WordDirection.VERTICAL),
                PlacedWord("GOLD", 5, 2, WordDirection.HORIZONTAL)
            ),
            bonusWords = setOf("LONGED", "NODE", "LONG", "LONE", "DOLE", "GONE", "OLD", "DEN", "DOG", "DON", "EGO", "END", "GEL", "LEG", "LOG", "NOD", "ODE", "ONE")
        ),
        PuzzleLevel(
            levelNumber = 11,
            seasonId = SeasonId.AUTUMN,
            title = "Saffron Harvest",
            cefrLevel = "B2",
            wheelLetters = listOf('H', 'A', 'R', 'V', 'E', 'S', 'T'),
            gridRows = 8,
            gridCols = 8,
            placedWords = listOf(
                PlacedWord("SHARE", 0, 3, WordDirection.HORIZONTAL),
                PlacedWord("SHAVE", 0, 3, WordDirection.VERTICAL),
                PlacedWord("STARVE", 2, 6, WordDirection.VERTICAL),
                PlacedWord("HARVEST", 3, 0, WordDirection.HORIZONTAL),
                PlacedWord("HASTE", 3, 0, WordDirection.VERTICAL),
                PlacedWord("EARTH", 7, 0, WordDirection.HORIZONTAL)
            ),
            bonusWords = setOf("AVERT", "HEART", "STARE", "VAST", "SAVE", "HAVE", "HEAT", "HATE", "RATE", "REST", "STAR", "VASE", "RAVE", "EAST", "SEAT")
        ),
        PuzzleLevel(
            levelNumber = 12,
            seasonId = SeasonId.AUTUMN,
            title = "Misty Ridge",
            cefrLevel = "B2",
            wheelLetters = listOf('M', 'I', 'G', 'R', 'A', 'T', 'E'),
            gridRows = 8,
            gridCols = 7,
            placedWords = listOf(
                PlacedWord("GRIME", 0, 0, WordDirection.HORIZONTAL),
                PlacedWord("IMAGE", 0, 2, WordDirection.VERTICAL),
                PlacedWord("MIGRATE", 3, 0, WordDirection.HORIZONTAL),
                PlacedWord("MERIT", 3, 0, WordDirection.VERTICAL),
                PlacedWord("TIMER", 3, 5, WordDirection.VERTICAL),
                PlacedWord("TIGER", 6, 2, WordDirection.HORIZONTAL)
            ),
            bonusWords = setOf("GREAT", "GRATE", "RAGE", "GATE", "MATE", "RATE", "TEAM", "TRIM", "TIME", "GAME", "GEAR", "MITE", "ITEM", "TIER")
        ),

        // ==================== SEASON 4: SNOWY DAMAVAND (B2-C1) ====================
        PuzzleLevel(
            levelNumber = 13,
            seasonId = SeasonId.WINTER,
            title = "Glacier Ascent",
            cefrLevel = "B2",
            wheelLetters = listOf('G', 'L', 'A', 'C', 'I', 'E', 'R'),
            gridRows = 8,
            gridCols = 8,
            placedWords = listOf(
                PlacedWord("CAGE", 0, 2, WordDirection.HORIZONTAL),
                PlacedWord("CLEAR", 0, 2, WordDirection.VERTICAL),
                PlacedWord("GLACIER", 3, 0, WordDirection.HORIZONTAL),
                PlacedWord("GLARE", 3, 0, WordDirection.VERTICAL),
                PlacedWord("RELIC", 3, 6, WordDirection.VERTICAL),
                PlacedWord("GRACE", 7, 3, WordDirection.HORIZONTAL)
            ),
            bonusWords = setOf("LARGE", "AGILE", "GALE", "RAGE", "REAL", "CARE", "RACE", "LACE", "LIAR", "RAIL", "EARL", "GEAR", "RICE")
        ),
        PuzzleLevel(
            levelNumber = 14,
            seasonId = SeasonId.WINTER,
            title = "Alborz Resolve",
            cefrLevel = "C1",
            wheelLetters = listOf('R', 'E', 'S', 'O', 'L', 'V', 'E'),
            gridRows = 8,
            gridCols = 7,
            placedWords = listOf(
                PlacedWord("VERSE", 0, 2, WordDirection.HORIZONTAL),
                PlacedWord("SERVE", 0, 5, WordDirection.VERTICAL),
                PlacedWord("RESOLVE", 3, 0, WordDirection.HORIZONTAL),
                PlacedWord("REVEL", 3, 0, WordDirection.VERTICAL),
                PlacedWord("SOLVE", 3, 2, WordDirection.VERTICAL),
                PlacedWord("EVER", 7, 2, WordDirection.HORIZONTAL)
            ),
            bonusWords = setOf("LOVER", "SOLVER", "SOLE", "ROLE", "OVER", "LOVE", "LOSE", "ROSE", "SORE", "ROVE", "VEER", "REEL", "LEER", "ORE", "ROE", "EVE")
        ),
        PuzzleLevel(
            levelNumber = 15,
            seasonId = SeasonId.WINTER,
            title = "Frost Clarity",
            cefrLevel = "C1",
            wheelLetters = listOf('C', 'L', 'A', 'R', 'I', 'T', 'Y'),
            gridRows = 8,
            gridCols = 7,
            placedWords = listOf(
                PlacedWord("LYRIC", 0, 2, WordDirection.HORIZONTAL),
                PlacedWord("CITY", 0, 6, WordDirection.VERTICAL),
                PlacedWord("CLARITY", 3, 0, WordDirection.HORIZONTAL),
                PlacedWord("CLAY", 3, 0, WordDirection.VERTICAL),
                PlacedWord("AIRY", 5, 0, WordDirection.HORIZONTAL),
                PlacedWord("TRAIL", 3, 5, WordDirection.VERTICAL),
                PlacedWord("TRIAL", 7, 1, WordDirection.HORIZONTAL)
            ),
            bonusWords = setOf("CART", "TRAY", "RAIL", "LAIR", "LIAR", "TAIL", "ARTY", "RACY", "ACT", "AIR", "ARC", "ART", "CAR", "CAT", "CRY", "RAY", "TRY")
        ),
        PuzzleLevel(
            levelNumber = 16,
            seasonId = SeasonId.WINTER,
            title = "Damavand Summit",
            cefrLevel = "C1",
            wheelLetters = listOf('P', 'R', 'E', 'V', 'A', 'I', 'L'),
            gridRows = 8,
            gridCols = 7,
            placedWords = listOf(
                PlacedWord("VIPER", 0, 2, WordDirection.HORIZONTAL),
                PlacedWord("RIVAL", 0, 6, WordDirection.VERTICAL),
                PlacedWord("PREVAIL", 4, 0, WordDirection.HORIZONTAL),
                PlacedWord("PLEA", 4, 0, WordDirection.VERTICAL),
                PlacedWord("VEIL", 4, 3, WordDirection.VERTICAL),
                PlacedWord("LEAP", 7, 3, WordDirection.HORIZONTAL)
            ),
            bonusWords = setOf("PEARL", "ALIVE", "VALE", "VIAL", "PALE", "PEAL", "PAIR", "LIAR", "LAIR", "RAIL", "EVIL", "LIVE", "VILE", "REAP", "PAVE", "RAVE", "EAR", "ERA", "AIR", "APE", "ARE", "LAP", "LIE", "LIP", "PAL", "PEA", "PIE", "VIA")
        )
    )

    fun chapterFor(seasonId: SeasonId): SeasonChapter =
        chapters.first { it.id == seasonId }

    fun levelByNumber(levelNumber: Int): PuzzleLevel =
        levels.firstOrNull { it.levelNumber == levelNumber } ?: levels.first()

    fun levelsForSeason(seasonId: SeasonId): List<PuzzleLevel> =
        levels.filter { it.seasonId == seasonId }
}
