from django.db import models
from django.conf import settings


class Destination(models.Model):
    CATEGORY_CHOICES = [
        ('HERITAGE', 'Heritage Site'),
        ('NATURE', 'Nature & Parks'),
        ('FOOD', 'Food & Dining'),
        ('SHOPPING', 'Shopping'),
        ('SPIRITUAL', 'Temples & Spiritual'),
        ('HOTEL', 'Accommodation'),
    ]

    name          = models.CharField(max_length=200, db_index=True)
    description   = models.TextField()
    latitude      = models.DecimalField(max_digits=9, decimal_places=6)
    longitude     = models.DecimalField(max_digits=9, decimal_places=6)
    category      = models.CharField(max_length=20, choices=CATEGORY_CHOICES, db_index=True)
    image_url     = models.URLField(blank=True)
    entry_fee     = models.DecimalField(max_digits=8, decimal_places=2, null=True, blank=True)
    opening_hours = models.CharField(max_length=100, blank=True)
    rating        = models.DecimalField(max_digits=3, decimal_places=2, default=0)
    is_featured   = models.BooleanField(default=False, db_index=True)
    offline_available = models.BooleanField(default=True)
    created_at    = models.DateTimeField(auto_now_add=True)
    updated_at    = models.DateTimeField(auto_now=True)

    class Meta:
        ordering = ['-is_featured', '-rating']

    def __str__(self):
        return self.name


class Bookmark(models.Model):
    user        = models.ForeignKey(
        settings.AUTH_USER_MODEL, on_delete=models.CASCADE, related_name='bookmarks'
    )
    destination = models.ForeignKey(
        Destination, on_delete=models.CASCADE, related_name='bookmarked_by'
    )
    created_at  = models.DateTimeField(auto_now_add=True)

    class Meta:
        unique_together = ('user', 'destination')
        ordering = ['-created_at']

    def __str__(self):
        return f'{self.user.email} → {self.destination.name}'
