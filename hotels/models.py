from django.db import models
from django.conf import settings
from django.core.validators import MinValueValidator, MaxValueValidator


class Hotel(models.Model):
    STAR_CHOICES = [(i, f'{i} Star') for i in range(1, 6)]

    name          = models.CharField(max_length=200, db_index=True)
    description   = models.TextField(blank=True)
    star_rating   = models.IntegerField(choices=STAR_CHOICES, default=3)
    address       = models.CharField(max_length=500)
    latitude      = models.DecimalField(max_digits=9, decimal_places=6)
    longitude     = models.DecimalField(max_digits=9, decimal_places=6)
    check_in_time = models.TimeField(default='12:00')
    check_out_time= models.TimeField(default='11:00')
    amenities     = models.JSONField(default=list)
    thumbnail     = models.URLField(blank=True)
    phone         = models.CharField(max_length=20, blank=True)
    email         = models.EmailField(blank=True)
    website       = models.URLField(blank=True)
    is_active     = models.BooleanField(default=True)
    created_at    = models.DateTimeField(auto_now_add=True)

    class Meta:
        ordering = ['-star_rating', 'name']

    def __str__(self):
        return f'{self.name} ({self.star_rating}★)'

    @property
    def avg_rating(self):
        reviews = self.reviews.all()
        if reviews.exists():
            return round(sum(r.rating for r in reviews) / reviews.count(), 2)
        return 0.0


class Room(models.Model):
    ROOM_TYPES = [
        ('STANDARD', 'Standard'),
        ('DELUXE', 'Deluxe'),
        ('SUITE', 'Suite'),
        ('PREMIUM', 'Premium Suite'),
    ]

    hotel           = models.ForeignKey(Hotel, on_delete=models.CASCADE, related_name='rooms')
    room_type       = models.CharField(max_length=20, choices=ROOM_TYPES)
    price_per_night = models.DecimalField(max_digits=10, decimal_places=2)
    max_occupancy   = models.PositiveIntegerField(default=2)
    is_ac           = models.BooleanField(default=True)
    has_balcony     = models.BooleanField(default=False)
    available_count = models.PositiveIntegerField(default=5)
    description     = models.TextField(blank=True)
    images          = models.JSONField(default=list)

    class Meta:
        ordering = ['price_per_night']

    def __str__(self):
        return f'{self.hotel.name} — {self.get_room_type_display()}'


class HotelBooking(models.Model):
    STATUS_CHOICES = [
        ('PENDING', 'Pending'),
        ('CONFIRMED', 'Confirmed'),
        ('CANCELLED', 'Cancelled'),
        ('COMPLETED', 'Completed'),
    ]

    user        = models.ForeignKey(settings.AUTH_USER_MODEL, on_delete=models.CASCADE, related_name='hotel_bookings')
    room        = models.ForeignKey(Room, on_delete=models.PROTECT, related_name='bookings')
    check_in    = models.DateField()
    check_out   = models.DateField()
    guests      = models.PositiveIntegerField(default=1)
    total_price = models.DecimalField(max_digits=12, decimal_places=2)
    status      = models.CharField(max_length=20, choices=STATUS_CHOICES, default='PENDING')
    payment_ref = models.CharField(max_length=200, blank=True)
    special_requests = models.TextField(blank=True)
    created_at  = models.DateTimeField(auto_now_add=True)

    class Meta:
        ordering = ['-created_at']

    def __str__(self):
        return f'Booking #{self.pk} — {self.user.email} at {self.room.hotel.name}'


class HotelReview(models.Model):
    user       = models.ForeignKey(settings.AUTH_USER_MODEL, on_delete=models.CASCADE)
    hotel      = models.ForeignKey(Hotel, on_delete=models.CASCADE, related_name='reviews')
    rating     = models.IntegerField(validators=[MinValueValidator(1), MaxValueValidator(5)])
    comment    = models.TextField()
    created_at = models.DateTimeField(auto_now_add=True)

    class Meta:
        unique_together = ('user', 'hotel')
        ordering = ['-created_at']

    def __str__(self):
        return f'{self.user.email} rated {self.hotel.name} {self.rating}★'
