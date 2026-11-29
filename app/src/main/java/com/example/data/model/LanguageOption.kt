package com.example.data.model

data class LanguageOption(
    val code: String,
    val englishName: String,
    val nativeName: String,
    val isRtl: Boolean,
    val sampleGreeting: String
)

object SupportedLanguages {
    val all: List<LanguageOption> = listOf(
        LanguageOption("fa", "Persian (Farsi)", "فارسی", isRtl = true, sampleGreeting = "سلام"),
        LanguageOption("ar", "Arabic", "العربية", isRtl = true, sampleGreeting = "مرحبا"),
        LanguageOption("es", "Spanish", "Español", isRtl = false, sampleGreeting = "Hola"),
        LanguageOption("tr", "Turkish", "Türkçe", isRtl = false, sampleGreeting = "Merhaba"),
        LanguageOption("fr", "French", "Français", isRtl = false, sampleGreeting = "Bonjour"),
        LanguageOption("de", "German", "Deutsch", isRtl = false, sampleGreeting = "Hallo"),
        LanguageOption("ru", "Russian", "Русский", isRtl = false, sampleGreeting = "Привет"),
        LanguageOption("zh", "Chinese (Simplified)", "简体中文", isRtl = false, sampleGreeting = "你好"),
        LanguageOption("ja", "Japanese", "日本語", isRtl = false, sampleGreeting = "こんにちは"),
        LanguageOption("ko", "Korean", "한국어", isRtl = false, sampleGreeting = "안녕하세요"),
        LanguageOption("hi", "Hindi", "हिन्दी", isRtl = false, sampleGreeting = "नमस्ते"),
        LanguageOption("ur", "Urdu", "اردو", isRtl = true, sampleGreeting = "سلام"),
        LanguageOption("pt", "Portuguese", "Português", isRtl = false, sampleGreeting = "Olá"),
        LanguageOption("it", "Italian", "Italiano", isRtl = false, sampleGreeting = "Ciao"),
        LanguageOption("he", "Hebrew", "עברית", isRtl = true, sampleGreeting = "שלום"),
        LanguageOption("id", "Indonesian", "Bahasa Indonesia", isRtl = false, sampleGreeting = "Halo"),
        LanguageOption("vi", "Vietnamese", "Tiếng Việt", isRtl = false, sampleGreeting = "Xin chào"),
        LanguageOption("pl", "Polish", "Polski", isRtl = false, sampleGreeting = "Cześć"),
        LanguageOption("nl", "Dutch", "Nederlands", isRtl = false, sampleGreeting = "Hallo")
    )

    fun byCode(code: String): LanguageOption {
        return all.firstOrNull { it.code.equals(code, ignoreCase = true) } ?: all.first()
    }
}
