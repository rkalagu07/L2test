package com.arasan.testapp.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.arasan.testapp.R
import com.arasan.testapp.data.local.entity.Profile
import com.arasan.testapp.data.repository.ProfileRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@HiltViewModel
class ProfileViewModel @Inject constructor(private val repository: ProfileRepository) : ViewModel() {

    val profiles = repository.allProfiles

    init {
        insertDummyProfilesIfEmpty()
    }

    private fun insertDummyProfilesIfEmpty() {
        viewModelScope.launch {
            if (repository.getCount() == 0) {
                val dummyProfiles = listOf(
                    Profile(name = "Priyanka", age = 23, height = "5'2\"", language = "Tamil", caste = "Nair", degree = "MBBS", occupation = "Doctor", location = "Chennai Tamil Nadu India", imageRes = R.drawable.a4),
                    Profile(name = "Jothi", age = 27, height = "5'10\"", language = "Tamil", caste = "Vanniyar", degree = "B.E", occupation = "Engineer", location = "Salem Tamil Nadu India", imageRes = R.drawable.a5),
                    Profile(name = "Berna", age = 25, height = "5'3\"", language = "Telugu", caste = "Reddy", degree = "MBA", occupation = "Manager", location = "Hyderabad AndraPradesh India", imageRes = R.drawable.a3),
                    Profile(name = "Roja", age = 29, height = "5'9\"", language = "Tamil", caste = "Naidu", degree = "B.Sc", occupation = "Designer", location = "Coimbatore Tamil Nadu India", imageRes = R.drawable.a6),
                    Profile(name = "Meena", age = 24, height = "5'4\"", language = "Kannada", caste = "Lingayat", degree = "B.Tech", occupation = "Developer", location = "Bangalore Karnataka India", imageRes = R.drawable.a7),
                    Profile(name = "Anu", age = 28, height = "6'0\"", language = "Malayalam", caste = "Nair", degree = "MCA", occupation = "Analyst", location = "Kochi Kerala India", imageRes = R.drawable.a8),
                    Profile(name = "Divya", age = 26, height = "5'1\"", language = "Tamil", caste = "Chettiar", degree = "B.Com", occupation = "Accountant", location = "Madurai Tamil Nadu India", imageRes = R.drawable.a9),
                    Profile(name = "Aarthy", age = 30, height = "5'11\"", language = "Tamil", caste = "Pillai", degree = "B.E", occupation = "Architect", location = "Trichy Tamil Nadu India", imageRes = R.drawable.a10),
                    Profile(name = "Lakshmi", age = 22, height = "5'0\"", language = "Telugu", caste = "Kamma", degree = "B.Sc", occupation = "Teacher", location = "Vijayawada AndraPradesh India", imageRes = R.drawable.a11),
                    Profile(name = "Nithiya", age = 31, height = "6'1\"", language = "Tamil", caste = "Gounder", degree = "MBA", occupation = "HR", location = "Erode Tamil Nadu India", imageRes = R.drawable.a12)
                )
                dummyProfiles.forEach { repository.insert(it) }
            }
        }
    }
    fun deleteProfile(profile: Profile, onSuccess: () -> Unit) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.deleteProfile(profile)
            onSuccess()
        }
    }
}