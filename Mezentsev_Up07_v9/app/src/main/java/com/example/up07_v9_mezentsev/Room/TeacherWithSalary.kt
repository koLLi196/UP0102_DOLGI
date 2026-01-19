package com.example.up07_v9_mezentsev.Room

import androidx.room.Embedded

data class TeacherWithSalary(
    @Embedded val teacher: Teacher,
    val totalHours: Int,
    val effectiveHourlyRate: Double,
    val annualSalary: Double
)