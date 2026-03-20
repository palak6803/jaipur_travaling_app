import math
from rest_framework import viewsets, permissions, status
from rest_framework.decorators import action
from rest_framework.response import Response
from django_filters.rest_framework import DjangoFilterBackend
from rest_framework.filters import SearchFilter, OrderingFilter

from .models import Destination, Bookmark
from .serializers import DestinationSerializer, DestinationListSerializer, BookmarkSerializer
from core.pagination import StandardResultsPagination


def haversine(lat1, lon1, lat2, lon2):
    """Calculate distance in km between two GPS coordinates."""
    R = 6371
    phi1, phi2 = math.radians(float(lat1)), math.radians(float(lat2))
    dphi = math.radians(float(lat2) - float(lat1))
    dlambda = math.radians(float(lon2) - float(lon1))
    a = math.sin(dphi / 2) ** 2 + math.cos(phi1) * math.cos(phi2) * math.sin(dlambda / 2) ** 2
    return R * 2 * math.atan2(math.sqrt(a), math.sqrt(1 - a))


class DestinationViewSet(viewsets.ReadOnlyModelViewSet):
    queryset = Destination.objects.all()
    pagination_class = StandardResultsPagination
    filter_backends = [DjangoFilterBackend, SearchFilter, OrderingFilter]
    filterset_fields = ['category', 'is_featured']
    search_fields = ['name', 'description']
    ordering_fields = ['rating', 'entry_fee', 'name']

    def get_serializer_class(self):
        if self.action == 'list':
            return DestinationListSerializer
        return DestinationSerializer

    def get_queryset(self):
        qs = super().get_queryset()
        # Attach distance if lat/lng provided
        lat = self.request.query_params.get('lat')
        lng = self.request.query_params.get('lng')
        if lat and lng:
            for obj in qs:
                obj._distance_km = round(haversine(lat, lng, obj.latitude, obj.longitude), 2)
        return qs

    @action(detail=False, methods=['get'], permission_classes=[permissions.AllowAny])
    def featured(self, request):
        qs = Destination.objects.filter(is_featured=True).order_by('-rating')
        serializer = DestinationListSerializer(qs, many=True, context={'request': request})
        return Response(serializer.data)

    @action(detail=False, methods=['get'], permission_classes=[permissions.AllowAny])
    def nearby(self, request):
        lat = request.query_params.get('lat')
        lng = request.query_params.get('lng')
        radius_km = float(request.query_params.get('radius_km', 10))
        if not lat or not lng:
            return Response({'error': 'lat and lng are required'}, status=400)
        qs = Destination.objects.all()
        results = []
        for obj in qs:
            dist = haversine(lat, lng, obj.latitude, obj.longitude)
            if dist <= radius_km:
                obj._distance_km = round(dist, 2)
                results.append(obj)
        results.sort(key=lambda x: x._distance_km)
        serializer = DestinationListSerializer(results, many=True, context={'request': request})
        return Response(serializer.data)

    @action(detail=True, methods=['post'], permission_classes=[permissions.IsAuthenticated])
    def bookmark(self, request, pk=None):
        destination = self.get_object()
        bookmark, created = Bookmark.objects.get_or_create(user=request.user, destination=destination)
        if not created:
            bookmark.delete()
            return Response({'bookmarked': False, 'message': 'Bookmark removed'})
        return Response({'bookmarked': True, 'message': 'Bookmarked!'}, status=201)

    @action(detail=False, methods=['get'], permission_classes=[permissions.IsAuthenticated])
    def my_bookmarks(self, request):
        bookmarks = Bookmark.objects.filter(user=request.user).select_related('destination')
        serializer = BookmarkSerializer(bookmarks, many=True, context={'request': request})
        return Response(serializer.data)
