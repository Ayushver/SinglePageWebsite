CREATE TABLE IF NOT EXISTS bookings (
 id UUID PRIMARY KEY,
 name VARCHAR(120) NOT NULL,
 venue VARCHAR(180) NOT NULL,
 city VARCHAR(100) NOT NULL,
 event_date DATE NOT NULL,
 event_type VARCHAR(80) NOT NULL,
 set_length VARCHAR(40),
 budget VARCHAR(100),
 phone VARCHAR(30) NOT NULL,
 notes TEXT,
 status VARCHAR(20) NOT NULL DEFAULT 'PENDING',
 created_at TIMESTAMPTZ NOT NULL
);
CREATE INDEX IF NOT EXISTS idx_bookings_created_at ON bookings (created_at DESC);
