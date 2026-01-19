package com.example.up07_v9_mezentsev.Room

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "students")
data class Student(
    @PrimaryKey(autoGenerate = true)
    val studentId: Int = 0,

    val fullName: String,
    val birthDate: Long,
    val certificateScore: Double,
    val email: String? = null,
    val password: String? = null
)