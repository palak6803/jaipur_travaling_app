from rest_framework import serializers
from .models import Hotel, Room, HotelBooking, HotelReview


class HotelReviewSerializer(serializers.ModelSerializer):
    user_name = serializers.CharField(source='user.username', read_only=True)

    class Meta:
        model = HotelReview
        fields = ('id', 'user_name', 'rating', 'comment', 'created_at')
        read_only_fields = ('id', 'user_name', 'created_at')


class RoomSerializer(serializers.ModelSerializer):
    class Meta:
        model = Room
        fields = '__all__'


class HotelSerializer(serializers.ModelSerializer):
    rooms = RoomSerializer(many=True, read_only=True)
    avg_rating = serializers.FloatField(read_only=True)
    distance_km = serializers.SerializerMethodField()

    class Meta:
        model = Hotel
        fields = '__all__'

    def get_distance_km(self, obj):
        return getattr(obj, '_distance_km', None)


class HotelListSerializer(serializers.ModelSerializer):
    avg_rating = serializers.FloatField(read_only=True)
    min_price = serializers.SerializerMethodField()
    distance_km = serializers.SerializerMethodField()

    class Meta:
        model = Hotel
        fields = ('id', 'name', 'star_rating', 'address', 'thumbnail',
                  'avg_rating', 'min_price', 'distance_km', 'amenities')

    def get_min_price(self, obj):
        room = obj.rooms.order_by('price_per_night').first()
        return float(room.price_per_night) if room else None

    def get_distance_km(self, obj):
        return getattr(obj, '_distance_km', None)


class HotelBookingSerializer(serializers.ModelSerializer):
    room_info = RoomSerializer(source='room', read_only=True)
    hotel_name = serializers.CharField(source='room.hotel.name', read_only=True)
    user_email = serializers.CharField(source='user.email', read_only=True)

    class Meta:
        model = HotelBooking
        fields = '__all__'
        read_only_fields = ('user', 'total_price', 'status', 'created_at')

    def validate(self, data):
        if data['check_in'] >= data['check_out']:
            raise serializers.ValidationError('Check-out must be after check-in.')
        if data['guests'] > data['room'].max_occupancy:
            raise serializers.ValidationError(
                f'Room max occupancy is {data["room"].max_occupancy} guests.'
            )
        return data

    def create(self, validated_data):
        room = validated_data['room']
        nights = (validated_data['check_out'] - validated_data['check_in']).days
        validated_data['total_price'] = room.price_per_night * nights
        validated_data['user'] = self.context['request'].user
        validated_data['status'] = 'CONFIRMED'
        return super().create(validated_data)
