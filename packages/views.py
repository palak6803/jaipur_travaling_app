from rest_framework import viewsets, permissions, status
from rest_framework.decorators import action
from rest_framework.response import Response

from .models import TravelPackage, PackageBooking
from .serializers import TravelPackageSerializer, TravelPackageListSerializer, PackageBookingSerializer
from core.pagination import StandardResultsPagination


class TravelPackageViewSet(viewsets.ReadOnlyModelViewSet):
    queryset = TravelPackage.objects.filter(is_active=True)
    pagination_class = StandardResultsPagination

    def get_serializer_class(self):
        if self.action == 'list':
            return TravelPackageListSerializer
        return TravelPackageSerializer

    @action(detail=True, methods=['post'], permission_classes=[permissions.IsAuthenticated])
    def book(self, request, pk=None):
        package = self.get_object()
        serializer = PackageBookingSerializer(data=request.data, context={'request': request})
        serializer.is_valid(raise_exception=True)
        booking = serializer.save(package=package)
        return Response(PackageBookingSerializer(booking).data, status=201)


class PackageBookingViewSet(viewsets.ReadOnlyModelViewSet):
    serializer_class = PackageBookingSerializer
    permission_classes = [permissions.IsAuthenticated]

    def get_queryset(self):
        return PackageBooking.objects.filter(user=self.request.user).select_related('package')
