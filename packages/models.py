from django.db import models
from django.conf import settings


class TravelPackage(models.Model):
    CATEGORY_CHOICES = [
        ('HERITAGE', 'Heritage Tour'),
        ('ADVENTURE', 'Adventure'),
        ('CULTURAL', 'Cultural Experience'),
        ('FOOD', 'Food & Culinary'),
        ('FAMILY', 'Family Package'),
        ('LUXURY', 'Luxury'),
    ]

    name            = models.CharField(max_length=200)
    description     = models.TextField()
    category        = models.CharField(max_length=20, choices=CATEGORY_CHOICES, default='HERITAGE')
    duration_days   = models.PositiveIntegerField()
    price_per_person= models.DecimalField(max_digits=10, decimal_places=2)
    max_group_size  = models.PositiveIntegerField(default=20)
    inclusions      = models.JSONField(default=list)  # ["Breakfast", "Guide", ...]
    exclusions      = models.JSONField(default=list)
    itinerary       = models.JSONField(default=dict)  # {day1: {...}, day2: {...}}
    thumbnail_url   = models.URLField(blank=True)
    departure_dates = models.JSONField(default=list)  # ["2024-04-01", ...]
    is_active       = models.BooleanField(default=True)
    created_at      = models.DateTimeField(auto_now_add=True)

    class Meta:
        ordering = ['price_per_person']

    def __str__(self):
        return self.name


class PackageBooking(models.Model):
    STATUS_CHOICES = [
        ('PENDING', 'Pending'),
        ('CONFIRMED', 'Confirmed'),
        ('CANCELLED', 'Cancelled'),
        ('COMPLETED', 'Completed'),
    ]

    user             = models.ForeignKey(settings.AUTH_USER_MODEL, on_delete=models.CASCADE, related_name='package_bookings')
    package          = models.ForeignKey(TravelPackage, on_delete=models.PROTECT, related_name='bookings')
    travel_date      = models.DateField()
    num_travelers    = models.PositiveIntegerField(default=1)
    total_price      = models.DecimalField(max_digits=12, decimal_places=2)
    special_requests = models.TextField(blank=True)
    booking_status   = models.CharField(max_length=20, choices=STATUS_CHOICES, default='PENDING')
    payment_ref      = models.CharField(max_length=200, blank=True)
    created_at       = models.DateTimeField(auto_now_add=True)

    class Meta:
        ordering = ['-created_at']

    def __str__(self):
        return f'{self.user.email} — {self.package.name} on {self.travel_date}'
