package com.jaipur.tourism.util

object Constants {
    // Database
    const val DATABASE_NAME = "jaipur_db"
    const val DATABASE_VERSION = 1

    // DataStore keys
    const val PREF_AUTH_TOKEN    = "auth_token"
    const val PREF_USER_ID       = "user_id"
    const val PREF_USER_EMAIL    = "user_email"
    const val PREF_USER_NAME     = "user_name"
    const val PREF_LANGUAGE      = "language"

    // Cache durations (milliseconds)
    const val CACHE_DESTINATIONS = 7 * 24 * 60 * 60 * 1000L  // 7 days
    const val CACHE_HOTELS       = 24 * 60 * 60 * 1000L       // 24 hours
    const val CACHE_EMERGENCY    = Long.MAX_VALUE               // Permanent

    // Pagination
    const val PAGE_SIZE = 20

    // Carousel
    const val CAROUSEL_INTERVAL_MS = 4000L

    // Deep links
    const val DEEP_LINK_DESTINATION = "jaipur://destination/{id}"

    // Jaipur center coordinates
    const val JAIPUR_LAT = 26.9124
    const val JAIPUR_LNG = 75.7873
    const val DEFAULT_ZOOM = 12f

    // Emergency numbers
    const val EMERGENCY_NATIONAL = "112"
    const val EMERGENCY_POLICE   = "100"
    const val EMERGENCY_AMBULANCE = "108"
    const val TOURIST_HELPLINE   = "1363"
    const val FIRE_HELPLINE      = "101"
}
