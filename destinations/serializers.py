import math
from rest_framework import serializers
from .models import Destination, Bookmark


class DestinationSerializer(serializers.ModelSerializer):
    distance_km = serializers.SerializerMethodField()
    is_bookmarked = serializers.SerializerMethodField()

    class Meta:
        model = Destination
        fields = '__all__'

    def get_distance_km(self, obj):
        return getattr(obj, '_distance_km', None)

    def get_is_bookmarked(self, obj):
        request = self.context.get('request')
        if request and request.user.is_authenticated:
            return Bookmark.objects.filter(user=request.user, destination=obj).exists()
        return False


class DestinationListSerializer(serializers.ModelSerializer):
    """Lighter serializer for list views."""
    distance_km = serializers.SerializerMethodField()

    class Meta:
        model = Destination
        fields = ('id', 'name', 'category', 'image_url', 'entry_fee',
                  'rating', 'is_featured', 'latitude', 'longitude', 'distance_km')

    def get_distance_km(self, obj):
        return getattr(obj, '_distance_km', None)


class BookmarkSerializer(serializers.ModelSerializer):
    destination = DestinationListSerializer(read_only=True)

    class Meta:
        model = Bookmark
        fields = ('id', 'destination', 'created_at')
