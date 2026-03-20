from datetime import date, timedelta
from rest_framework import viewsets, permissions, status
from rest_framework.decorators import action
from rest_framework.response import Response
from django_filters.rest_framework import DjangoFilterBackend
from rest_framework.filters import SearchFilter, OrderingFilter

from .models import Hotel, HotelBooking, HotelReview
from .serializers import (
    HotelSerializer, HotelListSerializer,
    HotelBookingSerializer, HotelReviewSerializer
)
from core.pagination import StandardResultsPagination


class HotelViewSet(viewsets.ReadOnlyModelViewSet):
    queryset = Hotel.objects.filter(is_active=True).prefetch_related('rooms', 'reviews')
    pagination_class = StandardResultsPagination
    filter_backends = [DjangoFilterBackend, SearchFilter, OrderingFilter]
    filterset_fields = ['star_rating']
    search_fields = ['name', 'address']
    ordering_fields = ['star_rating', 'name']

    def get_serializer_class(self):
        if self.action == 'list':
            return HotelListSerializer
        return HotelSerializer

    @action(detail=True, methods=['get'], permission_classes=[permissions.AllowAny])
    def reviews(self, request, pk=None):
        hotel = self.get_object()
        reviews = HotelReview.objects.filter(hotel=hotel).order_by('-created_at')
        serializer = HotelReviewSerializer(reviews, many=True)
        return Response(serializer.data)

    @action(detail=True, methods=['post'], permission_classes=[permissions.IsAuthenticated])
    def book(self, request, pk=None):
        hotel = self.get_object()
        serializer = HotelBookingSerializer(data=request.data, context={'request': request})
        serializer.is_valid(raise_exception=True)
        # Validate room belongs to this hotel
        if serializer.validated_data['room'].hotel != hotel:
            return Response({'error': 'Room does not belong to this hotel.'}, status=400)
        booking = serializer.save()
        return Response(HotelBookingSerializer(booking).data, status=201)

    @action(detail=True, methods=['post'], permission_classes=[permissions.IsAuthenticated])
    def review(self, request, pk=None):
        hotel = self.get_object()
        serializer = HotelReviewSerializer(data=request.data)
        serializer.is_valid(raise_exception=True)
        serializer.save(user=request.user, hotel=hotel)
        return Response(serializer.data, status=201)


class HotelBookingViewSet(viewsets.ModelViewSet):
    serializer_class = HotelBookingSerializer
    permission_classes = [permissions.IsAuthenticated]

    def get_queryset(self):
        return HotelBooking.objects.filter(user=self.request.user).select_related(
            'room', 'room__hotel'
        )

    @action(detail=True, methods=['delete'], url_path='cancel')
    def cancel(self, request, pk=None):
        booking = self.get_object()
        if booking.status == 'CANCELLED':
            return Response({'error': 'Booking is already cancelled.'}, status=400)
        if booking.check_in <= date.today() + timedelta(days=2):
            return Response(
                {'error': 'Cancellation requires at least 48 hours before check-in.'},
                status=400
            )
        booking.status = 'CANCELLED'
        booking.save()
        return Response({'message': 'Booking cancelled successfully.'})
