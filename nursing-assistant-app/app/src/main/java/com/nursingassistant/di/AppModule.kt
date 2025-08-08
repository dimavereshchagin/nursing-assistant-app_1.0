package com.nursingassistant.di

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore
import com.nursingassistant.data.AppDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext app: Context) = AppDatabase.getDatabase(app)

    @Provides
    @Singleton
    fun provideFeedingDao(db: AppDatabase) = db.feedingDao()

    @Provides
    @Singleton
    fun provideSleepDao(db: AppDatabase) = db.sleepDao()

    @Provides
    @Singleton
    fun provideDataStore(@ApplicationContext app: Context) = app.dataStore
}