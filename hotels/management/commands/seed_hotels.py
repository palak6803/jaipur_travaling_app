from django.core.management.base import BaseCommand
from hotels.models import Hotel, Room
from packages.models import TravelPackage


HOTELS = [
    {
        'name': 'The Oberoi Rajvilas',
        'star_rating': 5,
        'address': 'Goner Road, Jaipur, Rajasthan 302031',
        'latitude': 26.9124, 'longitude': 75.8573,
        'description': 'Award-winning luxury resort set in 32 acres of beautifully landscaped gardens near Jaipur. Features a 200-year-old Shiva temple, outdoor pools, and Rajasthani-inspired villas.',
        'thumbnail': 'https://images.unsplash.com/photo-1566073771259-6a8506099945?w=800',
        'amenities': ['Pool', 'Spa', 'Restaurant', 'Gym', 'WiFi', 'Concierge', 'Room Service', 'Valet Parking'],
        'check_in_time': '14:00', 'check_out_time': '12:00',
        'rooms': [
            {'room_type': 'DELUXE', 'price_per_night': 25000, 'max_occupancy': 2, 'is_ac': True, 'has_balcony': True, 'available_count': 8},
            {'room_type': 'SUITE', 'price_per_night': 45000, 'max_occupancy': 2, 'is_ac': True, 'has_balcony': True, 'available_count': 4},
            {'room_type': 'PREMIUM', 'price_per_night': 85000, 'max_occupancy': 4, 'is_ac': True, 'has_balcony': True, 'available_count': 2},
        ]
    },
    {
        'name': 'Rambagh Palace',
        'star_rating': 5,
        'address': 'Bhawani Singh Road, Jaipur, Rajasthan 302005',
        'latitude': 26.8963, 'longitude': 75.8054,
        'description': 'The Jewel of Jaipur — a former royal palace turned luxury hotel. Experience royal heritage with elegant suites, manicured gardens, and spectacular Rajput architecture.',
        'thumbnail': 'https://images.unsplash.com/photo-1571003123894-1f0594d2b5d9?w=800',
        'amenities': ['Pool', 'Spa', 'Multiple Restaurants', 'Tennis Court', 'WiFi', 'Royal Butlers'],
        'check_in_time': '14:00', 'check_out_time': '12:00',
        'rooms': [
            {'room_type': 'DELUXE', 'price_per_night': 18000, 'max_occupancy': 2, 'is_ac': True, 'has_balcony': True, 'available_count': 10},
            {'room_type': 'SUITE', 'price_per_night': 38000, 'max_occupancy': 2, 'is_ac': True, 'has_balcony': True, 'available_count': 6},
        ]
    },
    {
        'name': 'Hotel Pearl Palace Heritage',
        'star_rating': 3,
        'address': 'Hathroi Fort, Ajmer Road, Jaipur, Rajasthan 302001',
        'latitude': 26.9198, 'longitude': 75.7931,
        'description': 'A charming heritage boutique hotel with beautifully painted rooms, rooftop cafe, and exceptional service at budget-friendly prices. Perfect for backpackers and culture enthusiasts.',
        'thumbnail': 'https://images.unsplash.com/photo-1551882547-ff40c4fe1ca0?w=800',
        'amenities': ['Rooftop Cafe', 'WiFi', 'Travel Desk', 'Laundry', 'AC'],
        'check_in_time': '12:00', 'check_out_time': '11:00',
        'rooms': [
            {'room_type': 'STANDARD', 'price_per_night': 1500, 'max_occupancy': 2, 'is_ac': True, 'has_balcony': False, 'available_count': 12},
            {'room_type': 'DELUXE', 'price_per_night': 2500, 'max_occupancy': 2, 'is_ac': True, 'has_balcony': True, 'available_count': 6},
        ]
    },
    {
        'name': 'Samode Haveli',
        'star_rating': 4,
        'address': 'Gangapole, Jaipur, Rajasthan 302002',
        'latitude': 26.9387, 'longitude': 75.8326,
        'description': 'A 475-year-old palace in the walled city, Samode Haveli offers a genuine taste of royal Rajasthan with intricate frescoes, courtyard pools, and personalized service.',
        'thumbnail': 'https://images.unsplash.com/photo-1582719478250-c89cae4dc85b?w=800',
        'amenities': ['Pool', 'Spa', 'Restaurant', 'WiFi', 'Heritage Tours', 'Courtyard'],
        'check_in_time': '14:00', 'check_out_time': '12:00',
        'rooms': [
            {'room_type': 'STANDARD', 'price_per_night': 6000, 'max_occupancy': 2, 'is_ac': True, 'has_balcony': False, 'available_count': 8},
            {'room_type': 'SUITE', 'price_per_night': 15000, 'max_occupancy': 2, 'is_ac': True, 'has_balcony': True, 'available_count': 4},
        ]
    },
]

PACKAGES = [
    {
        'name': 'Heritage Day Tour',
        'description': 'A curated all-day tour of Jaipur\'s most iconic heritage sites with an expert English-speaking guide.',
        'category': 'HERITAGE',
        'duration_days': 1,
        'price_per_person': 2500,
        'max_group_size': 15,
        'thumbnail_url': 'https://images.unsplash.com/photo-1477587458883-47145ed31bef?w=800',
        'inclusions': ['Amber Fort entry', 'City Palace entry', 'Jantar Mantar entry', 'Expert guide', 'AC vehicle', 'Lunch at local dhaba'],
        'exclusions': ['Flight/train tickets', 'Personal expenses', 'Camera fee'],
        'departure_dates': ['2026-04-01', '2026-04-08', '2026-04-15', '2026-04-22'],
        'itinerary': {
            'day1': {
                'morning': 'Amber Fort & elephant ride (8:00 AM – 12:00 PM)',
                'afternoon': 'Lunch + City Palace + Jantar Mantar (1:00 PM – 5:00 PM)',
                'evening': 'Hawa Mahal view + bazaar walk (5:00 PM – 7:00 PM)'
            }
        }
    },
    {
        'name': 'Pink City Escape',
        'description': 'A 2-night, 3-day immersive Jaipur experience including hotel, breakfast, entry to 3 heritage sites, and transport.',
        'category': 'HERITAGE',
        'duration_days': 3,
        'price_per_person': 8500,
        'max_group_size': 20,
        'thumbnail_url': 'https://images.unsplash.com/photo-1524492412937-b28074a5d7da?w=800',
        'inclusions': ['2 nights hotel', 'Daily breakfast', '3 heritage site entries', 'AC transport', 'Sunset Nahargarh Fort visit'],
        'exclusions': ['Flights', 'Dinner', 'Personal shopping'],
        'departure_dates': ['2026-04-05', '2026-04-12', '2026-04-19', '2026-04-26'],
        'itinerary': {
            'day1': {'activities': 'Arrival + City Palace + Jantar Mantar + Johri Bazaar evening'},
            'day2': {'activities': 'Amber Fort + Jal Mahal + Chokhi Dhani cultural evening'},
            'day3': {'activities': 'Nahargarh Fort sunrise + Hawa Mahal + Departure'}
        }
    },
    {
        'name': 'Royal Rajasthan Circuit',
        'description': 'A grand 5-night, 6-day royal tour covering Jaipur, Jodhpur, and Udaipur — the Golden Triangle of Rajasthan.',
        'category': 'LUXURY',
        'duration_days': 6,
        'price_per_person': 35000,
        'max_group_size': 12,
        'thumbnail_url': 'https://images.unsplash.com/photo-1590523277543-a94d2e4eb00b?w=800',
        'inclusions': ['5 nights luxury hotels', 'All meals', 'AC coach', 'All entries', 'Professional guide', 'Airport transfers'],
        'exclusions': ['Flights to/from Jaipur', 'Personal expenses', 'Tips'],
        'departure_dates': ['2026-04-10', '2026-04-20', '2026-05-01', '2026-05-15'],
        'itinerary': {
            'day1': {'city': 'Jaipur', 'activities': 'Arrival, Amber Fort, City Palace'},
            'day2': {'city': 'Jaipur', 'activities': 'Nahargarh, Hawa Mahal, Bazaars'},
            'day3': {'city': 'Jodhpur', 'activities': 'Drive, Mehrangarh Fort, Blue City walk'},
            'day4': {'city': 'Jodhpur → Udaipur', 'activities': 'Scenic drive, Lake Pichola'},
            'day5': {'city': 'Udaipur', 'activities': 'City Palace, Jagdish Temple, boat ride'},
            'day6': {'city': 'Departure', 'activities': 'Morning sightseeing + Airport drop'}
        }
    },
    {
        'name': 'Craft & Culture Half Day',
        'description': 'A guided half-day walk through Jaipur\'s famous bazaars followed by a block printing workshop at a local artisan studio.',
        'category': 'CULTURAL',
        'duration_days': 1,
        'price_per_person': 1200,
        'max_group_size': 10,
        'thumbnail_url': 'https://images.unsplash.com/photo-1558618666-fcd25c85cd64?w=800',
        'inclusions': ['Bazaar walk guide', 'Block printing workshop (take your creation home)', 'Local street food tasting', 'Chai break'],
        'exclusions': ['Shopping', 'Hotel pickup'],
        'departure_dates': ['2026-04-01', '2026-04-03', '2026-04-05', '2026-04-07', '2026-04-09'],
        'itinerary': {
            'day1': {
                'morning': 'Johri Bazaar jewelry walk (9:00 AM)',
                'midday': 'Block printing workshop at Sanganer (11:00 AM)',
                'afternoon': 'Street food tasting + return (1:00 PM)'
            }
        }
    },
    {
        'name': 'Sunrise Fort Trek',
        'description': 'Watch the Pink City wake up from the ramparts of Nahargarh Fort. A guided morning trek with tea and photography.',
        'category': 'ADVENTURE',
        'duration_days': 1,
        'price_per_person': 900,
        'max_group_size': 15,
        'thumbnail_url': 'https://images.unsplash.com/photo-1613395877344-13d4a8e0d49e?w=800',
        'inclusions': ['Trek guide', 'Morning tea & snacks', 'Nahargarh entry', 'Photography tips session'],
        'exclusions': ['Transport to starting point', 'Personal gear'],
        'departure_dates': ['2026-04-01', '2026-04-02', '2026-04-03', '2026-04-04', '2026-04-05'],
        'itinerary': {
            'day1': {
                'pre_dawn': 'Assemble at Nahargarh base (5:00 AM)',
                'dawn': 'Trek to summit (5:30 AM)',
                'sunrise': 'Sunrise views + photography (6:00 AM)',
                'morning': 'Tea & snacks at fort cafeteria + return (7:30 AM)'
            }
        }
    },
]


class Command(BaseCommand):
    help = 'Seed hotels, rooms, and travel packages'

    def handle(self, *args, **options):
        # Hotels
        h_created = 0
        for hotel_data in HOTELS:
            rooms_data = hotel_data.pop('rooms')
            hotel, was_created = Hotel.objects.get_or_create(
                name=hotel_data['name'], defaults=hotel_data
            )
            if was_created:
                h_created += 1
                for rd in rooms_data:
                    Room.objects.create(hotel=hotel, **rd)

        # Packages
        p_created = 0
        for pkg_data in PACKAGES:
            _, was_created = TravelPackage.objects.get_or_create(
                name=pkg_data['name'], defaults=pkg_data
            )
            if was_created:
                p_created += 1

        self.stdout.write(self.style.SUCCESS(
            f'✅ Done — {h_created} hotels, {p_created} packages seeded.'
        ))
