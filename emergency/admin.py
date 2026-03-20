from django.contrib import admin
from .models import EmergencyContact


@admin.register(EmergencyContact)
class EmergencyContactAdmin(admin.ModelAdmin):
    list_display = ('name', 'category', 'phone', 'is_active')
    list_filter = ('category', 'is_active')
    search_fields = ('name', 'phone')
