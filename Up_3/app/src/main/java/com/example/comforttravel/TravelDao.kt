package com.example.comforttravel

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query


@Dao
interface TravelDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insert(travel: Travel)

    @Query("SELECT * FROM travels ORDER BY id DESC")
    fun getAllTravels(): List<Travel>  // ← НЕ suspend!

    @Delete
    fun delete(travel: Travel)
}