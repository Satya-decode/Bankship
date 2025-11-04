package com.example.bankship.ViewModel

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import com.example.bankship.Domain.Profile
import com.example.bankship.Repository.ProfileRepo

class ProfileViewModel: ViewModel() {
    private val repository: ProfileRepo = ProfileRepo()
    val profileLiveData: LiveData<Profile> = repository.getProfileLiveData()
}