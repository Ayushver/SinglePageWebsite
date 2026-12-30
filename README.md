# DJ RINK Backend

Spring Boot 3 REST API and admin dashboard for DJ RINK booking inquiries. The Angular public website remains in [AngularDJWebsite](https://github.com/Ayushver/AngularDJWebsite).

## Admin dashboard
After deployment, open `https://YOUR-RAILWAY-DOMAIN/admin.html`. Sign in using `ADMIN_USERNAME` and `ADMIN_PASSWORD` configured in Railway. The dashboard lists every booking inquiry from the `bookings` table, with search, status filters, summary counts and CSV export. The dashboard shell is public; the data API remains protected with HTTP Basic authentication.

## API
- `POST /api/bookings` — public booking inquiry submission
- `GET /api/admin/bookings` — protected list of all booking inquiries
- `GET /actuator/health` — health check

Booking JSON fields: `name`, `venue`, `city`, `date` (YYYY-MM-DD), `eventType`, `setLength`, `budget`, `phone`, `notes`.

## Local run
Set `SUPABASE_DB_URL`, `SUPABASE_DB_USERNAME`, `SUPABASE_DB_PASSWORD`, `ADMIN_USERNAME`, `ADMIN_PASSWORD`, and `FRONTEND_ORIGIN` as environment variables. Run `mvn spring-boot:run`.

Flyway creates the bookings table on startup. Hibernate validates the schema; it does not auto-create tables.

## Railway
Deploy this repository from its root. Set the environment variables listed in `.env.example`. Railway supplies `PORT` automatically. Use the Supabase PostgreSQL connection string in JDBC format with SSL enabled.

Never commit database passwords or admin credentials.
