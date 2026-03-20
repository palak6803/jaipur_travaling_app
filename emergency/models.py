from django.db import models


class EmergencyContact(models.Model):
    CATEGORY_CHOICES = [
        ('POLICE', 'Police'),
        ('MEDICAL', 'Medical / Hospital'),
        ('FIRE', 'Fire Station'),
        ('TOURIST_HELPLINE', 'Tourist Helpline'),
        ('EMBASSY', 'Embassy'),
        ('TRANSPORT', 'Transport / Taxi'),
    ]

    name        = models.CharField(max_length=200)
    category    = models.CharField(max_length=30, choices=CATEGORY_CHOICES, db_index=True)
    phone       = models.CharField(max_length=20)
    address     = models.CharField(max_length=500, blank=True)
    latitude    = models.DecimalField(max_digits=9, decimal_places=6, null=True, blank=True)
    longitude   = models.DecimalField(max_digits=9, decimal_places=6, null=True, blank=True)
    description = models.TextField(blank=True)
    is_active   = models.BooleanField(default=True)

    class Meta:
        ordering = ['category', 'name']

    def __str__(self):
        return f'{self.name} ({self.phone})'
