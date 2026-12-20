package fr.enssat.kotobaduel.calmereve01_ship_it_calmereve01_ship_it.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import fr.enssat.kotobaduel.calmereve01_ship_it_calmereve01_ship_it.domain.model.QuizMode
import fr.enssat.kotobaduel.calmereve01_ship_it_calmereve01_ship_it.domain.model.VocabularyQuestion
import fr.enssat.kotobaduel.calmereve01_ship_it_calmereve01_ship_it.domain.repository.GameRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

enum class AppScreen {
    HOME,
    LOBBY,
    GAME,
    ROUND_RESULT,
    FINAL_RESULT,
}

data class GameUiState(
    val screen: AppScreen = AppScreen.HOME,
    val playerName: String = "",
    val mode: QuizMode = QuizMode.KANJI_TO_WORD,
    val roomCode: String = "DEMO-2048",
    val questions: List<VocabularyQuestion> = emptyList(),
    val currentQuestionIndex: Int = 0,
    val score: Int = 0,
    val selectedAnswer: String? = null,
    val lastAnswerWasCorrect: Boolean? = null,
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
) {
    val totalQuestions: Int
        get() = questions.size

    val currentQuestion: VocabularyQuestion?
        get() = questions.getOrNull(currentQuestionIndex)
}

class GameViewModel(
    private val gameRepository: GameRepository,
) : ViewModel() {
    private val _uiState = MutableStateFlow(GameUiState())
    val uiState = _uiState.asStateFlow()

    fun updatePlayerName(name: String) {
        _uiState.value = _uiState.value.copy(playerName = name, errorMessage = null)
    }

    fun selectMode(mode: QuizMode) {
        _uiState.value = _uiState.value.copy(mode = mode)
    }

    fun joinDemoGame() {
        val name = _uiState.value.playerName.trim()
        if (name.isBlank()) {
            _uiState.value = _uiState.value.copy(errorMessage = "Entre un pseudo pour continuer.")
            return
        }

        _uiState.value = _uiState.value.copy(
            playerName = name,
            screen = AppScreen.LOBBY,
            errorMessage = null,
        )
    }

    fun startDemoGame() {
        val mode = _uiState.value.mode
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, errorMessage = null)
            runCatching { gameRepository.loadQuestions(mode = mode, amount = DEMO_QUESTION_COUNT) }
                .onSuccess { questions ->
                    if (questions.isEmpty()) {
                        _uiState.value = _uiState.value.copy(
                            screen = AppScreen.LOBBY,
                            isLoading = false,
                            errorMessage = "Aucune question disponible.",
                        )
                    } else {
                        _uiState.value = _uiState.value.copy(
                            screen = AppScreen.GAME,
                            questions = questions,
                            currentQuestionIndex = 0,
                            score = 0,
                            selectedAnswer = null,
                            lastAnswerWasCorrect = null,
                            isLoading = false,
                        )
                    }
                }
                .onFailure {
                    _uiState.value = _uiState.value.copy(
                        screen = AppScreen.LOBBY,
                        isLoading = false,
                        errorMessage = "Impossible de charger la partie. Réessaie.",
                    )
                }
        }
    }

    fun selectAnswer(answer: String) {
        val state = _uiState.value
        if (state.screen != AppScreen.GAME) return
        _uiState.value = state.copy(selectedAnswer = answer)
    }

    fun submitAnswer() {
        val state = _uiState.value
        val question = state.currentQuestion ?: return
        val answer = state.selectedAnswer ?: return
        if (state.screen != AppScreen.GAME) return

        val isCorrect = answer == question.correctAnswerFor(state.mode)
        _uiState.value = state.copy(
            screen = AppScreen.ROUND_RESULT,
            score = if (isCorrect) state.score + 1 else state.score,
            lastAnswerWasCorrect = isCorrect,
        )
    }

    fun continueAfterQuestion() {
        val state = _uiState.value
        if (state.screen != AppScreen.ROUND_RESULT) return

        val nextIndex = state.currentQuestionIndex + 1
        _uiState.value = if (nextIndex >= state.totalQuestions) {
            state.copy(screen = AppScreen.FINAL_RESULT)
        } else {
            state.copy(
                screen = AppScreen.GAME,
                currentQuestionIndex = nextIndex,
                selectedAnswer = null,
                lastAnswerWasCorrect = null,
            )
        }
    }

    fun leaveGame() {
        _uiState.value = _uiState.value.copy(
            screen = AppScreen.HOME,
            questions = emptyList(),
            currentQuestionIndex = 0,
            score = 0,
            selectedAnswer = null,
            lastAnswerWasCorrect = null,
            isLoading = false,
            errorMessage = null,
        )
    }

    class Factory(
        private val gameRepository: GameRepository,
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(GameViewModel::class.java)) {
                return GameViewModel(gameRepository) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
        }
    }

    private companion object {
        const val DEMO_QUESTION_COUNT = 5
    }
}
