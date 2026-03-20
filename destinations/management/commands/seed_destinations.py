from django.core.management.base import BaseCommand
from destinations.models import Destination


JAIPUR_DESTINATIONS = [
    {
        'name': 'Amber Fort (Amer Qila)',
        'description': (
            'A magnificent 16th-century Rajput fort perched atop a hill, '
            'Amber Fort is Jaipur\'s most iconic landmark. Built from red sandstone and marble, '
            'it features stunning Sheesh Mahal (Mirror Palace), Diwan-i-Khas, and Ganesh Pole. '
            'Elephant rides take you up the cobbled pathway to the main gate. '
            'The fort overlooks Maota Lake creating a breathtaking photo opportunity.'
        ),
        'latitude': 26.9855, 'longitude': 75.8513,
        'category': 'HERITAGE', 'entry_fee': 550.00,
        'opening_hours': '08:00-17:30',
        'rating': 4.8, 'is_featured': True, 'offline_available': True,
        'image_url': 'https://upload.wikimedia.org/wikipedia/commons/thumb/9/9b/Amer_Fort_-_The_Main_Entrance.jpg/1280px-Amer_Fort_-_The_Main_Entrance.jpg',
    },
    {
        'name': 'City Palace',
        'description': (
            'The City Palace is a stunning royal complex in the heart of Jaipur, '
            'built by Maharaja Sawai Jai Singh II. It houses the Chandra Mahal, '
            'Mubarak Mahal, and the beautiful Peacock Gate. The museum within displays '
            'royal costumes, weapons, and Mughal miniatures. The royal family still '
            'resides in parts of the palace today.'
        ),
        'latitude': 26.9258, 'longitude': 75.8237,
        'category': 'HERITAGE', 'entry_fee': 200.00,
        'opening_hours': '09:00-17:00',
        'rating': 4.7, 'is_featured': True, 'offline_available': True,
        'image_url': 'https://upload.wikimedia.org/wikipedia/commons/thumb/7/76/City_Palace_Jaipur_2012.jpg/1280px-City_Palace_Jaipur_2012.jpg',
    },
    {
        'name': 'Hawa Mahal',
        'description': (
            'The Palace of Winds (Hawa Mahal) is Jaipur\'s most photographed monument. '
            'Built in 1799 by Maharaja Sawai Pratap Singh, this five-story honeycomb structure '
            'has 953 small windows (jharokhas) adorned with latticed screens, '
            'allowing royal ladies to observe street festivities while remaining unseen. '
            'The facade resembles Lord Krishna\'s crown.'
        ),
        'latitude': 26.9239, 'longitude': 75.8267,
        'category': 'HERITAGE', 'entry_fee': 50.00,
        'opening_hours': '09:00-17:00',
        'rating': 4.6, 'is_featured': True, 'offline_available': True,
        'image_url': 'https://upload.wikimedia.org/wikipedia/commons/thumb/b/b8/Hawa_Mahal_Jaipur.jpg/1024px-Hawa_Mahal_Jaipur.jpg',
    },
    {
        'name': 'Jantar Mantar',
        'description': (
            'A UNESCO World Heritage Site, Jantar Mantar is the world\'s largest stone sun dial '
            'complex. Built by Maharaja Jai Singh II in the early 18th century, it contains '
            '19 astronomical instruments that can predict eclipses, track stars in daylight, '
            'and ascertain celestial altitudes. The Samrat Yantra sundial can tell time '
            'accurate to 2 seconds.'
        ),
        'latitude': 26.9246, 'longitude': 75.8242,
        'category': 'HERITAGE', 'entry_fee': 200.00,
        'opening_hours': '09:00-16:30',
        'rating': 4.5, 'is_featured': True, 'offline_available': True,
        'image_url': 'https://upload.wikimedia.org/wikipedia/commons/thumb/7/7c/Jantar_Mantar%2C_Jaipur.jpg/1280px-Jantar_Mantar%2C_Jaipur.jpg',
    },
    {
        'name': 'Nahargarh Fort',
        'description': (
            'Nahargarh Fort stands on the edge of the Aravalli Hills overlooking Jaipur city. '
            'Built in 1734 by Maharaja Sawai Jai Singh II, it offers the most spectacular '
            'panoramic view of Jaipur, especially at sunset. The fort has nine identical suites '
            'built for the maharaja\'s nine queens, each with a different mirror design. '
            'The sunrise trek is a popular activity for visitors.'
        ),
        'latitude': 26.9423, 'longitude': 75.8139,
        'category': 'HERITAGE', 'entry_fee': 100.00,
        'opening_hours': '10:00-17:30',
        'rating': 4.5, 'is_featured': True, 'offline_available': True,
        'image_url': 'https://upload.wikimedia.org/wikipedia/commons/thumb/8/84/Nahargarh_Fort.jpg/1280px-Nahargarh_Fort.jpg',
    },
    {
        'name': 'Jal Mahal',
        'description': (
            'The Water Palace (Jal Mahal) appears to float in the middle of Man Sagar Lake. '
            'Built in Rajput style with Mughal elements, this five-story palace was built by '
            'Maharaja Madho Singh I in the 18th century. Four floors lie submerged beneath '
            'the lake surface. The palace and lake are a bird sanctuary with migratory birds '
            'arriving in winter. Best viewed at dusk from the lakeside road.'
        ),
        'latitude': 26.9509, 'longitude': 75.8460,
        'category': 'NATURE', 'entry_fee': None,
        'opening_hours': 'Viewable 24 hours (entry restricted)',
        'rating': 4.4, 'is_featured': True, 'offline_available': True,
        'image_url': 'https://upload.wikimedia.org/wikipedia/commons/thumb/7/7b/JalMahal.jpg/1280px-JalMahal.jpg',
    },
    {
        'name': 'Birla Mandir',
        'description': (
            'The Birla Mandir (Laxmi Narayan Temple) is a stunning white marble temple '
            'built by the Birla family in 1988 at the foot of Moti Doongri hill. '
            'Dedicated to Lord Vishnu and Goddess Lakshmi, the temple features exquisite '
            'marble carvings and stained glass windows depicting scenes from Hindu mythology. '
            'The temple is beautifully illuminated at night.'
        ),
        'latitude': 26.8962, 'longitude': 75.8118,
        'category': 'SPIRITUAL', 'entry_fee': None,
        'opening_hours': '06:00-12:00, 16:00-20:30',
        'rating': 4.4, 'is_featured': False, 'offline_available': True,
        'image_url': 'https://upload.wikimedia.org/wikipedia/commons/thumb/4/4e/Lakshmi_Narayan_Temple_Jaipur.jpg/1280px-Lakshmi_Narayan_Temple_Jaipur.jpg',
    },
    {
        'name': 'Albert Hall Museum',
        'description': (
            'The Albert Hall Museum is the oldest museum in Rajasthan. Built in the '
            'Indo-Saracenic style, the museum houses a remarkable collection of art objects, '
            'paintings, carpets, ivory, stone, metal and wood art. It also has an Egyptian '
            'mummy on display. The building itself is a masterpiece with beautiful arches '
            'and a grand central hall. It is especially beautiful when illuminated at night.'
        ),
        'latitude': 26.9082, 'longitude': 75.8201,
        'category': 'HERITAGE', 'entry_fee': 40.00,
        'opening_hours': '09:00-17:00',
        'rating': 4.3, 'is_featured': False, 'offline_available': True,
        'image_url': 'https://upload.wikimedia.org/wikipedia/commons/thumb/3/30/Albert_Hall_museum_Jaipur.jpg/1280px-Albert_Hall_museum_Jaipur.jpg',
    },
    {
        'name': 'Johri Bazaar',
        'description': (
            'Johri Bazaar is Jaipur\'s famous jewelry market, one of the largest in India. '
            'The street is lined with shops selling precious and semi-precious gemstones, '
            'Kundan and Meenakari jewelry, silver ornaments, and colorful lac bangles. '
            'Jaipur is known as the gem capital of India — most of the world\'s cut and '
            'polished colored gemstones pass through here. Best time to visit is morning.'
        ),
        'latitude': 26.9198, 'longitude': 75.8273,
        'category': 'SHOPPING', 'entry_fee': None,
        'opening_hours': '10:00-20:00',
        'rating': 4.3, 'is_featured': False, 'offline_available': True,
        'image_url': 'https://upload.wikimedia.org/wikipedia/commons/thumb/0/0d/Johari_bazar.jpg/1280px-Johari_bazar.jpg',
    },
    {
        'name': 'Chokhi Dhani (Ethnic Village)',
        'description': (
            'Chokhi Dhani is a world-class ethnic resort that recreates traditional Rajasthani '
            'village life. Experience camel rides, puppet shows, folk dances (Ghoomar, Kalbeliya), '
            'fortune tellers, and crafts demonstrations. Enjoy an authentic Rajasthani thali '
            'served on leaf plates while seated on the ground. Live musicians create '
            'a festive atmosphere throughout the evening. A must-visit for cultural immersion!'
        ),
        'latitude': 26.7721, 'longitude': 75.8432,
        'category': 'FOOD', 'entry_fee': 900.00,
        'opening_hours': '17:00-23:00',
        'rating': 4.5, 'is_featured': True, 'offline_available': True,
        'image_url': 'https://upload.wikimedia.org/wikipedia/commons/thumb/5/53/Chokhi_Dhani.jpg/1280px-Chokhi_Dhani.jpg',
    },
]


class Command(BaseCommand):
    help = 'Seed the database with 10 Jaipur attractions from the blueprint'

    def handle(self, *args, **options):
        created = 0
        updated = 0
        for data in JAIPUR_DESTINATIONS:
            obj, was_created = Destination.objects.update_or_create(
                name=data['name'],
                defaults=data
            )
            if was_created:
                created += 1
            else:
                updated += 1

        self.stdout.write(
            self.style.SUCCESS(
                f'✅ Seed complete — {created} created, {updated} updated. '
                f'Total: {Destination.objects.count()} destinations in DB.'
            )
        )
