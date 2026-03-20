# Jaipur Tourism — Android App 🏰

A full-featured Kotlin/Jetpack Compose Android app for exploring Jaipur, the Pink City.

## Tech Stack

| Layer | Technology |
|-------|------------|
| **UI** | Jetpack Compose + Material 3 |
| **Navigation** | Compose Navigation |
| **DI** | Hilt |
| **Local DB** | Room + SQLite |
| **API Client** | Retrofit + OkHttp |
| **Image Loading** | Coil |
| **Preferences** | DataStore |
| **Architecture** | Clean Architecture (MVVM) |

## Project Structure

```
app/src/main/java/com/jaipur/tourism/
├── data/
│   ├── local/          # Room database, DAOs, Entities (SQLite)
│   ├── remote/         # Retrofit API service + DTOs
│   └── repository/     # Repository implementations (offline-first)
├── domain/
│   ├── model/          # Domain models (Destination, Hotel, etc.)
│   ├── repository/     # Repository interfaces
│   └── usecase/        # Business logic use cases
├── presentation/
│   ├── splash/         # Splash screen with animation
│   ├── auth/           # Login + Register screens
│   ├── explore/        # Explore destinations + detail
│   ├── hotel/          # Hotel list, detail, booking
│   ├── packages/       # Tour packages
│   ├── booking/        # My bookings (hotels + packages)
│   ├── map/            # Jaipur map screen
│   ├── emergency/      # Emergency contacts + SOS
│   ├── food/           # Food guide + restaurants
│   ├── shopping/       # Bazaar guide
│   ├── profile/        # User profile + settings
│   └── main/           # MainActivity + Navigation graph
├── di/                 # Hilt DI modules
├── ui/theme/           # Pink City colors, typography, theme
└── util/               # Constants
```

## Setup

### Requirements
- Android Studio Hedgehog or later
- Android SDK API 26+
- Java 17

### Steps
1. Open `d:\sidefy\jaipur_android` in Android Studio
2. Let Gradle sync (it will download ~300MB of dependencies first time)
3. Optionally start the Django backend (`python manage.py runserver`) on your machine
4. Run on **Emulator** (uses `10.0.2.2:8000`) or **Physical Device** (update `BASE_URL` in `build.gradle.kts`)

### Backend Integration
The app connects to the Django REST API at `http://10.0.2.2:8000/` (emulator) or `http://YOUR_LOCAL_IP:8000/` (physical device).

If the backend is unavailable, the app falls back to **SQLite cached data** automatically.

## Screens

| Screen | Description |
|--------|-------------|
| Splash | Animated Pink City splash with Rajasthani tagline |
| Login / Register | Knox token auth |
| Explore | Hero carousel, categories, destination grid, search |
| Destination Detail | Images, info, map preview, reviews, bookmark |
| Map | Interactive Jaipur map with pins |
| Hotels | Search, star filters, hotel cards |
| Hotel Detail | Gallery, room selection, amenities |
| Booking Confirm | Price breakdown, Razorpay payment |
| Packages | Tour package cards with itinerary |
| My Bookings | Hotel + package booking status, e-tickets |
| Emergency | SOS button, quick dial, emergency contacts |
| Food Guide | Must-try dishes, restaurant directory |
| Shopping | Bazaar guide, souvenir prices, GI tags |
| Profile | Edit profile, language, notifications, logout |

## Key Features
- ✅ **Offline-first**: Room SQLite caches all data for offline browsing
- ✅ **Knox token authentication** with DataStore persistence
- ✅ **Material 3 Pink City theme** throughout
- ✅ **Animated SOS button** on emergency screen
- ✅ **Auto-scrolling hero carousel** on Explore screen
- ✅ **Clean Architecture** with proper Hilt DI
