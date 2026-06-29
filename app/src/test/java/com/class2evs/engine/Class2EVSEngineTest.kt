package com.class2evs.engine

import com.class2evs.domain.model.Difficulty
import com.class2evs.domain.model.GameStatus
import com.class2evs.domain.model.EvsStepMode
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class Class2EVSEngineTest {

    @Test
    fun tutorialLevel_isValid() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        assertTrue(Class2EVSEngine.validateLevel(level))
    }

    @Test
    fun nextStoryLine_advancesThroughStory() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = Class2EVSEngine.createInitialGame(level)
        assertEquals(0, game.currentStoryLineIndex)
        game = Class2EVSEngine.nextStoryLine(game)
        assertEquals(1, game.currentStoryLineIndex)
    }

    @Test
    fun nextStep_advancesFromStoryToQuiz() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = Class2EVSEngine.createInitialGame(level)
        repeat(level.lesson.storyLines.size - 1) {
            game = Class2EVSEngine.nextStoryLine(game)
        }
        game = Class2EVSEngine.nextStep(game)
        assertEquals(EvsStepMode.QUIZ, game.currentStep)
    }

    @Test
    fun selectQuizAnswer_correctAdvancesToSticker() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = Class2EVSEngine.createInitialGame(level)
        repeat(level.lesson.storyLines.size - 1) { game = Class2EVSEngine.nextStoryLine(game) }
        game = Class2EVSEngine.nextStep(game)
        game = Class2EVSEngine.selectQuizAnswer(game, level.lesson.quizCorrectIndex)
        assertTrue(game.lastAnswerCorrect == true)
        game = Class2EVSEngine.nextStep(game)
        assertEquals(EvsStepMode.STICKER, game.currentStep)
    }

    @Test
    fun collectSticker_completesLevel() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = Class2EVSEngine.createInitialGame(level)
        repeat(level.lesson.storyLines.size - 1) { game = Class2EVSEngine.nextStoryLine(game) }
        game = Class2EVSEngine.nextStep(game)
        game = Class2EVSEngine.selectQuizAnswer(game, level.lesson.quizCorrectIndex)
        game = Class2EVSEngine.nextStep(game)
        game = Class2EVSEngine.collectSticker(game)
        assertTrue(game.isCompleted)
        assertTrue(game.stickersEarned.contains(level.lesson.stickerReward))
    }

    @Test
    fun evsLessonBank_hasAtLeast15Lessons() {
        assertTrue(EvsLessonBank.all.size >= 15)
    }

    @Test
    fun generatedLevel_isValid() {
        val level = Class2EVSGenerator.generate(12345L, 1, Difficulty.EASY)
        assertTrue(Class2EVSEngine.validateLevel(level))
    }

    @Test
    fun applyHint_eliminatesWrongOption() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = Class2EVSEngine.createInitialGame(level)
        repeat(level.lesson.storyLines.size - 1) { game = Class2EVSEngine.nextStoryLine(game) }
        game = Class2EVSEngine.nextStep(game)
        assertTrue(Class2EVSEngine.canApplyHint(game))
        val hinted = Class2EVSEngine.applyHint(game)
        assertTrue(hinted.eliminatedQuizOptions.isNotEmpty())
        assertFalse(hinted.eliminatedQuizOptions.contains(level.lesson.quizCorrectIndex))
    }
}
