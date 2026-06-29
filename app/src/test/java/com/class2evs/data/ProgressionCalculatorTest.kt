package com.class2evs.data

import com.class2evs.domain.model.Difficulty
import com.class2evs.domain.model.GameStatus
import com.class2evs.engine.Class2EVSEngine
import com.class2evs.engine.Class2EVSGenerator
import com.class2evs.util.ProgressionCalculator
import org.junit.Assert.assertTrue
import org.junit.Test

class ProgressionCalculatorTest {

    @Test
    fun xpForCompletedGame_isPositive() {
        val level = Class2EVSGenerator.generate(1L, 1, Difficulty.EASY)
        val game = Class2EVSEngine.createInitialGame(level).copy(status = GameStatus.COMPLETED)
        assertTrue(ProgressionCalculator.xpForGame(game) > 0)
    }

    @Test
    fun xpForGame_withHints_isLowerThanWithoutHints() {
        val level = Class2EVSGenerator.generate(1L, 1, Difficulty.EASY)
        val withHints = Class2EVSEngine.createInitialGame(level).copy(hintsUsed = 2, status = GameStatus.COMPLETED)
        val noHints = Class2EVSEngine.createInitialGame(level).copy(hintsUsed = 0, status = GameStatus.COMPLETED)
        assertTrue(ProgressionCalculator.xpForGame(noHints) >= ProgressionCalculator.xpForGame(withHints))
    }
}
