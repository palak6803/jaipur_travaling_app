package com.jaipur.tourism.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "destinations")
data class DestinationEntity(
    @PrimaryKey val id: Int,
    val name: String,
    val description: String,
    val latitude: Double,
    val longitude: Double,
    val category: String,
    val imageUrl: String,
    val entryFee: Double?,
    val openingHours: String,
    val rating: Double,
    val isFeatured: Boolean,
    val offlineAvailable: Boolean,
    val cachedAt: Long = System.currentTimeMillis()
)
