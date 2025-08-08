package com.nursingassistant.data

import androidx.room.*
import com.nursingassistant.domain.Sleep

@Dao
interface SleepDao {
    @Query("SELECT * FROM sleep WHERE endTime IS NULL AND childId = :childId LIMIT 1")
    suspend fun getActiveSleep(childId: Int): Sleep?

    @Insert
    suspend fun insert(sleep: Sleep): Long

    @Update
    suspend fun update(sleep: Sleep)

    @Query("SELECT * FROM sleep WHERE childId = :childId ORDER BY startTime DESC LIMIT 50")
    suspend fun getAllSleeps(childId: Int): List<Sleep>
}