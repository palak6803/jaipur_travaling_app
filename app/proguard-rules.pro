# Default proguard rules for Jaipur Tourism Android app
# Add project specific ProGuard rules here.

# Keep Retrofit interfaces
-keep,allowobfuscation interface * { @retrofit2.http.* <methods>; }

# Gson
-keep class com.jaipur.tourism.data.remote.dto.** { *; }
-keep class com.jaipur.tourism.data.local.entity.** { *; }

# Hilt
-keep class dagger.hilt.** { *; }
-dontwarn dagger.hilt.**
