package com.jaipur.tourism.data.repository

import com.jaipur.tourism.data.local.dao.DestinationDao
import com.jaipur.tourism.data.local.entity.DestinationEntity
import com.jaipur.tourism.data.remote.JaipurApiService
import com.jaipur.tourism.domain.model.Destination
import com.jaipur.tourism.domain.model.DestinationCategory
import com.jaipur.tourism.domain.repository.DestinationRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class DestinationRepositoryImpl @Inject constructor(
    private val dao: DestinationDao,
    private val api: JaipurApiService
) : DestinationRepository {

    override fun getDestinations(category: String?, search: String?): Flow<List<Destination>> {
        return when {
            search != null -> dao.search(search).map { it.map(DestinationEntity::toDomain) }
            category != null && category != "ALL" -> dao.getByCategory(category).map { it.map(DestinationEntity::toDomain) }
            else -> dao.getAllDestinations().map { it.map(DestinationEntity::toDomain) }
        }
    }

    override fun getFeaturedDestinations(): Flow<List<Destination>> =
        dao.getFeaturedDestinations().map { it.map(DestinationEntity::toDomain) }

    override suspend fun getNearbyDestinations(lat: Double, lng: Double, radiusKm: Double): List<Destination> {
        return try {
            val resp = api.getNearbyDestinations(lat, lng, radiusKm)
            if (resp.isSuccessful) resp.body()?.map { it.toDomain() } ?: emptyList()
            else emptyList()
        } catch (e: Exception) { emptyList() }
    }

    override suspend fun getDestination(id: Int): Destination? =
        dao.getById(id)?.toDomain() ?: try {
            val resp = api.getDestination(id)
            if (resp.isSuccessful) resp.body()?.toDomain() else null
        } catch (e: Exception) { null }

    override suspend fun toggleBookmark(id: Int): Boolean {
        return try {
            val resp = api.toggleBookmark(id)
            resp.isSuccessful
        } catch (e: Exception) { false }
    }

    override fun getMyBookmarks(): Flow<List<Destination>> =
        dao.getAllDestinations().map { it.filter { it.offlineAvailable }.map(DestinationEntity::toDomain) }

    override suspend fun refreshDestinations() {
        try {
            val resp = api.getFeaturedDestinations()
            if (resp.isSuccessful) {
                val entities = resp.body()?.map { it.toEntity() } ?: return
                dao.insertAll(entities)
            }
            val allResp = api.getDestinations()
            if (allResp.isSuccessful) {
                val entities = allResp.body()?.results?.map { it.toEntity() } ?: return
                dao.insertAll(entities)
            }
        } catch (_: Exception) { /* offline — use cache */ }
    }
}

// ── Mappers ──────────────────────────────────

fun DestinationEntity.toDomain() = Destination(
    id = id, name = name, description = description,
    latitude = latitude, longitude = longitude,
    category = runCatching { DestinationCategory.valueOf(category) }.getOrDefault(DestinationCategory.HERITAGE),
    imageUrl = imageUrl, entryFee = entryFee, openingHours = openingHours,
    rating = rating, isFeatured = isFeatured
)

fun com.jaipur.tourism.data.remote.dto.DestinationDto.toDomain() = Destination(
    id = id, name = name, description = description,
    latitude = latitude, longitude = longitude,
    category = runCatching { DestinationCategory.valueOf(category) }.getOrDefault(DestinationCategory.HERITAGE),
    imageUrl = imageUrl, entryFee = entryFee, openingHours = openingHours,
    rating = rating, isFeatured = isFeatured, distanceKm = distanceKm
)

fun com.jaipur.tourism.data.remote.dto.DestinationDto.toEntity() = DestinationEntity(
    id = id, name = name, description = description,
    latitude = latitude, longitude = longitude,
    category = category, imageUrl = imageUrl, entryFee = entryFee,
    openingHours = openingHours, rating = rating, isFeatured = isFeatured,
    offlineAvailable = false
)
