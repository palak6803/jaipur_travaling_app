from django.contrib import admin
from django.urls import path, include
from django.conf import settings
from django.conf.urls.static import static
from rest_framework.routers import DefaultRouter
from drf_spectacular.views import SpectacularAPIView, SpectacularSwaggerUIView
from knox import views as knox_views

from accounts.views import RegisterView, CustomLoginView, MeView
from destinations.views import DestinationViewSet
from hotels.views import HotelViewSet, HotelBookingViewSet
from packages.views import TravelPackageViewSet, PackageBookingViewSet
from reviews.views import ReviewViewSet
from emergency.views import EmergencyContactViewSet

router = DefaultRouter()
router.register(r'destinations', DestinationViewSet, basename='destination')
router.register(r'hotels', HotelViewSet, basename='hotel')
router.register(r'bookings/hotels', HotelBookingViewSet, basename='hotel-booking')
router.register(r'packages', TravelPackageViewSet, basename='package')
router.register(r'bookings/packages', PackageBookingViewSet, basename='package-booking')
router.register(r'reviews', ReviewViewSet, basename='review')
router.register(r'emergency', EmergencyContactViewSet, basename='emergency')

urlpatterns = [
    path('admin/', admin.site.urls),
    path('api/', include(router.urls)),
    path('api/auth/register/', RegisterView.as_view(), name='register'),
    path('api/auth/login/', CustomLoginView.as_view(), name='login'),
    path('api/auth/logout/', knox_views.LogoutView.as_view(), name='logout'),
    path('api/auth/logout-all/', knox_views.LogoutAllView.as_view(), name='logout-all'),
    path('api/auth/me/', MeView.as_view(), name='me'),
    # API schema
    path('api/schema/', SpectacularAPIView.as_view(), name='schema'),
    path('api/docs/', SpectacularSwaggerUIView.as_view(url_name='schema'), name='swagger-ui'),
] + static(settings.MEDIA_URL, document_root=settings.MEDIA_ROOT)
