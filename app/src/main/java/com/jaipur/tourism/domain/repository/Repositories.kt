package com.jaipur.tourism.domain.repository

import com.jaipur.tourism.domain.model.*
import kotlinx.coroutines.flow.Flow

interface DestinationRepository {
    fun getDestinations(category: String? = null, search: String? = null): Flow<List<Destination>>
    fun getFeaturedDestinations(): Flow<List<Destination>>
    suspend fun getNearbyDestinations(lat: Double, lng: Double, radiusKm: Double): List<Destination>
    suspend fun getDestination(id: Int): Destination?
    suspend fun toggleBookmark(id: Int): Boolean
    fun getMyBookmarks(): Flow<List<Destination>>
    suspend fun refreshDestinations()
}

interface HotelRepository {
    fun getHotels(starRating: Int? = null, minPrice: Double? = null, maxPrice: Double? = null): Flow<List<Hotel>>
    suspend fun getHotel(id: Int): Hotel?
    suspend fun bookHotel(
        hotelId: Int, roomId: Int, checkIn: String, checkOut: String,
        guests: Int, totalPrice: Double
    ): HotelBooking
    fun getMyHotelBookings(): Flow<List<HotelBooking>>
    suspend fun cancelHotelBooking(id: Int)
    suspend fun refreshHotels()
}

interface PackageRepository {
    suspend fun getPackages(category: String? = null): List<TravelPackage>
    suspend fun getPackage(id: Int): TravelPackage?
    suspend fun bookPackage(packageId: Int, travelDate: String, numTravelers: Int, totalPrice: Double): Boolean
}

interface EmergencyRepository {
    fun getEmergencyContacts(category: String? = null): Flow<List<EmergencyContact>>
    suspend fun refreshEmergencyContacts()
}

interface AuthRepository {
    suspend fun login(email: String, password: String): User
    suspend fun register(email: String, username: String, password: String): Boolean
    suspend fun logout()
    suspend fun getProfile(): User?
    fun isLoggedIn(): Boolean
    fun getSavedToken(): String?
}
