package com.jaipur.tourism.data.local.dao

import androidx.room.*
import com.jaipur.tourism.data.local.entity.BookingEntity
import com.jaipur.tourism.data.local.entity.EmergencyContactEntity
import com.jaipur.tourism.data.local.entity.HotelEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface HotelDao {
    @Query("SELECT * FROM hotels ORDER BY starRating DESC")
    fun getAllHotels(): Flow<List<HotelEntity>>

    @Query("SELECT * FROM hotels WHERE starRating = :stars ORDER BY avgRating DESC")
    fun getByStarRating(stars: Int): Flow<List<HotelEntity>>

    @Query("SELECT * FROM hotels WHERE id = :id")
    suspend fun getById(id: Int): HotelEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(hotels: List<HotelEntity>)

    @Query("DELETE FROM hotels")
    suspend fun clearAll()
}

@Dao
interface BookingDao {
    @Query("SELECT * FROM hotel_bookings ORDER BY createdAt DESC")
    fun getAllBookings(): Flow<List<BookingEntity>>

    @Query("SELECT * FROM hotel_bookings WHERE status = :status ORDER BY createdAt DESC")
    fun getByStatus(status: String): Flow<List<BookingEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(booking: BookingEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(bookings: List<BookingEntity>)

    @Query("UPDATE hotel_bookings SET status = 'CANCELLED' WHERE id = :id")
    suspend fun cancelBooking(id: Int)

    @Query("DELETE FROM hotel_bookings WHERE id = :id")
    suspend fun deleteBooking(id: Int)
}

@Dao
interface EmergencyDao {
    @Query("SELECT * FROM emergency_contacts ORDER BY category, name")
    fun getAllContacts(): Flow<List<EmergencyContactEntity>>

    @Query("SELECT * FROM emergency_contacts WHERE category = :category")
    fun getByCategory(category: String): Flow<List<EmergencyContactEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(contacts: List<EmergencyContactEntity>)

    @Query("SELECT COUNT(*) FROM emergency_contacts")
    suspend fun count(): Int
}
