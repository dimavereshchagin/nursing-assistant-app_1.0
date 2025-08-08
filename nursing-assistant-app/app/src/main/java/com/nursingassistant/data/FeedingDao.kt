package com.nursingassistant.data

import androidx.room.*
import com.nursingassistant.domain.Feeding

@Dao
interface FeedingDao {
    @Query("SELECT * FROM feeding WHERE endTime IS NULL AND childId = :childId LIMIT 1")
    suspend fun getActiveFeeding(childId: Int): Feeding?

    @Insert
    suspend fun insert(feeding: Feeding): Long

    @Update
    suspend fun update(feeding: Feeding)

    @Query("SELECT * FROM feeding WHERE childId = :childId ORDER BY startTime DESC LIMIT 50")
    suspend fun getAllFeedings(childId: Int): List<Feeding>
}