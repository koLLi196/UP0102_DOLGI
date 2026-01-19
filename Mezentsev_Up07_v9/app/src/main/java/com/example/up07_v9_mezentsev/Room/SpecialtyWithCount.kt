package com.example.up07_v9_mezentsev.Room

import androidx.room.Embedded
import androidx.room.ColumnInfo

data class SpecialtyWithCount(
    @Embedded val specialty: Specialty,

    @ColumnInfo(name = "studentCount")
    val studentCount: Int
)