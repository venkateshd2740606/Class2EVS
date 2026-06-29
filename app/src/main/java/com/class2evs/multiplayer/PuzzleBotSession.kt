package com.class2evs.multiplayer

import com.class2evs.domain.model.Class2EVSGame
import com.class2evs.domain.model.Difficulty
import com.class2evs.domain.model.EvsStepMode
import com.class2evs.domain.model.MultiplayerMode
import com.class2evs.domain.model.MultiplayerSession
import com.class2evs.engine.Class2EVSEngine
import com.class2evs.engine.Class2EVSGenerator
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PuzzleBotSession @Inject constructor() {
    private val _session = MutableStateFlow<MultiplayerSession?>(null)
    val session: StateFlow<MultiplayerSession?> = _session.asStateFlow()

    private var playerGame: Class2EVSGame? = null
    private var botGame: Class2EVSGame? = null
    private var playerName = "You"
    private val botName = "AI Bot"

    fun start(player: String, difficulty: Difficulty, seed: Long = System.currentTimeMillis()) {
        playerName = player
        val level = Class2EVSGenerator.generate(seed, 1, difficulty)
        val game = Class2EVSEngine.createInitialGame(level)
        playerGame = game
        botGame = game
        _session.value = MultiplayerSession(
            mode = MultiplayerMode.SAME_DEVICE,
            localPlayerName = playerName,
            remotePlayerName = botName,
            activePlayerName = playerName,
            isActive = true,
            seed = seed,
            difficulty = difficulty
        )
    }

    fun getPlayerGame(): Class2EVSGame? = playerGame

    fun applyPlayerAction(game: Class2EVSGame, action: (Class2EVSGame) -> Class2EVSGame): Class2EVSGame? {
        val current = playerGame ?: return null
        if (current != game) return null
        val updated = action(current)
        playerGame = updated
        botGame = updated
        return updated
    }

    fun applyBotMove(): Class2EVSGame? {
        var game = botGame ?: return null
        game = when (game.currentStep) {
            EvsStepMode.STORY -> {
                if (Class2EVSEngine.canNextStoryLine(game)) {
                    Class2EVSEngine.nextStoryLine(game)
                } else {
                    Class2EVSEngine.nextStep(game)
                }
            }
            EvsStepMode.QUIZ -> {
                val answer = Class2EVSEngine.botQuizAnswer(game) ?: return game
                val answered = Class2EVSEngine.selectQuizAnswer(game, answer)
                if (answered.lastAnswerCorrect == true) Class2EVSEngine.nextStep(answered) else answered
            }
            EvsStepMode.STICKER -> Class2EVSEngine.collectSticker(game)
            null -> game
        }
        playerGame = game
        botGame = game
        val session = _session.value
        if (session != null && game.isCompleted) {
            _session.value = session.copy(
                remoteScore = session.remoteScore + 1,
                activePlayerName = playerName
            )
        }
        return game
    }

    fun onPlayerWon() {
        val session = _session.value ?: return
        _session.value = session.copy(
            localScore = session.localScore + 1,
            activePlayerName = playerName
        )
        startNewRound(session)
    }

    fun onBotWon() {
        val session = _session.value ?: return
        _session.value = session.copy(
            remoteScore = session.remoteScore + 1,
            activePlayerName = playerName
        )
        startNewRound(session)
    }

    private fun startNewRound(session: MultiplayerSession) {
        val newSeed = session.seed + session.localScore + session.remoteScore
        val level = Class2EVSGenerator.generate(newSeed, session.localScore + session.remoteScore + 1, session.difficulty)
        val game = Class2EVSEngine.createInitialGame(level)
        playerGame = game
        botGame = game
    }

    fun end() {
        _session.value = null
        playerGame = null
        botGame = null
    }
}
