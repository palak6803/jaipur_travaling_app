from django.contrib import admin
from .models import TravelPackage, PackageBooking


@admin.register(TravelPackage)
class TravelPackageAdmin(admin.ModelAdmin):
    list_display = ('name', 'category', 'duration_days', 'price_per_person', 'max_group_size', 'is_active')
    list_filter = ('category', 'is_active')
    search_fields = ('name',)


@admin.register(PackageBooking)
class PackageBookingAdmin(admin.ModelAdmin):
    list_display = ('user', 'package', 'travel_date', 'num_travelers', 'total_price', 'booking_status')
    list_filter = ('booking_status',)
