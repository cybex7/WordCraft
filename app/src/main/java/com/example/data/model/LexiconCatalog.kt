package com.example.data.model

object LexiconCatalog {

    val entries: Map<String, WordEntry> = listOf(
        // Level 1
        WordEntry("BLOOM", "verb / noun", "A2", "/bluːm/", "To produce flowers, or to grow into a healthy, vibrant state.", listOf("blossom", "flourish", "thrive"), listOf("wither", "fade", "wilt")),
        WordEntry("BOOM", "noun / verb", "B1", "/buːm/", "A deep resonant sound, or a period of rapid growth and prosperity.", listOf("surge", "roar", "expansion"), listOf("whisper", "slump", "decline")),
        WordEntry("LOOM", "verb / noun", "B2", "/luːm/", "To appear as a large, often shadowy shape, or a frame used for weaving cloth.", listOf("emerge", "tower", "hover"), listOf("recede", "vanish", "shrink")),
        WordEntry("MOB", "noun", "B1", "/mɒb/", "A large, noisy, and disorderly crowd of people.", listOf("crowd", "throng", "horde"), listOf("individual", "solitude")),

        // Level 2
        WordEntry("PETAL", "noun", "A2", "/ˈpɛt.əl/", "One of the soft, colorful leaf-like parts that form the flower head.", listOf("blossom leaf", "corolla", "floret"), listOf("thorn", "stem", "root")),
        WordEntry("PLATE", "noun", "A1", "/pleɪt/", "A flat dish used for serving food, or a thin flat sheet of metal.", listOf("dish", "platter", "sheet"), listOf("bowl", "cup")),
        WordEntry("TALE", "noun", "A2", "/teɪl/", "An imaginative story or account of events, often passed down over time.", listOf("story", "narrative", "fable"), listOf("fact", "reality", "truth")),
        WordEntry("LEAP", "verb / noun", "B1", "/liːp/", "To jump a long distance or to a great height with sudden energy.", listOf("jump", "bound", "vault"), listOf("crawl", "stumble", "halt")),
        WordEntry("PALE", "adjective", "A2", "/peɪl/", "Light in color or having less color than usual, like soft morning light.", listOf("light", "faint", "wan"), listOf("vivid", "bright", "deep")),

        // Level 3
        WordEntry("GARDEN", "noun", "A1", "/ˈɡɑːr.dən/", "A planned piece of land used for growing flowers, trees, or vegetables.", listOf("orchard", "courtyard", "park"), listOf("desert", "wasteland")),
        WordEntry("EARN", "verb", "A2", "/ɜːrn/", "To receive money, respect, or a reward through work or effort.", listOf("gain", "deserve", "merit"), listOf("lose", "forfeit", "spend")),
        WordEntry("GRAND", "adjective", "B1", "/ɡrænd/", "Impressive and magnificent in appearance, scale, or style.", listOf("magnificent", "majestic", "splendid"), listOf("humble", "modest", "ordinary")),
        WordEntry("RANGE", "noun", "B1", "/reɪndʒ/", "A line of mountains, or the full variety between upper and lower limits.", listOf("spectrum", "span", "chain"), listOf("single", "limit", "point")),
        WordEntry("NEAR", "adjective / adverb", "A1", "/nɪər/", "Located at a short distance in space or time.", listOf("close", "nearby", "adjacent"), listOf("far", "distant", "remote")),

        // Level 4
        WordEntry("SPRING", "noun / verb", "A1", "/sprɪŋ/", "The season after winter when plants begin to grow, or a natural source of fresh water.", listOf("springtime", "fountain", "bound"), listOf("winter", "autumn", "drop")),
        WordEntry("SPIN", "verb", "A2", "/spɪn/", "To turn round and round rapidly around a central point.", listOf("twirl", "rotate", "whirl"), listOf("halt", "freeze", "still")),
        WordEntry("RING", "noun / verb", "A1", "/rɪŋ/", "A circular band, or a clear resonant bell-like sound.", listOf("circle", "band", "chime"), listOf("silence", "square")),
        WordEntry("SING", "verb", "A1", "/sɪŋ/", "To make musical sounds with the voice, forming a melody.", listOf("chant", "hum", "carol"), listOf("mute", "hush", "whisper")),
        WordEntry("GRIP", "verb / noun", "B1", "/ɡrɪp/", "To hold something firmly and tightly, or to capture someone's full attention.", listOf("grasp", "clasp", "hold"), listOf("release", "drop", "loosen")),

        // Level 5
        WordEntry("SAIL", "verb / noun", "A2", "/seɪl/", "To travel across water using wind power, or to move smoothly and effortlessly.", listOf("voyage", "cruise", "glide"), listOf("anchor", "dock", "sink")),
        WordEntry("LAID", "verb", "A2", "/leɪd/", "Past tense of lay: placed down gently or arranged in position.", listOf("placed", "set", "positioned"), listOf("lifted", "raised", "removed")),
        WordEntry("ISLAND", "noun", "A1", "/ˈaɪ.lənd/", "A piece of land completely surrounded by water.", listOf("isle", "atoll", "cay"), listOf("mainland", "continent")),
        WordEntry("SAND", "noun", "A1", "/sænd/", "Fine loose grains of worn rock found on beaches and in deserts.", listOf("grit", "silt", "shingle"), listOf("boulder", "bedrock", "mud")),
        WordEntry("DIAL", "noun / verb", "B1", "/ˈdaɪ.əl/", "A circular face marked with numbers or pointers, or to select a setting or number.", listOf("gauge", "face", "tune"), listOf("disconnect", "blank")),

        // Level 6
        WordEntry("EARTH", "noun", "A1", "/ɜːrθ/", "The planet we live on, or the rich soil in which plants grow.", listOf("world", "soil", "ground"), listOf("sky", "heaven", "air")),
        WordEntry("HEAT", "noun / verb", "A2", "/hiːt/", "The quality of being hot or high temperature; warmth.", listOf("warmth", "glow", "fervor"), listOf("cold", "chill", "frost")),
        WordEntry("BREATH", "noun", "A2", "/brɛθ/", "The air taken into or expelled from the lungs, or a gentle puff of breeze.", listOf("inhalation", "breeze", "respiration"), listOf("suffocation", "stillness")),
        WordEntry("BEAR", "verb / noun", "B1", "/bɛər/", "To carry, support, or endure something difficult; also a large forest mammal.", listOf("endure", "carry", "tolerate"), listOf("drop", "shun", "abandon")),
        WordEntry("HEART", "noun", "A1", "/hɑːrt/", "The central core of something, or the organ symbolizing emotion and courage.", listOf("core", "center", "spirit"), listOf("edge", "exterior", "apathy")),
        WordEntry("RATE", "noun / verb", "B1", "/reɪt/", "A measure of speed, frequency, or value; to evaluate quality.", listOf("pace", "ratio", "assess"), listOf("guess", "ignore")),

        // Level 7
        WordEntry("DRAW", "verb", "A1", "/drɔː/", "To create a picture with lines, or to pull something gently toward oneself.", listOf("sketch", "attract", "pull"), listOf("erase", "repel", "push")),
        WordEntry("DAWN", "noun / verb", "B1", "/dɔːn/", "The first appearance of daylight in the morning, or the beginning of a new era.", listOf("daybreak", "sunrise", "onset"), listOf("dusk", "sunset", "twilight")),
        WordEntry("WANDER", "verb", "B1", "/ˈwɒn.dər/", "To walk or travel slowly without a fixed destination, exploring freely.", listOf("roam", "stroll", "meander"), listOf("rush", "stay", "settle")),
        WordEntry("WAND", "noun", "B1", "/wɒnd/", "A slender rod or branch, often associated with magic or conducting.", listOf("rod", "baton", "staff"), listOf("club", "block")),
        WordEntry("DRAWN", "adjective", "B2", "/drɔːn/", "Pulled open or closed, sketched, or looking tired and pale from effort.", listOf("pulled", "sketched", "gaunt"), listOf("refreshed", "radiant", "pushed")),
        WordEntry("WARN", "verb", "A2", "/wɔːrn/", "To alert someone in advance about possible danger or trouble.", listOf("caution", "alert", "advise"), listOf("mislead", "reassure", "ignore")),

        // Level 8
        WordEntry("STEAM", "noun", "A2", "/stiːm/", "The hot mist or vapor formed when water boils.", listOf("vapor", "mist", "fume"), listOf("ice", "frost", "solid")),
        WordEntry("STAR", "noun", "A1", "/stɑːr/", "A luminous celestial body shining in the night sky, or an outstanding performer.", listOf("celestial body", "luminary", "beacon"), listOf("shadow", "nobody")),
        WordEntry("STREAM", "noun / verb", "B1", "/striːm/", "A small narrow river of clear flowing water, or a continuous flow.", listOf("brook", "creek", "current"), listOf("drought", "stagnation")),
        WordEntry("SMART", "adjective", "A2", "/smɑːrt/", "Quick-witted, intelligent, or neat and stylish in appearance.", listOf("clever", "sharp", "astute"), listOf("dull", "careless", "unwise")),
        WordEntry("MATE", "noun", "B1", "/meɪt/", "A companion, partner, or close friend who shares a journey or task.", listOf("companion", "partner", "ally"), listOf("rival", "stranger", "foe")),
        WordEntry("TEAM", "noun", "A1", "/tiːm/", "A group of people working together toward a shared goal.", listOf("crew", "squad", "alliance"), listOf("solo", "opponent", "individual")),

        // Level 9
        WordEntry("SOFT", "adjective", "A1", "/sɒft/", "Gentle to the touch, quiet in sound, or mild and soothing in tone.", listOf("gentle", "tender", "mild"), listOf("harsh", "rigid", "loud")),
        WordEntry("FOSTER", "verb", "B2", "/ˈfɒs.tər/", "To encourage the growth, development, or well-being of an idea or relationship.", listOf("nurture", "cultivate", "promote"), listOf("hinder", "neglect", "stifle")),
        WordEntry("FOREST", "noun", "A1", "/ˈfɒr.ɪst/", "A large area densely covered with tall trees and woodland life.", listOf("woodland", "timberland", "grove"), listOf("plain", "meadow", "desert")),
        WordEntry("FROST", "noun", "B1", "/frɒst/", "A thin white layer of ice crystals formed on cold surfaces overnight.", listOf("rime", "hoarfrost", "chill"), listOf("thaw", "heat", "warmth")),
        WordEntry("REST", "noun / verb", "A1", "/rɛst/", "A period of calm relaxation, or the remaining part of something.", listOf("repose", "calm", "remainder"), listOf("toil", "exertion", "agitation")),
        WordEntry("ROSE", "noun / verb", "A2", "/roʊz/", "A fragrant flowering shrub celebrated in Persian poetry; also past tense of rise.", listOf("blossom", "ascended", "climbed"), listOf("fell", "sank", "thorn")),

        // Level 10
        WordEntry("LEND", "verb", "A2", "/lɛnd/", "To give something temporarily expecting it back, or to add a particular quality.", listOf("loan", "impart", "provide"), listOf("borrow", "withhold", "take")),
        WordEntry("DONE", "adjective", "A1", "/dʌn/", "Completed, finished, or thoroughly prepared.", listOf("finished", "accomplished", "complete"), listOf("unfinished", "incomplete", "pending")),
        WordEntry("GOLDEN", "adjective", "B1", "/ˈɡoʊl.dən/", "Shining with a warm yellow hue like gold, or exceptionally favorable.", listOf("amber", "radiant", "precious"), listOf("dull", "bleak", "tarnished")),
        WordEntry("GLEN", "noun", "B2", "/ɡlɛn/", "A narrow, quiet, secluded mountain valley, often with a stream.", listOf("valley", "hollow", "dale"), listOf("summit", "peak", "ridge")),
        WordEntry("LODGE", "noun / verb", "B2", "/lɒdʒ/", "A small rustic house in nature, or to become firmly fixed in place.", listOf("cabin", "chalet", "settle"), listOf("dislodge", "depart", "evict")),
        WordEntry("GOLD", "noun", "A1", "/ɡoʊld/", "A precious warm yellow metal valued for its luster and rarity.", listOf("gilt", "treasure", "amber"), listOf("dross", "iron", "lead")),

        // Level 11
        WordEntry("SHARE", "verb / noun", "A2", "/ʃɛər/", "To divide and use something jointly with others, or to communicate feelings.", listOf("divide", "contribute", "portion"), listOf("hoard", "keep", "withhold")),
        WordEntry("SHAVE", "verb", "B1", "/ʃeɪv/", "To trim hair cleanly from the skin, or to pare away a thin slice.", listOf("trim", "pare", "skim"), listOf("grow", "thicken", "add")),
        WordEntry("STARVE", "verb", "B1", "/stɑːrv/", "To suffer severely from lack of food, or to deprive something of needed resources.", listOf("famish", "deprive", "hunger"), listOf("feast", "nourish", "satiate")),
        WordEntry("HARVEST", "noun / verb", "B1", "/ˈhɑːr.vɪst/", "The season and process of gathering ripe crops, or the reward of long effort.", listOf("yield", "reap", "gather"), listOf("sow", "plant", "squander")),
        WordEntry("HASTE", "noun", "B2", "/heɪst/", "Excessive speed or urgency of movement, often risking careless mistakes.", listOf("urgency", "hurry", "swiftness"), listOf("patience", "delay", "leisure")),

        // Level 12
        WordEntry("GRIME", "noun", "B2", "/ɡraɪm/", "Stubborn dirt or soot ingrained deeply on a surface.", listOf("soot", "filth", "smudge"), listOf("cleanliness", "luster", "polish")),
        WordEntry("IMAGE", "noun", "A2", "/ˈɪm.ɪdʒ/", "A visual representation, mental picture, or general public impression.", listOf("likeness", "portrait", "vision"), listOf("reality", "abstraction")),
        WordEntry("MIGRATE", "verb", "B2", "/ˈmaɪ.ɡreɪt/", "To move seasonally from one region to another in search of better climate or food.", listOf("relocate", "roam", "journey"), listOf("settle", "remain", "stay")),
        WordEntry("MERIT", "noun / verb", "B2", "/ˈmɛr.ɪt/", "The quality of being particularly worthy of praise, value, or reward.", listOf("worth", "virtue", "excellence"), listOf("flaw", "demerit", "fault")),
        WordEntry("TIMER", "noun", "B1", "/ˈtaɪ.mər/", "A device that measures elapsed intervals or signals when a set period ends.", listOf("stopwatch", "chronometer", "clock"), listOf("timelessness")),
        WordEntry("TIGER", "noun", "A1", "/ˈtaɪ.ɡər/", "A powerful striped wild feline native to Asian forests and highlands.", listOf("feline", "big cat", "predator"), listOf("prey", "lamb")),

        // Level 13
        WordEntry("CAGE", "noun", "A2", "/keɪdʒ/", "A structure of bars or wires used to confine birds or animals.", listOf("enclosure", "pen", "coop"), listOf("freedom", "open sky", "wild")),
        WordEntry("CLEAR", "adjective / verb", "A2", "/klɪər/", "Easy to understand or see through; completely free of clouds or doubt.", listOf("lucid", "transparent", "distinct"), listOf("murky", "vague", "obscure")),
        WordEntry("GLACIER", "noun", "B2", "/ˈɡleɪ.ʃər/", "A massive, slowly moving river of dense ice formed from compacted mountain snow.", listOf("ice field", "ice sheet", "floe"), listOf("lava", "desert", "oasis")),
        WordEntry("GLARE", "noun / verb", "B2", "/ɡlɛər/", "A strong, dazzling, harsh light, or an intense steady stare.", listOf("blaze", "dazzle", "scowl"), listOf("glow", "shade", "smile")),
        WordEntry("RELIC", "noun", "C1", "/ˈrɛl.ɪk/", "An object, custom, or monument surviving from an ancient historical era.", listOf("artifact", "heirloom", "remnant"), listOf("novelty", "modernity", "innovation")),
        WordEntry("GRACE", "noun", "B2", "/ɡreɪs/", "Smooth, effortless elegance of movement, or courteous goodwill.", listOf("elegance", "poise", "finesse"), listOf("clumsiness", "awkwardness", "rudeness")),

        // Level 14
        WordEntry("VERSE", "noun", "B2", "/vɜːrs/", "Writing arranged with rhythmic meter, or a single stanza of poetry.", listOf("stanza", "poetry", "lyric"), listOf("prose", "essay")),
        WordEntry("SERVE", "verb", "A2", "/sɜːrv/", "To perform duties for others, provide food, or fulfill a useful purpose.", listOf("assist", "deliver", "fulfill"), listOf("neglect", "hinder", "disobey")),
        WordEntry("RESOLVE", "verb / noun", "C1", "/rɪˈzɒlv/", "To find a firm solution to a problem, or steadfast determination of purpose.", listOf("determine", "settle", "fortitude"), listOf("hesitate", "waver", "indecision")),
        WordEntry("REVEL", "verb", "C1", "/ˈrɛv.əl/", "To take lively, uninhibited delight and enjoyment in an experience.", listOf("delight", "savor", "celebrate"), listOf("mourn", "lament", "despise")),
        WordEntry("SOLVE", "verb", "A2", "/sɒlv/", "To find the correct answer or explanation to a mystery or challenge.", listOf("unravel", "decipher", "crack"), listOf("complicate", "baffle", "confuse")),
        WordEntry("EVER", "adverb", "A2", "/ˈɛv.ər/", "At any time, or continuously and always without ending.", listOf("always", "forever", "constantly"), listOf("never", "seldom")),

        // Level 15
        WordEntry("LYRIC", "noun / adjective", "B2", "/ˈlɪr.ɪk/", "Expressing deep personal emotion in poetic, song-like language.", listOf("poetic", "melodic", "verse"), listOf("prosaic", "flat", "dry")),
        WordEntry("CITY", "noun", "A1", "/ˈsɪt.i/", "A large, densely populated urban center of culture and commerce.", listOf("metropolis", "municipality", "town"), listOf("village", "hamlet", "wilderness")),
        WordEntry("CLARITY", "noun", "C1", "/ˈklær.ə.ti/", "The quality of being coherent, luminous, and unmistakably clear.", listOf("lucidity", "precision", "purity"), listOf("ambiguity", "confusion", "haze")),
        WordEntry("CLAY", "noun", "B1", "/kleɪ/", "Fine-grained natural earth that becomes malleable when wet and hard when fired.", listOf("terracotta", "loam", "ceramic"), listOf("steel", "stone", "sand")),
        WordEntry("AIRY", "adjective", "B2", "/ˈɛə.ri/", "Spacious, light, and well-ventilated, or effortlessly graceful and delicate.", listOf("breezy", "buoyant", "ethereal"), listOf("stuffy", "heavy", "cramped")),
        WordEntry("TRAIL", "noun / verb", "B1", "/treɪl/", "A winding path through wild country, or marks left behind by movement.", listOf("pathway", "track", "route"), listOf("lead", "highway", "blaze")),
        WordEntry("TRIAL", "noun", "B2", "/ˈtraɪ.əl/", "A formal test of endurance, performance, or truth before judgment.", listOf("ordeal", "test", "experiment"), listOf("certainty", "ease", "proof")),

        // Level 16
        WordEntry("VIPER", "noun", "B2", "/ˈvaɪ.pər/", "A venomous mountain snake, or metaphorically a treacherous person.", listOf("serpent", "adder", "asp"), listOf("ally", "protector")),
        WordEntry("RIVAL", "noun / verb", "B2", "/ˈraɪ.vəl/", "A person or group competing for the same goal, or to match in excellence.", listOf("competitor", "contender", "match"), listOf("partner", "ally", "supporter")),
        WordEntry("PREVAIL", "verb", "C1", "/prɪˈveɪl/", "To prove more powerful and triumph over opposition, or to remain widespread.", listOf("triumph", "overcome", "endure"), listOf("yield", "surrender", "fail")),
        WordEntry("PLEA", "noun", "C1", "/pliː/", "An urgent, heartfelt appeal or formal request for help or mercy.", listOf("appeal", "entreaty", "petition"), listOf("demand", "refusal", "order")),
        WordEntry("VEIL", "noun / verb", "B2", "/veɪl/", "A delicate sheer covering, or to partially conceal something in mist or mystery.", listOf("shroud", "cloak", "curtain"), listOf("reveal", "expose", "unveil"))
    ).associateBy { it.word }

    fun get(word: String): WordEntry {
        val key = word.uppercase()
        return entries[key] ?: WordEntry(
            word = key,
            partOfSpeech = "word",
            cefrLevel = "B1",
            phonetic = "/${key.lowercase()}/",
            definition = "An English vocabulary word discovered in WordCraft.",
            synonyms = listOf("expression", "term"),
            antonyms = emptyList()
        )
    }

    fun allEntries(): List<WordEntry> = entries.values.toList()
}
