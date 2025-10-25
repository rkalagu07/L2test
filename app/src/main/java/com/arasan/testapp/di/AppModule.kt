package com.arasan.testapp.di

import android.content.Context
import androidx.room.Room
import com.arasan.testapp.data.local.database.AppDatabase
import com.arasan.testapp.data.local.dao.ProfileDao
import com.arasan.testapp.data.repository.ProfileRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import jakarta.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext app: Context): AppDatabase =
        Room.databaseBuilder(app, AppDatabase::class.java, "profile_db").build()

    @Provides fun provideProfileDao(db: AppDatabase) = db.profileDao()

    @Provides
    @Singleton
    fun provideRepository(profileDao: ProfileDao): ProfileRepository {
        return ProfileRepository(profileDao)
    }
}