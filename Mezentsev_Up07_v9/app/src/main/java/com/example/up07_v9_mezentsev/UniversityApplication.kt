package com.example.up07_v9_mezentsev

import android.app.Application
import com.example.up07_v9_mezentsev.Room.UniversityDatabase
import com.example.up07_v9_mezentsev.Room.UniversityRepository

class UniversityApplication : Application() {

    val database by lazy { UniversityDatabase.getDatabase(this) }
    val repository by lazy { UniversityRepository(database) }
}