package fr.enssat.kotobaduel.calmereve01_ship_it_calmereve01_ship_it.data.repository

import fr.enssat.kotobaduel.calmereve01_ship_it_calmereve01_ship_it.domain.model.QuizMode
import fr.enssat.kotobaduel.calmereve01_ship_it_calmereve01_ship_it.domain.model.VocabularyQuestion
import fr.enssat.kotobaduel.calmereve01_ship_it_calmereve01_ship_it.domain.repository.GameRepository

class DemoGameRepository : GameRepository {
    override suspend fun loadQuestions(
        mode: QuizMode,
        amount: Int,
    ): List<VocabularyQuestion> = questions.shuffled().take(amount.coerceIn(1, questions.size))

    private companion object {
        val questions = listOf(
            VocabularyQuestion(
                id = "neko",
                kanji = "猫",
                word = "chat",
                kanjiChoices = listOf("猫", "犬", "鳥", "魚"),
                wordChoices = listOf("chat", "chien", "oiseau", "poisson"),
                explanation = "猫 se lit ねこ (neko) et signifie « chat ».",
            ),
            VocabularyQuestion(
                id = "inu",
                kanji = "犬",
                word = "chien",
                kanjiChoices = listOf("犬", "猫", "山", "水"),
                wordChoices = listOf("chien", "chat", "montagne", "eau"),
                explanation = "犬 se lit いぬ (inu) et signifie « chien ».",
            ),
            VocabularyQuestion(
                id = "yama",
                kanji = "山",
                word = "montagne",
                kanjiChoices = listOf("川", "火", "山", "木"),
                wordChoices = listOf("rivière", "feu", "montagne", "arbre"),
                explanation = "山 se lit やま (yama) et signifie « montagne ».",
            ),
            VocabularyQuestion(
                id = "mizu",
                kanji = "水",
                word = "eau",
                kanjiChoices = listOf("火", "水", "土", "雨"),
                wordChoices = listOf("feu", "eau", "terre", "pluie"),
                explanation = "水 se lit みず (mizu) et signifie « eau ».",
            ),
            VocabularyQuestion(
                id = "hi",
                kanji = "火",
                word = "feu",
                kanjiChoices = listOf("水", "木", "火", "金"),
                wordChoices = listOf("eau", "arbre", "feu", "or"),
                explanation = "火 se lit ひ (hi) et signifie « feu ».",
            ),
            VocabularyQuestion(
                id = "tori",
                kanji = "鳥",
                word = "oiseau",
                kanjiChoices = listOf("魚", "鳥", "犬", "馬"),
                wordChoices = listOf("poisson", "oiseau", "chien", "cheval"),
                explanation = "鳥 se lit とり (tori) et signifie « oiseau ».",
            ),
        )
    }
}
