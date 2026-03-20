package com.jaipur.tourism.data.remote.dto

import com.google.gson.annotations.SerializedName

// ── Auth ────────────────────────────────────
data class LoginRequest(val username: String, val password: String)
data class RegisterRequest(
    val email: String,
    val username: String,
    val password: String,
    @SerializedName("first_name") val firstName: String = "",
    @SerializedName("last_name") val lastName: String = ""
)
data class AuthResponse(
    val token: String,
    @SerializedName("user_id") val userId: Int,
    val email: String,
    val username: String = ""
)
data class UserProfileDto(
    val id: Int,
    val email: String,
    val username: String,
    @SerializedName("first_name") val firstName: String = "",
    @SerializedName("last_name") val lastName: String = "",
    val avatar: String? = null,
    val nationality: String = "",
    @SerializedName("preferred_language") val preferredLanguage: String = "en"
)

// ── Destinations ────────────────────────────
data class DestinationDto(
    val id: Int,
    val name: String,
    val description: String,
    val latitude: Double,
    val longitude: Double,
    val category: String,
    @SerializedName("image_url") val imageUrl: String = "",
    @SerializedName("entry_fee") val entryFee: Double? = null,
    @SerializedName("opening_hours") val openingHours: String = "",
    val rating: Double = 0.0,
    @SerializedName("is_featured") val isFeatured: Boolean = false,
    @SerializedName("distance_km") val distanceKm: Double? = null
)

data class PaginatedResponse<T>(
    val count: Int,
    val next: String?,
    val previous: String?,
    val results: List<T>
)

// ── Hotels ──────────────────────────────────
data class HotelDto(
    val id: Int,
    val name: String,
    val description: String,
    @SerializedName("star_rating") val starRating: Int,
    val address: String,
    val latitude: Double = 0.0,
    val longitude: Double = 0.0,
    val thumbnail: String = "",
    val amenities: List<String> = emptyList(),
    @SerializedName("avg_rating") val avgRating: Double = 0.0,
    @SerializedName("min_price") val minPrice: Double = 0.0,
    val rooms: List<RoomDto> = emptyList()
)

data class RoomDto(
    val id: Int,
    @SerializedName("room_type") val roomType: String,
    @SerializedName("price_per_night") val pricePerNight: Double,
    @SerializedName("max_occupancy") val maxOccupancy: Int,
    @SerializedName("is_ac") val isAc: Boolean = true,
    @SerializedName("has_balcony") val hasBalcony: Boolean = false,
    @SerializedName("available_count") val availableCount: Int = 0,
    val description: String = ""
)

data class HotelBookingRequest(
    @SerializedName("room_id") val roomId: Int,
    @SerializedName("check_in") val checkIn: String,
    @SerializedName("check_out") val checkOut: String,
    val guests: Int,
    @SerializedName("special_requests") val specialRequests: String = "",
    @SerializedName("total_price") val totalPrice: Double
)

data class HotelBookingDto(
    val id: Int,
    @SerializedName("hotel_name") val hotelName: String = "",
    @SerializedName("room_type") val roomType: String = "",
    @SerializedName("check_in") val checkIn: String,
    @SerializedName("check_out") val checkOut: String,
    val guests: Int,
    @SerializedName("total_price") val totalPrice: Double,
    val status: String,
    @SerializedName("payment_ref") val paymentRef: String = ""
)

// ── Packages ────────────────────────────────
data class TravelPackageDto(
    val id: Int,
    val name: String,
    val description: String,
    val category: String,
    @SerializedName("duration_days") val durationDays: Int,
    @SerializedName("price_per_person") val pricePerPerson: Double,
    @SerializedName("max_group_size") val maxGroupSize: Int,
    @SerializedName("thumbnail_url") val thumbnailUrl: String = "",
    val inclusions: List<String> = emptyList(),
    val exclusions: List<String> = emptyList(),
    @SerializedName("departure_dates") val departureDates: List<String> = emptyList(),
    val itinerary: Map<String, Any> = emptyMap()
)

data class PackageBookingRequest(
    @SerializedName("travel_date") val travelDate: String,
    @SerializedName("num_travelers") val numTravelers: Int,
    @SerializedName("total_price") val totalPrice: Double
)

// ── Emergency ───────────────────────────────
data class EmergencyContactDto(
    val id: Int,
    val name: String,
    val category: String,
    val phone: String,
    val description: String,
    val icon: String = "📞"
)

// ── Reviews ──────────────────────────────────
data class ReviewDto(
    val id: Int,
    val user: String,
    val rating: Int,
    val text: String,
    @SerializedName("created_at") val createdAt: String
)

data class ReviewRequest(
    val rating: Int,
    val text: String,
    @SerializedName("content_type") val contentType: String,
    @SerializedName("object_id") val objectId: Int
)
