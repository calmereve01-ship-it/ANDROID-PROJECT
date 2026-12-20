package fr.enssat.kotobaduel.calmereve01_ship_it_calmereve01_ship_it.domain.model

enum class QuizMode(
    val title: String,
    val description: String,
) {
    KANJI_TO_WORD(
        title = "Kanji → mot",
        description = "Lis le kanji et choisis sa signification.",
    ),
    WORD_TO_KANJI(
        title = "Mot → kanji",
        description = "Lis le mot et retrouve le kanji.",
    ),
}
