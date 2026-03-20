package com.jaipur.tourism.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import androidx.room.RoomDatabase.Callback
import com.jaipur.tourism.data.local.dao.BookingDao
import com.jaipur.tourism.data.local.dao.DestinationDao
import com.jaipur.tourism.data.local.dao.EmergencyDao
import com.jaipur.tourism.data.local.dao.HotelDao
import com.jaipur.tourism.data.local.entity.BookingEntity
import com.jaipur.tourism.data.local.entity.DestinationEntity
import com.jaipur.tourism.data.local.entity.EmergencyContactEntity
import com.jaipur.tourism.data.local.entity.HotelEntity
import java.util.concurrent.Executors

@Database(
    entities = [
        DestinationEntity::class,
        HotelEntity::class,
        BookingEntity::class,
        EmergencyContactEntity::class,
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun destinationDao(): DestinationDao
    abstract fun hotelDao(): HotelDao
    abstract fun bookingDao(): BookingDao
    abstract fun emergencyDao(): EmergencyDao

    companion object {
        /**
         * Room callback that pre-populates the database with mock Jaipur destinations.
         * This ensures the ExploreScreen always has data even without a backend.
         */
        val SEED_CALLBACK = object : Callback() {
            override fun onCreate(db: SupportSQLiteDatabase) {
                super.onCreate(db)
                // Seed destinations with real Unsplash image URLs
                val destinations = listOf(
                    """INSERT INTO destinations VALUES(1,'Amber Fort','Majestic fort perched on a hilltop. A masterclass in Rajput architecture with Sheesh Mahal and Diwan-e-Aam.',26.9855,75.8513,'HERITAGE','https://images.unsplash.com/photo-1599661046827-dacff0c0f09a?w=600',500.0,'8:00 AM - 5:30 PM',4.8,1,0,0)""",
                    """INSERT INTO destinations VALUES(2,'City Palace','A blend of Rajasthani and Mughal architecture. Still home to the Jaipur royal family. Includes Chandra Mahal and Mubarak Mahal.',26.9260,75.8235,'HERITAGE','https://images.unsplash.com/photo-1524492412937-b28074a5d7da?w=600',500.0,'9:30 AM - 5:00 PM',4.7,1,0,0)""",
                    """INSERT INTO destinations VALUES(3,'Hawa Mahal','Iconic Palace of the Winds with 953 jharokhas. Built in 1799 by Maharaja Sawai Pratap Singh for royal women to observe street life.',26.9239,75.8267,'HERITAGE','https://images.unsplash.com/photo-1477587458883-47145ed68b36?w=600',50.0,'9:00 AM - 5:00 PM',4.6,1,0,0)""",
                    """INSERT INTO destinations VALUES(4,'Jantar Mantar','UNESCO World Heritage Site. The largest stone astronomical observatory built by Sawai Jai Singh II in 1734.',26.9249,75.8245,'HERITAGE','https://images.unsplash.com/photo-1514222134-b57cbb8ce073?w=600',200.0,'9:00 AM - 4:30 PM',4.5,0,0,0)""",
                    """INSERT INTO destinations VALUES(5,'Nahargarh Fort','Eagle''s Nest fort offering panoramic views of Jaipur. Popular sunset spot with Madhavendra Bhawan.',26.9373,75.8155,'HERITAGE','https://images.unsplash.com/photo-1596522354195-e84ae3c98731?w=600',200.0,'10:00 AM - 5:30 PM',4.6,1,0,0)""",
                    """INSERT INTO destinations VALUES(6,'Jal Mahal','Stunning water palace floating in Man Sagar Lake. Best viewed from the shore at sunset.',26.9534,75.8460,'NATURE','https://images.unsplash.com/photo-1532664189809-02133fee698d?w=600',NULL,'Viewable 24/7',4.4,1,0,0)""",
                    """INSERT INTO destinations VALUES(7,'Albert Hall Museum','Oldest museum in Rajasthan, built in 1876. Houses Egyptian mummy, Rajasthani art, and Indo-Persian artefacts.',26.9118,75.8189,'HERITAGE','https://images.unsplash.com/photo-1599661046827-dacff0c0f09a?w=600',150.0,'9:00 AM - 5:00 PM',4.5,0,0,0)""",
                    """INSERT INTO destinations VALUES(8,'Birla Mandir','Gleaming white marble temple dedicated to Lord Vishnu and Goddess Lakshmi, offering city views.',26.8923,75.8127,'SPIRITUAL','https://images.unsplash.com/photo-1514222134-b57cbb8ce073?w=600',NULL,'6:00 AM - 12:00 PM, 3:00 PM - 9:00 PM',4.6,0,0,0)""",
                    """INSERT INTO destinations VALUES(9,'Johri Bazaar','Jaipur''s oldest marketplace famous for precious gemstones, Kundan jewellery, and Meenakari art.',26.9225,75.8255,'SHOPPING','https://images.unsplash.com/photo-1532664189809-02133fee698d?w=600',NULL,'9:00 AM - 9:00 PM',4.3,0,0,0)""",
                    """INSERT INTO destinations VALUES(10,'Chokhi Dhani','Authentic Rajasthani village resort with folk dances, puppet shows, camel rides, and traditional thali.',26.7950,75.7740,'FOOD','https://images.unsplash.com/photo-1596522354195-e84ae3c98731?w=600',800.0,'5:00 PM - 11:00 PM',4.7,0,0,0)""",
                )
                destinations.forEach { db.execSQL(it) }
            }
        }
    }
}
