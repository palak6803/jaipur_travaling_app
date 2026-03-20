from django.core.management.base import BaseCommand
from emergency.models import EmergencyContact


EMERGENCY_DATA = [
    # Police
    {'name': 'Jaipur Police Control Room', 'category': 'POLICE', 'phone': '100',
     'description': 'Main police emergency number', 'address': 'Jaipur, Rajasthan',
     'latitude': 26.9124, 'longitude': 75.7873},
    {'name': 'Tourist Police Helpline', 'category': 'TOURIST_HELPLINE', 'phone': '1363',
     'description': 'Dedicated tourist helpline by Rajasthan Tourism', 'address': 'Jaipur, Rajasthan',
     'latitude': 26.9124, 'longitude': 75.7873},
    # Medical
    {'name': 'Ambulance', 'category': 'MEDICAL', 'phone': '108',
     'description': 'National ambulance emergency', 'address': 'Jaipur, Rajasthan',
     'latitude': 26.9124, 'longitude': 75.7873},
    {'name': 'SMS Hospital Jaipur', 'category': 'MEDICAL', 'phone': '0141-2518888',
     'description': 'Sawai Man Singh Hospital — largest public hospital in Rajasthan',
     'address': 'JLN Marg, Jaipur', 'latitude': 26.8929, 'longitude': 75.8114},
    {'name': 'Fortis Jaipur', 'category': 'MEDICAL', 'phone': '0141-2547000',
     'description': 'Fortis Escorts Hospital — multi-speciality private hospital',
     'address': 'Jawaharlal Nehru Marg, Jaipur', 'latitude': 26.8601, 'longitude': 75.8046},
    {'name': 'Mahatma Gandhi Hospital', 'category': 'MEDICAL', 'phone': '0141-2605666',
     'description': 'Government hospital near city centre',
     'address': 'Sitabari, Bais Godam, Jaipur', 'latitude': 26.9238, 'longitude': 75.7992},
    # Fire
    {'name': 'Fire Station — Jaipur City', 'category': 'FIRE', 'phone': '101',
     'description': 'Fire emergency — Jaipur Municipal Corporation',
     'address': 'Jaipur', 'latitude': 26.9124, 'longitude': 75.7873},
    # Tourist Helplines
    {'name': 'Rajasthan Tourism Office', 'category': 'TOURIST_HELPLINE', 'phone': '0141-5110598',
     'description': 'Official Rajasthan Tourism development office',
     'address': 'Paryatan Bhawan, M.I. Road, Jaipur', 'latitude': 26.9198, 'longitude': 75.8094},
    # Embassies
    {'name': 'US Embassy (New Delhi)', 'category': 'EMBASSY', 'phone': '+91-11-2419-8000',
     'description': 'US Embassy emergency for American citizens. For local consular: call before travelling.',
     'address': 'Shantipath, Chanakyapuri, New Delhi', 'latitude': 28.5979, 'longitude': 77.1908},
    {'name': 'British High Commission', 'category': 'EMBASSY', 'phone': '+91-11-2419-2100',
     'description': 'UK High Commission for British nationals',
     'address': 'Shantipath, Chanakyapuri, New Delhi', 'latitude': 28.5979, 'longitude': 77.1900},
    {'name': 'Australian High Commission', 'category': 'EMBASSY', 'phone': '+91-11-4139-9900',
     'description': 'Australian High Commission for Australian citizens',
     'address': '1/50-G Shantipath, Chanakyapuri, New Delhi', 'latitude': 28.6052, 'longitude': 77.1897},
    # Transport
    {'name': 'Jaipur Metro Rail', 'category': 'TRANSPORT', 'phone': '0141-2375252',
     'description': 'Jaipur Metro helpline for routes and schedules',
     'address': 'Metro DMRC, Jaipur', 'latitude': 26.9124, 'longitude': 75.7873},
    {'name': 'Rajasthan State Road Transport', 'category': 'TRANSPORT', 'phone': '0141-2020022',
     'description': 'RSRTC bus helpline for intercity travel',
     'address': 'RSRTC Bus Stand, Sindhi Camp, Jaipur', 'latitude': 26.9289, 'longitude': 75.7941},
]


class Command(BaseCommand):
    help = 'Seed emergency contacts for Jaipur'

    def handle(self, *args, **options):
        created = 0
        for data in EMERGENCY_DATA:
            _, was_created = EmergencyContact.objects.get_or_create(
                name=data['name'], defaults=data
            )
            if was_created:
                created += 1

        self.stdout.write(
            self.style.SUCCESS(
                f'✅ Emergency seeds done — {created} new contacts added. '
                f'Total: {EmergencyContact.objects.count()}'
            )
        )
