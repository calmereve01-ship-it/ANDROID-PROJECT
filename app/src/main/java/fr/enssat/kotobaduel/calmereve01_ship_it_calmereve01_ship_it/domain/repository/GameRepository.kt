package fr.enssat.kotobaduel.calmereve01_ship_it_calmereve01_ship_it.domain.repository

import fr.enssat.kotobaduel.calmereve01_ship_it_calmereve01_ship_it.domain.model.QuizMode
import fr.enssat.kotobaduel.calmereve01_ship_it_calmereve01_ship_it.domain.model.VocabularyQuestion

/**
 * Boundary for loading a game. The first milestone uses local demo content;
 * a WebSocket-backed implementation can be added when the server contract is known.
 */
interface GameRepository {
    suspend fun loadQuestions(mode: QuizMode, amount: Int): List<VocabularyQuestion>
}
