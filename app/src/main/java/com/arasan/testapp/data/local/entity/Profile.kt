package com.arasan.testapp.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "profiles")
data class Profile(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val age: Int,
    val height: String,
    val language: String,
    val caste: String,
    val degree: String,
    val occupation: String,
    val location: String,
    val imageRes: Int
)
