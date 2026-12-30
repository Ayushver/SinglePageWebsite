# DJ RINK Website + Spring Boot Backend

This repository contains the public DJ RINK website and its Spring Boot backend.

## Deployment architecture

- **Public website:** Vercel serves the root `index.html`.
- **Backend API:** Render builds the Spring Boot application from the repository's root `Dockerfile`.
- **Database:** Supabase PostgreSQL, connected only from the backend (database credentials must never be placed in browser code).
- **Admin dashboard:** Served by Spring Boot at `/admin.html`; this is not a second Angular or Vercel frontend.

## Booking flow

The public booking form sends a JSON request to `POST /api/bookings`. The backend validates and stores it in the `bookings` table. The admin dashboard reads all saved inquiries from the protected `GET /api/admin/bookings` endpoint.

Booking JSON fields: `name`, `venue`, `city`, `date` (YYYY-MM-DD), `eventType`, `setLength`, `budget`, `phone`, `notes`.

## URLs

- Public website: https://singlepagewebsite-sigma.vercel.app/
- Backend API base: https://djrink-spring-boot.onrender.com
- Admin dashboard: https://djrink-spring-boot.onrender.com/admin.html
- Health check: https://djrink-spring-boot.onrender.com/actuator/health

The Render web service is connected to this repository. Configure the required environment variables before the backend URLs become active.

## Admin dashboard

Sign in using `ADMIN_USERNAME` and `ADMIN_PASSWORD` configured in Render. The dashboard lists all booking inquiries in the `bookings` table and supports search, status filters, summary counts, refresh, and CSV export. The dashboard page can load publicly; the data API is protected with HTTP Basic authentication.

## Required Render variables

Set these in the Render service Environment tab. Do not commit real secrets:

- `SUPABASE_DB_URL`: JDBC URL in this format: `jdbc:postgresql://<SESSION_POOLER_HOST>:5432/postgres?sslmode=require`. Copy the actual Session Pooler host from Supabase Connect; do not guess it.
- `SUPABASE_DB_USERNAME`: Session Pooler username, normally `postgres.<PROJECT_REF>`.
- `SUPABASE_DB_PASSWORD`: Supabase database password.
- `ADMIN_USERNAME`: Admin login username.
- `ADMIN_PASSWORD`: Admin password of at least 12 characters.
- `FRONTEND_ORIGIN`: `https://singlepagewebsite-sigma.vercel.app`.

Render supplies `PORT` automatically.

## Database migration

Flyway runs `src/main/resources/db/migration/V1__create_bookings_table.sql` at backend startup and creates the `bookings` table. Hibernate uses schema validation and does not create tables automatically.

## Local run

Set the variables above in your local environment, then run:

```bash
mvn spring-boot:run
```

Never commit database passwords or admin credentials.
