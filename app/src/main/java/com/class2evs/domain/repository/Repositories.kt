package com.class2evs.domain.repository

import com.class2evs.domain.model.Achievement
import com.class2evs.domain.model.ChallengeRecord
import com.class2evs.domain.model.ChallengeType
import com.class2evs.domain.model.Class2EVSGame
import com.class2evs.domain.model.Class2EVSLevel
import com.class2evs.domain.model.Difficulty
import com.class2evs.domain.model.EconomyState
import com.class2evs.domain.model.PuzzleProfile
import com.class2evs.domain.model.UserStats
import kotlinx.coroutines.flow.Flow

interface GameRepository {
    suspend fun createNewGame(difficulty: Difficulty, levelNumber: Int): Class2EVSGame
    suspend fun createGameFromSeed(seed: Long, levelNumber: Int, difficulty: Difficulty): Class2EVSGame
    suspend fun createTutorialGame(tutorialIndex: Int): Class2EVSGame?
    suspend fun createEndlessGame(wave: Int): Class2EVSGame
    suspend fun saveGame(game: Class2EVSGame): Long
    suspend fun getGame(gameId: Long): Class2EVSGame?
    suspend fun getInProgressGame(): Class2EVSGame?
    fun observeInProgressGame(): Flow<Class2EVSGame?>
    suspend fun completeGame(game: Class2EVSGame): Class2EVSGame
    suspend fun abandonGame(gameId: Long)
    suspend fun getLevel(seed: Long, levelNumber: Int, difficulty: Difficulty): Class2EVSLevel
}

interface ChallengeRepository {
    suspend fun getChallenge(type: ChallengeType, key: String): ChallengeRecord?
    suspend fun createChallenge(type: ChallengeType, key: String, difficulty: Difficulty): ChallengeRecord
    suspend fun resolveActiveChallenge(type: ChallengeType): ChallengeRecord
    fun observeActiveChallenge(type: ChallengeType): Flow<ChallengeRecord?>
    suspend fun completeChallenge(record: ChallengeRecord, timeSeconds: Long, moves: Int): ChallengeRecord
    fun observeChallengeHistory(type: ChallengeType): Flow<List<ChallengeRecord>>
    suspend fun getCurrentStreak(type: ChallengeType): Int
    suspend fun getChallengeGame(record: ChallengeRecord): Class2EVSGame
}

interface ProgressionRepository {
    fun observeStats(): Flow<UserStats>
    suspend fun getStats(): UserStats
    suspend fun updateStatsAfterGame(game: Class2EVSGame)
    suspend fun grantChallengeRewards(rewardCoins: Int, rewardXp: Int)
    fun observePuzzleProfile(): Flow<PuzzleProfile>
    suspend fun getPuzzleProfile(): PuzzleProfile
    fun observeAchievements(): Flow<List<Achievement>>
    suspend fun checkAndUnlockAchievements(
        game: Class2EVSGame,
        sameDevicePlayed: Boolean = false
    ): List<Achievement>
    fun observeEconomy(): Flow<EconomyState>
    suspend fun getEconomy(): EconomyState
    suspend fun spendCoins(amount: Int): Boolean
    suspend fun earnCoins(amount: Int)
    suspend fun unlockTheme(themeId: String): Boolean
}

interface PreferencesRepository {
    fun getUserPreferences(): Flow<com.class2evs.domain.model.UserPreferences>
    suspend fun updatePreferences(transform: (com.class2evs.domain.model.UserPreferences) -> com.class2evs.domain.model.UserPreferences)
    suspend fun getCampaignLevel(difficulty: Difficulty): Int
    suspend fun advanceCampaignLevel(difficulty: Difficulty): Int
}
