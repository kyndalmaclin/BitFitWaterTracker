package com.example.bitfitwatertracker

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface WaterEntryDao {

    @Insert
    suspend fun insert(entry: WaterEntry)

    @Query("SELECT * FROM water_entries ORDER BY id DESC")
    fun getAllEntries(): LiveData<List<WaterEntry>>
}

