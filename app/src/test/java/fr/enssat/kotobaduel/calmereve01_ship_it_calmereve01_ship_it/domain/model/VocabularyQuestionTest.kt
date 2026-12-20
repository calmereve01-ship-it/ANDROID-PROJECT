package fr.enssat.kotobaduel.calmereve01_ship_it_calmereve01_ship_it.domain.model

import org.junit.Assert.assertEquals
import org.junit.Test

class VocabularyQuestionTest {
    private val question = VocabularyQuestion(
        id = "neko",
        kanji = "猫",
        word = "chat",
        kanjiChoices = listOf("猫", "犬"),
        wordChoices = listOf("chat", "chien"),
        explanation = "猫 signifie chat.",
    )

    @Test
    fun kanjiToWordUsesKanjiPromptAndWordAnswers() {
        assertEquals("猫", question.promptFor(QuizMode.KANJI_TO_WORD))
        assertEquals(listOf("chat", "chien"), question.choicesFor(QuizMode.KANJI_TO_WORD))
        assertEquals("chat", question.correctAnswerFor(QuizMode.KANJI_TO_WORD))
    }

    @Test
    fun wordToKanjiUsesWordPromptAndKanjiAnswers() {
        assertEquals("chat", question.promptFor(QuizMode.WORD_TO_KANJI))
        assertEquals(listOf("猫", "犬"), question.choicesFor(QuizMode.WORD_TO_KANJI))
        assertEquals("猫", question.correctAnswerFor(QuizMode.WORD_TO_KANJI))
    }
}
