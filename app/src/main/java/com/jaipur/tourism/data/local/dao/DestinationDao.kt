package com.jaipur.tourism.data.local.dao

import androidx.room.*
import com.jaipur.tourism.data.local.entity.DestinationEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface DestinationDao {

    @Query("SELECT * FROM destinations ORDER BY isFeatured DESC, rating DESC")
    fun getAllDestinations(): Flow<List<DestinationEntity>>

    @Query("SELECT * FROM destinations WHERE isFeatured = 1 ORDER BY rating DESC")
    fun getFeaturedDestinations(): Flow<List<DestinationEntity>>

    @Query("SELECT * FROM destinations WHERE category = :category ORDER BY rating DESC")
    fun getByCategory(category: String): Flow<List<DestinationEntity>>

    @Query("SELECT * FROM destinations WHERE name LIKE '%' || :query || '%' OR description LIKE '%' || :query || '%'")
    fun search(query: String): Flow<List<DestinationEntity>>

    @Query("SELECT * FROM destinations WHERE id = :id")
    suspend fun getById(id: Int): DestinationEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(destinations: List<DestinationEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(destination: DestinationEntity)

    @Query("DELETE FROM destinations")
    suspend fun clearAll()

    @Query("SELECT COUNT(*) FROM destinations")
    suspend fun count(): Int

    @Query("SELECT * FROM destinations ORDER BY isFeatured DESC, rating DESC LIMIT :limit")
    fun getTopDestinations(limit: Int = 10): Flow<List<DestinationEntity>>
}
