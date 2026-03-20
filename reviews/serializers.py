from rest_framework import serializers
from .models import Review


class ReviewSerializer(serializers.ModelSerializer):
    user_name = serializers.CharField(source='user.username', read_only=True)

    class Meta:
        model = Review
        fields = ('id', 'user_name', 'rating', 'text', 'created_at',
                  'content_type', 'object_id')
        read_only_fields = ('id', 'user_name', 'created_at')
