package com.arasan.testapp.data.repository

import com.arasan.testapp.data.local.dao.ProfileDao
import com.arasan.testapp.data.local.entity.Profile
import jakarta.inject.Inject
import jakarta.inject.Singleton


@Singleton
class ProfileRepository @Inject constructor(
    private val aProfile: ProfileDao,
) {
    val allProfiles = aProfile.getAllProfiles()
    suspend fun insert(profile: Profile) = aProfile.insert(profile)
    suspend fun getCount(): Int = aProfile.getCount()
    suspend fun deleteProfile(profile: Profile) = aProfile.deleteProfile(profile)
}