from rest_framework import serializers
from .models import TravelPackage, PackageBooking


class TravelPackageSerializer(serializers.ModelSerializer):
    class Meta:
        model = TravelPackage
        fields = '__all__'


class TravelPackageListSerializer(serializers.ModelSerializer):
    class Meta:
        model = TravelPackage
        fields = ('id', 'name', 'category', 'duration_days', 'price_per_person',
                  'max_group_size', 'thumbnail_url', 'inclusions', 'departure_dates')


class PackageBookingSerializer(serializers.ModelSerializer):
    package_name = serializers.CharField(source='package.name', read_only=True)
    user_email = serializers.CharField(source='user.email', read_only=True)

    class Meta:
        model = PackageBooking
        fields = '__all__'
        read_only_fields = ('user', 'total_price', 'booking_status', 'created_at')

    def create(self, validated_data):
        package = validated_data['package']
        validated_data['total_price'] = package.price_per_person * validated_data['num_travelers']
        validated_data['user'] = self.context['request'].user
        validated_data['booking_status'] = 'CONFIRMED'
        return super().create(validated_data)
