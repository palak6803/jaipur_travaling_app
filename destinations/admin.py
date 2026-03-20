from django.contrib import admin
from .models import Destination, Bookmark


@admin.register(Destination)
class DestinationAdmin(admin.ModelAdmin):
    list_display = ('name', 'category', 'rating', 'is_featured', 'entry_fee', 'offline_available')
    list_filter = ('category', 'is_featured', 'offline_available')
    search_fields = ('name',)
    list_editable = ('is_featured', 'rating')


@admin.register(Bookmark)
class BookmarkAdmin(admin.ModelAdmin):
    list_display = ('user', 'destination', 'created_at')
    readonly_fields = ('created_at',)
