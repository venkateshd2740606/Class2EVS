package com.class2evs.engine

import com.class2evs.domain.model.Difficulty

object TutorialLevels {

    val all = (0 until 3).map { index ->
        Class2EVSGenerator.buildLevel(
            seed = index + 1L,
            levelNumber = index + 1,
            difficulty = Difficulty.BEGINNER,
            lessonIndex = index,
            isTutorial = true
        )
    }

    fun getTutorialLevel(index: Int) = all.getOrNull(index)
}
