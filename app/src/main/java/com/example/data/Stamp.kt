package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "stamps")
data class Stamp(
    @PrimaryKey val qrcode: String,
    val stationId: Int,
    val timestamp: Long = System.currentTimeMillis()
)
