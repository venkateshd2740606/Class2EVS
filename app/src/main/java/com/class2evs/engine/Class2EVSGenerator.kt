package com.class2evs.engine

import com.class2evs.domain.model.Difficulty
import com.class2evs.domain.model.GenerationProfile
import com.class2evs.domain.model.Class2EVSLevel

object Class2EVSGenerator {

    fun generate(
        seed: Long,
        levelNumber: Int,
        difficulty: Difficulty,
        generationProfile: GenerationProfile = GenerationProfile()
    ): Class2EVSLevel {
        val lessonIndex = resolveLessonIndex(levelNumber, generationProfile)
        return buildLevel(seed, levelNumber, difficulty, lessonIndex, isEndless = difficulty == Difficulty.ENDLESS)
    }

    fun generateForChallenge(
        seed: Long,
        levelNumber: Int,
        difficulty: Difficulty
    ): Class2EVSLevel = generate(seed, levelNumber, difficulty)

    fun seedFromLevelNumber(levelNumber: Int, difficulty: Difficulty): Long {
        val difficultyOffset = difficulty.ordinal * 100_000L
        return levelNumber.toLong() * 9973L + difficultyOffset + 42L
    }

    fun formatShareText(seed: Long, levelNumber: Int, difficulty: Difficulty): String =
        "Kids EVS Level\nSeed: $seed\nLevel: $levelNumber\nDifficulty: ${difficulty.name}"

    fun buildLevel(
        seed: Long,
        levelNumber: Int,
        difficulty: Difficulty,
        lessonIndex: Int,
        isTutorial: Boolean = false,
        isEndless: Boolean = false,
        isReview: Boolean = false
    ): Class2EVSLevel {
        val lesson = EvsLessonBank.byIndex(lessonIndex)
        return Class2EVSLevel(
            seed = seed,
            levelNumber = levelNumber,
            difficulty = difficulty,
            lesson = lesson,
            isTutorial = isTutorial,
            isEndless = isEndless,
            isReview = isReview
        )
    }

    private fun resolveLessonIndex(levelNumber: Int, profile: GenerationProfile): Int {
        val base = (levelNumber - 1).coerceAtLeast(0) % EvsLessonBank.all.size
        return (base + profile.lessonOffsetModifier).coerceIn(0, EvsLessonBank.all.lastIndex)
    }
}
