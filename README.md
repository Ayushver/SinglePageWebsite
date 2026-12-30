# DJ RINK Backend

Spring Boot 3 REST API for DJ RINK booking inquiries. This repository contains backend code only; the Angular website remains in [AngularDJWebsite](https://github.com/Ayushver/AngularDJWebsite).

## Stack
- Java 21, Spring Boot 3.4.4, Maven
- Supabase PostgreSQL
- Spring Data JPA + Flyway migrations
- Spring Security HTTP Basic for admin endpoints

## API
- `POST /api/bookings` — public booking inquiry submission
- `GET /api/admin/bookings` — protected booking list (HTTP Basic)
- `GET /actuator/health` — health check

Booking JSON fields: `name`, `venue`, `city`, `date` (YYYY-MM-DD), `eventType`, `setLength`, `budget`, `phone`, `notes`.

## Local run
1. Copy `.env.example` values into your environment (do not commit real secrets).
2. Set `SUPABASE_DB_URL`, `SUPABASE_DB_USERNAME`, `SUPABASE_DB_PASSWORD`, `ADMIN_USERNAME`, `ADMIN_PASSWORD`, and `FRONTEND_ORIGIN`.
3. Run `./mvnw spring-boot:run` or `mvn spring-boot:run`.

Flyway creates the bookings table on startup. Hibernate validates the schema; it does not auto-create tables.

## Railway
Deploy this repository from its root. Set the environment variables listed in `.env.example`. Railway supplies `PORT` automatically. Use the Supabase PostgreSQL connection string in JDBC format with SSL enabled.

Never commit database passwords or admin credentials.
