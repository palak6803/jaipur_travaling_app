package com.jaipur.tourism.presentation.main

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.jaipur.tourism.presentation.auth.LoginScreen
import com.jaipur.tourism.presentation.auth.RegisterScreen
import com.jaipur.tourism.presentation.booking.MyBookingsScreen
import com.jaipur.tourism.presentation.emergency.EmergencyScreen
import com.jaipur.tourism.presentation.explore.DestinationDetailScreen
import com.jaipur.tourism.presentation.explore.ExploreScreen
import com.jaipur.tourism.presentation.food.FoodGuideScreen
import com.jaipur.tourism.presentation.hotel.BookingConfirmScreen
import com.jaipur.tourism.presentation.hotel.HotelDetailScreen
import com.jaipur.tourism.presentation.hotel.HotelListScreen
import com.jaipur.tourism.presentation.map.MapScreen
import com.jaipur.tourism.presentation.packages.PackageDetailScreen
import com.jaipur.tourism.presentation.packages.PackageListScreen
import com.jaipur.tourism.presentation.profile.ProfileScreen
import com.jaipur.tourism.presentation.shopping.ShoppingGuideScreen
import com.jaipur.tourism.presentation.splash.SplashScreen
import com.jaipur.tourism.presentation.tourguide.TourGuideScreen

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Login : Screen("login")
    object Register : Screen("register")
    object Explore : Screen("explore")
    object DestinationDetail : Screen("destination/{id}") {
        fun go(id: Int) = "destination/$id"
    }
    object Map : Screen("map")
    object HotelList : Screen("hotels")
    object HotelDetail : Screen("hotel/{id}") {
        fun go(id: Int) = "hotel/$id"
    }
    object BookingConfirm : Screen("booking/confirm/{hotelId}?roomId={roomId}&price={price}") {
        fun go(hotelId: Int, roomId: Int, price: Double) =
            "booking/confirm/$hotelId?roomId=$roomId&price=$price"
    }
    object PackageList : Screen("packages")
    object PackageDetail : Screen("package/{id}") {
        fun go(id: Int) = "package/$id"
    }
    object TourGuides : Screen("tourguides")
    object MyBookings : Screen("bookings")
    object Profile : Screen("profile")
    object Emergency : Screen("emergency")
    object FoodGuide : Screen("food")
    object ShoppingGuide : Screen("shopping")
}

data class BottomNavItem(
    val screen: Screen,
    val label: String,
    val icon: ImageVector,
    val selectedIcon: ImageVector
)

val bottomNavItems = listOf(
    BottomNavItem(Screen.Explore, "Explore", Icons.Default.Explore, Icons.Filled.Explore),
    BottomNavItem(Screen.Map, "Map", Icons.Default.Map, Icons.Filled.Map),
    BottomNavItem(Screen.HotelList, "Hotels", Icons.Default.Hotel, Icons.Filled.Hotel),
    BottomNavItem(Screen.PackageList, "Packages", Icons.Default.Luggage, Icons.Filled.Luggage),
    BottomNavItem(Screen.TourGuides, "Guides", Icons.Default.People, Icons.Filled.People),
    BottomNavItem(Screen.Profile, "Profile", Icons.Default.Person, Icons.Filled.Person),
)

val bottomNavRoutes = bottomNavItems.map { it.screen.route }.toSet()

@Composable
fun JaipurNavGraph() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination
    val showBottomNav = currentDestination?.route in bottomNavRoutes

    Scaffold(
        bottomBar = {
            if (showBottomNav) {
                NavigationBar {
                    bottomNavItems.forEach { item ->
                        val selected = currentDestination?.hierarchy?.any { it.route == item.screen.route } == true
                        NavigationBarItem(
                            icon = {
                                Icon(
                                    if (selected) item.selectedIcon else item.icon,
                                    contentDescription = item.label
                                )
                            },
                            label = { Text(item.label) },
                            selected = selected,
                            onClick = {
                                navController.navigate(item.screen.route) {
                                    popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        )
                    }
                }
            }
        }
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = Screen.Splash.route,
            modifier = Modifier.padding(paddingValues)
        ) {
            composable(Screen.Splash.route) {
                SplashScreen(
                    onNavigateToExplore = { navController.navigate(Screen.Explore.route) { popUpTo(Screen.Splash.route) { inclusive = true } } },
                    onNavigateToLogin  = { navController.navigate(Screen.Login.route)  { popUpTo(Screen.Splash.route) { inclusive = true } } }
                )
            }
            composable(Screen.Login.route) {
                LoginScreen(
                    onLoginSuccess = { navController.navigate(Screen.Explore.route) { popUpTo(Screen.Login.route) { inclusive = true } } },
                    onNavigateToRegister = { navController.navigate(Screen.Register.route) },
                    onSkip = { navController.navigate(Screen.Explore.route) { popUpTo(Screen.Login.route) { inclusive = true } } }
                )
            }
            composable(Screen.Register.route) {
                RegisterScreen(
                    onRegisterSuccess = { navController.navigate(Screen.Login.route) { popUpTo(Screen.Register.route) { inclusive = true } } },
                    onNavigateToLogin = { navController.popBackStack() }
                )
            }
            composable(Screen.Explore.route) {
                ExploreScreen(
                    onDestinationClick = { navController.navigate(Screen.DestinationDetail.go(it)) },
                    onEmergencyClick   = { navController.navigate(Screen.Emergency.route) },
                    onFoodClick        = { navController.navigate(Screen.FoodGuide.route) },
                    onShoppingClick    = { navController.navigate(Screen.ShoppingGuide.route) }
                )
            }
            composable(
                Screen.DestinationDetail.route,
                arguments = listOf(navArgument("id") { type = NavType.IntType })
            ) { backEntry ->
                DestinationDetailScreen(
                    destinationId = backEntry.arguments!!.getInt("id"),
                    onBack        = { navController.popBackStack() },
                    onHotelsClick = { navController.navigate(Screen.HotelList.route) },
                    onMapClick    = { navController.navigate(Screen.Map.route) }
                )
            }
            composable(Screen.Map.route) { MapScreen(onBack = { navController.popBackStack() }) }
            composable(Screen.HotelList.route) {
                HotelListScreen(
                    onHotelClick = { navController.navigate(Screen.HotelDetail.go(it)) }
                )
            }
            composable(
                Screen.HotelDetail.route,
                arguments = listOf(navArgument("id") { type = NavType.IntType })
            ) { backEntry ->
                HotelDetailScreen(
                    hotelId = backEntry.arguments!!.getInt("id"),
                    onBack  = { navController.popBackStack() },
                    onBook  = { hotelId, roomId, price -> navController.navigate(Screen.BookingConfirm.go(hotelId, roomId, price)) }
                )
            }
            composable(
                "booking/confirm/{hotelId}?roomId={roomId}&price={price}",
                arguments = listOf(
                    navArgument("hotelId") { type = NavType.IntType },
                    navArgument("roomId")  { type = NavType.IntType },
                    navArgument("price")   { type = NavType.FloatType }
                )
            ) { backEntry ->
                BookingConfirmScreen(
                    hotelId = backEntry.arguments!!.getInt("hotelId"),
                    roomId  = backEntry.arguments!!.getInt("roomId"),
                    price   = backEntry.arguments!!.getFloat("price").toDouble(),
                    onBack  = { navController.popBackStack() },
                    onConfirmed = {
                        navController.navigate(Screen.MyBookings.route) {
                            popUpTo(Screen.HotelList.route)
                        }
                    }
                )
            }
            composable(Screen.PackageList.route) {
                PackageListScreen(onPackageClick = { navController.navigate(Screen.PackageDetail.go(it)) })
            }
            composable(
                Screen.PackageDetail.route,
                arguments = listOf(navArgument("id") { type = NavType.IntType })
            ) { backEntry ->
                PackageDetailScreen(
                    packageId = backEntry.arguments!!.getInt("id"),
                    onBack    = { navController.popBackStack() },
                    onBooked  = { navController.navigate(Screen.MyBookings.route) }
                )
            }
            composable(Screen.TourGuides.route) { TourGuideScreen() }
            composable(Screen.MyBookings.route) { MyBookingsScreen(onBack = { navController.popBackStack() }) }
            composable(Screen.Profile.route) {
                ProfileScreen(
                    onMyBookings    = { navController.navigate(Screen.MyBookings.route) },
                    onLogout        = { navController.navigate(Screen.Login.route) { popUpTo(0) { inclusive = true } } },
                    onEmergencyClick = { navController.navigate(Screen.Emergency.route) }
                )
            }
            composable(Screen.Emergency.route) { EmergencyScreen(onBack = { navController.popBackStack() }) }
            composable(Screen.FoodGuide.route) { FoodGuideScreen(onBack = { navController.popBackStack() }) }
            composable(Screen.ShoppingGuide.route) { ShoppingGuideScreen(onBack = { navController.popBackStack() }) }
        }
    }
}
