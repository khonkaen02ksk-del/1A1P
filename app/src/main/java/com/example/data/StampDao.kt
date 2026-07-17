package com.example.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface StampDao {
    @Query("SELECT * FROM stamps ORDER BY timestamp ASC")
    fun getAllStamps(): Flow<List<Stamp>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertStamp(stamp: Stamp)

    @Query("DELETE FROM stamps")
    suspend fun clearAllStamps()

    @Query("DELETE FROM stamps WHERE qrcode = :qrcode")
    suspend fun deleteStamp(qrcode: String)
}
