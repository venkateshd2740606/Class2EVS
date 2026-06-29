package com.class2evs.di

import android.content.Context
import androidx.room.Room
import com.class2evs.data.local.database.Class2EVSDatabase
import com.class2evs.data.local.database.dao.AchievementDao
import com.class2evs.data.local.database.dao.ChallengeDao
import com.class2evs.data.local.database.dao.EconomyDao
import com.class2evs.data.local.database.dao.GameDao
import com.class2evs.data.local.database.dao.ProfileDao
import com.class2evs.data.local.database.dao.StatsDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): Class2EVSDatabase =
        Room.databaseBuilder(context, Class2EVSDatabase::class.java, "class2evs.db")
            .fallbackToDestructiveMigration()
            .build()

    @Provides fun provideGameDao(db: Class2EVSDatabase): GameDao = db.gameDao()
    @Provides fun provideStatsDao(db: Class2EVSDatabase): StatsDao = db.statsDao()
    @Provides fun provideAchievementDao(db: Class2EVSDatabase): AchievementDao = db.achievementDao()
    @Provides fun provideChallengeDao(db: Class2EVSDatabase): ChallengeDao = db.challengeDao()
    @Provides fun provideEconomyDao(db: Class2EVSDatabase): EconomyDao = db.economyDao()
    @Provides fun provideProfileDao(db: Class2EVSDatabase): ProfileDao = db.profileDao()
}
