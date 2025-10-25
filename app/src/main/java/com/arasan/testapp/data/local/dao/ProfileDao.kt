package com.arasan.testapp.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.lifecycle.LiveData
import androidx.room.Delete
import androidx.room.OnConflictStrategy
import com.arasan.testapp.data.local.entity.Profile

@Dao
interface ProfileDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(profile: Profile)

    @Query("SELECT * FROM profiles")
    fun getAllProfiles(): LiveData<List<Profile>>

    @Query("SELECT COUNT(*) FROM profiles")
    suspend fun getCount(): Int

    @Delete
    suspend fun deleteProfile(profile: Profile)

}