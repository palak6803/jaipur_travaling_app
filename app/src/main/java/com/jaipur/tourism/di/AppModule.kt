package com.jaipur.tourism.di

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import androidx.room.Room
import com.jaipur.tourism.data.local.AppDatabase
import com.jaipur.tourism.data.local.dao.BookingDao
import com.jaipur.tourism.data.local.dao.DestinationDao
import com.jaipur.tourism.data.local.dao.EmergencyDao
import com.jaipur.tourism.data.local.dao.HotelDao
import com.jaipur.tourism.data.remote.JaipurApiService
import com.jaipur.tourism.data.repository.*
import com.jaipur.tourism.domain.repository.*
import com.jaipur.tourism.util.Constants
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit
import javax.inject.Singleton
import com.jaipur.tourism.BuildConfig

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "jaipur_prefs")

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    // ── DataStore ─────────────────────────────
    @Provides
    @Singleton
    fun provideDataStore(@ApplicationContext context: Context): DataStore<Preferences> =
        context.dataStore

    // ── Room (SQLite) ─────────────────────────
    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase =
        Room.databaseBuilder(context, AppDatabase::class.java, Constants.DATABASE_NAME)
            .addCallback(AppDatabase.SEED_CALLBACK)
            .fallbackToDestructiveMigration()
            .build()

    @Provides fun provideDestinationDao(db: AppDatabase): DestinationDao = db.destinationDao()
    @Provides fun provideHotelDao(db: AppDatabase): HotelDao = db.hotelDao()
    @Provides fun provideBookingDao(db: AppDatabase): BookingDao = db.bookingDao()
    @Provides fun provideEmergencyDao(db: AppDatabase): EmergencyDao = db.emergencyDao()
}

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Provides
    @Singleton
    fun provideOkHttp(dataStore: DataStore<Preferences>): OkHttpClient {
        val logging = HttpLoggingInterceptor().apply {
            level = if (BuildConfig.DEBUG) HttpLoggingInterceptor.Level.BODY
                    else HttpLoggingInterceptor.Level.NONE
        }

        val tokenKey = stringPreferencesKey(Constants.PREF_AUTH_TOKEN)

        // Auth interceptor — reads token directly from DataStore (no repo dependency)
        val authInterceptor = Interceptor { chain ->
            val token = runCatching {
                runBlocking {
                    dataStore.data.first()[tokenKey]
                }
            }.getOrNull()

            val request = if (token != null) {
                chain.request().newBuilder()
                    .addHeader("Authorization", "Token $token")
                    .build()
            } else chain.request()
            chain.proceed(request)
        }

        return OkHttpClient.Builder()
            .addInterceptor(authInterceptor)
            .addInterceptor(logging)
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .build()
    }

    @Provides
    @Singleton
    fun provideRetrofit(okHttpClient: OkHttpClient): Retrofit =
        Retrofit.Builder()
            .baseUrl(BuildConfig.BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

    @Provides
    @Singleton
    fun provideApiService(retrofit: Retrofit): JaipurApiService =
        retrofit.create(JaipurApiService::class.java)
}

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds @Singleton
    abstract fun bindDestinationRepo(impl: DestinationRepositoryImpl): DestinationRepository

    @Binds @Singleton
    abstract fun bindAuthRepo(impl: AuthRepositoryImpl): AuthRepository
}
