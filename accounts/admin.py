from django.contrib import admin
from .models import CustomUser

@admin.register(CustomUser)
class CustomUserAdmin(admin.ModelAdmin):
    list_display = ('email', 'username', 'nationality', 'language_preference', 'is_active', 'date_joined')
    search_fields = ('email', 'username')
    list_filter = ('is_active', 'language_preference', 'nationality')
