# Jaipur Tourism Companion — Django Backend

The Pink City's REST API powering the full-stack Jaipur Tourism App.

## Tech Stack
- **Django 5.0** + **Django REST Framework 3.15**
- **Knox** token-based authentication
- **SQLite** (dev) / **PostgreSQL** (production)
- **drf-spectacular** for auto OpenAPI docs

## Quick Start (Development — SQLite)

```bash
cd jaipur_backend

# Create virtual environment
python -m venv venv
venv\Scripts\activate        # Windows
# source venv/bin/activate   # Linux/Mac

# Install dependencies
pip install -r requirements.txt

# Copy env file
copy .env.example .env

# Run migrations
python manage.py migrate

# Create superuser (optional)
python manage.py createsuperuser

# Seed data
python manage.py seed_destinations
python manage.py seed_emergency
python manage.py seed_hotels

# Run development server
python manage.py runserver
```

## API Endpoints

| Method | Endpoint | Auth | Description |
|--------|----------|------|-------------|
| POST | `/api/auth/register/` | No | Register new user |
| POST | `/api/auth/login/` | No | Login → Knox token |
| POST | `/api/auth/logout/` | Token | Logout |
| GET | `/api/auth/me/` | Token | Get/update profile |
| GET | `/api/destinations/` | Optional | List destinations |
| GET | `/api/destinations/featured/` | No | Featured destinations |
| GET | `/api/destinations/nearby/?lat=&lng=&radius_km=` | No | Nearby destinations |
| POST | `/api/destinations/{id}/bookmark/` | Token | Toggle bookmark |
| GET | `/api/hotels/` | No | List hotels |
| GET | `/api/hotels/{id}/` | No | Hotel detail + rooms |
| POST | `/api/hotels/{id}/book/` | Token | Book hotel room |
| GET | `/api/bookings/hotels/` | Token | My hotel bookings |
| GET | `/api/packages/` | No | Travel packages |
| POST | `/api/packages/{id}/book/` | Token | Book package |
| GET | `/api/emergency/` | No | Emergency contacts |

## Interactive Docs
- Swagger UI: `http://localhost:8000/api/docs/`
- OpenAPI JSON: `http://localhost:8000/api/schema/`
- Django Admin: `http://localhost:8000/admin/`

## Production Setup (PostgreSQL)
1. Set `USE_SQLITE=False` in `.env`
2. Set `DATABASE_URL=postgres://user:pass@host:5432/dbname`
3. Run `gunicorn config.wsgi:application --workers 4`
