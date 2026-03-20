package com.jaipur.tourism.data.remote

import com.jaipur.tourism.data.remote.dto.*
import retrofit2.Response
import retrofit2.http.*

interface JaipurApiService {

    // ── Auth ──────────────────────────────────────
    @POST("api/auth/register/")
    suspend fun register(@Body request: RegisterRequest): Response<UserProfileDto>

    @POST("api/auth/login/")
    suspend fun login(@Body request: LoginRequest): Response<AuthResponse>

    @POST("api/auth/logout/")
    suspend fun logout(): Response<Unit>

    @GET("api/auth/me/")
    suspend fun getProfile(): Response<UserProfileDto>

    @PATCH("api/auth/me/")
    suspend fun updateProfile(@Body data: Map<String, String>): Response<UserProfileDto>

    // ── Destinations ──────────────────────────────
    @GET("api/destinations/")
    suspend fun getDestinations(
        @Query("category") category: String? = null,
        @Query("search") search: String? = null,
        @Query("ordering") ordering: String? = "-rating",
        @Query("page") page: Int = 1
    ): Response<PaginatedResponse<DestinationDto>>

    @GET("api/destinations/featured/")
    suspend fun getFeaturedDestinations(): Response<List<DestinationDto>>

    @GET("api/destinations/nearby/")
    suspend fun getNearbyDestinations(
        @Query("lat") lat: Double,
        @Query("lng") lng: Double,
        @Query("radius_km") radiusKm: Double = 10.0
    ): Response<List<DestinationDto>>

    @GET("api/destinations/{id}/")
    suspend fun getDestination(@Path("id") id: Int): Response<DestinationDto>

    @POST("api/destinations/{id}/bookmark/")
    suspend fun toggleBookmark(@Path("id") id: Int): Response<Map<String, Any>>

    @GET("api/destinations/my_bookmarks/")
    suspend fun getMyBookmarks(): Response<List<DestinationDto>>

    // ── Hotels ────────────────────────────────────
    @GET("api/hotels/")
    suspend fun getHotels(
        @Query("star_rating") starRating: Int? = null,
        @Query("min_price") minPrice: Double? = null,
        @Query("max_price") maxPrice: Double? = null,
        @Query("search") search: String? = null,
        @Query("page") page: Int = 1
    ): Response<PaginatedResponse<HotelDto>>

    @GET("api/hotels/{id}/")
    suspend fun getHotel(@Path("id") id: Int): Response<HotelDto>

    @POST("api/hotels/{id}/book/")
    suspend fun bookHotel(
        @Path("id") id: Int,
        @Body request: HotelBookingRequest
    ): Response<HotelBookingDto>

    @POST("api/hotels/{id}/review/")
    suspend fun reviewHotel(
        @Path("id") id: Int,
        @Body request: ReviewRequest
    ): Response<ReviewDto>

    @GET("api/bookings/hotels/")
    suspend fun getMyHotelBookings(): Response<List<HotelBookingDto>>

    @POST("api/bookings/hotels/{id}/cancel/")
    suspend fun cancelHotelBooking(@Path("id") id: Int): Response<HotelBookingDto>

    // ── Packages ──────────────────────────────────
    @GET("api/packages/")
    suspend fun getPackages(
        @Query("category") category: String? = null,
        @Query("page") page: Int = 1
    ): Response<PaginatedResponse<TravelPackageDto>>

    @GET("api/packages/{id}/")
    suspend fun getPackage(@Path("id") id: Int): Response<TravelPackageDto>

    @POST("api/packages/{id}/book/")
    suspend fun bookPackage(
        @Path("id") id: Int,
        @Body request: PackageBookingRequest
    ): Response<Map<String, Any>>

    @GET("api/bookings/packages/")
    suspend fun getMyPackageBookings(): Response<List<Map<String, Any>>>

    // ── Emergency ─────────────────────────────────
    @GET("api/emergency/")
    suspend fun getEmergencyContacts(
        @Query("category") category: String? = null
    ): Response<PaginatedResponse<EmergencyContactDto>>
}
