package com.jaipur.tourism.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "hotels")
data class HotelEntity(
    @PrimaryKey val id: Int,
    val name: String,
    val description: String,
    val starRating: Int,
    val address: String,
    val latitude: Double,
    val longitude: Double,
    val thumbnail: String,
    val amenitiesJson: String,  // JSON array stored as String
    val avgRating: Double,
    val minPrice: Double,
    val cachedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "hotel_bookings")
data class BookingEntity(
    @PrimaryKey val id: Int,
    val hotelId: Int,
    val hotelName: String,
    val roomType: String,
    val checkIn: String,
    val checkOut: String,
    val guests: Int,
    val totalPrice: Double,
    val status: String,
    val paymentRef: String = "",
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "emergency_contacts")
data class EmergencyContactEntity(
    @PrimaryKey val id: Int,
    val name: String,
    val category: String,
    val phone: String,
    val description: String,
    val icon: String = "📞"
)
