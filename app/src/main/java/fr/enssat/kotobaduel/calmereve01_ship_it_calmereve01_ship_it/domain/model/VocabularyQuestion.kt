package fr.enssat.kotobaduel.calmereve01_ship_it_calmereve01_ship_it.domain.model

data class VocabularyQuestion(
    val id: String,
    val kanji: String,
    val word: String,
    val kanjiChoices: List<String>,
    val wordChoices: List<String>,
    val explanation: String,
) {
    fun promptFor(mode: QuizMode): String =
        if (mode == QuizMode.KANJI_TO_WORD) kanji else word

    fun choicesFor(mode: QuizMode): List<String> =
        if (mode == QuizMode.KANJI_TO_WORD) wordChoices else kanjiChoices

    fun correctAnswerFor(mode: QuizMode): String =
        if (mode == QuizMode.KANJI_TO_WORD) word else kanji
}
