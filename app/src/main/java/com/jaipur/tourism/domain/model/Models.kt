package com.jaipur.tourism.domain.model

// ═══ Destination ═══════════════════════════
data class Destination(
    val id: Int,
    val name: String,
    val description: String,
    val latitude: Double,
    val longitude: Double,
    val category: DestinationCategory,
    val imageUrl: String,
    val entryFee: Double?,
    val openingHours: String,
    val rating: Double,
    val isFeatured: Boolean,
    val distanceKm: Double? = null,
    val isBookmarked: Boolean = false
)

enum class DestinationCategory {
    HERITAGE, NATURE, FOOD, SHOPPING, SPIRITUAL, HOTEL, ALL;

    fun displayName() = when (this) {
        HERITAGE -> "Heritage"
        NATURE -> "Nature"
        FOOD -> "Food"
        SHOPPING -> "Shopping"
        SPIRITUAL -> "Spiritual"
        HOTEL -> "Hotel"
        ALL -> "All"
    }

    fun emoji() = when (this) {
        HERITAGE -> "🏛️"
        NATURE -> "🌿"
        FOOD -> "🍛"
        SHOPPING -> "🛍️"
        SPIRITUAL -> "🕌"
        HOTEL -> "🏨"
        ALL -> "✨"
    }
}

// ═══ Hotel ════════════════════════════════
data class Hotel(
    val id: Int,
    val name: String,
    val description: String,
    val starRating: Int,
    val address: String,
    val latitude: Double,
    val longitude: Double,
    val thumbnail: String,
    val amenities: List<String>,
    val avgRating: Double,
    val minPrice: Double,
    val distanceKm: Double? = null,
    val rooms: List<Room> = emptyList()
)

data class Room(
    val id: Int,
    val roomType: String,
    val pricePerNight: Double,
    val maxOccupancy: Int,
    val isAc: Boolean,
    val hasBalcony: Boolean,
    val availableCount: Int,
    val description: String = ""
)

// ═══ Booking ══════════════════════════════
data class HotelBooking(
    val id: Int,
    val hotelId: Int = 0,
    val hotelName: String,
    val roomType: String,
    val checkIn: String,
    val checkOut: String,
    val guests: Int,
    val totalPrice: Double,
    val status: BookingStatus,
    val paymentRef: String = ""
)

enum class BookingStatus { PENDING, CONFIRMED, CANCELLED, COMPLETED }

// ═══ Travel Package ═══════════════════════
data class TravelPackage(
    val id: Int,
    val name: String,
    val description: String,
    val category: String,
    val durationDays: Int,
    val pricePerPerson: Double,
    val maxGroupSize: Int,
    val thumbnailUrl: String,
    val inclusions: List<String>,
    val exclusions: List<String>,
    val departureDates: List<String>,
    val itinerary: Map<String, Any>
)

// ═══ Emergency Contact ════════════════════
data class EmergencyContact(
    val id: Int,
    val name: String,
    val category: EmergencyCategory,
    val phone: String,
    val description: String,
    val icon: String = "📞"
)

enum class EmergencyCategory {
    POLICE, MEDICAL, FIRE, TOURIST_HELPLINE, EMBASSY, TRANSPORT;

    fun displayName() = when (this) {
        POLICE -> "Police"
        MEDICAL -> "Medical"
        FIRE -> "Fire"
        TOURIST_HELPLINE -> "Tourism"
        EMBASSY -> "Embassy"
        TRANSPORT -> "Transport"
    }
}

// ═══ User ═════════════════════════════════
data class User(
    val id: Int,
    val email: String,
    val username: String,
    val firstName: String = "",
    val lastName: String = "",
    val avatar: String? = null,
    val nationality: String = "",
    val preferredLanguage: String = "en"
)

// ═══ Food & Shopping ══════════════════════
data class FoodItem(
    val id: Int,
    val name: String,
    val emoji: String,
    val description: String,
    val where: String,
    val priceRange: String,
    val type: String
)

data class Restaurant(
    val id: Int,
    val name: String,
    val cuisine: String,
    val priceRange: String,
    val rating: Double,
    val address: String,
    val type: String,
    val isVeg: Boolean
)

data class Bazaar(
    val id: Int,
    val name: String,
    val specialty: String,
    val description: String,
    val timings: String,
    val tip: String
)
