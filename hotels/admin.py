from django.contrib import admin
from .models import Hotel, Room, HotelBooking, HotelReview


class RoomInline(admin.TabularInline):
    model = Room
    extra = 1


@admin.register(Hotel)
class HotelAdmin(admin.ModelAdmin):
    list_display = ('name', 'star_rating', 'address', 'is_active')
    list_filter = ('star_rating', 'is_active')
    search_fields = ('name', 'address')
    inlines = [RoomInline]


@admin.register(HotelBooking)
class HotelBookingAdmin(admin.ModelAdmin):
    list_display = ('user', 'room', 'check_in', 'check_out', 'total_price', 'status')
    list_filter = ('status',)
    search_fields = ('user__email',)


@admin.register(HotelReview)
class HotelReviewAdmin(admin.ModelAdmin):
    list_display = ('user', 'hotel', 'rating', 'created_at')
