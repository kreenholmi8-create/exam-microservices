CREATE TABLE IF NOT EXISTS car_events (
    id BIGSERIAL PRIMARY KEY,
    license_plate VARCHAR(20) NOT NULL,
    brand VARCHAR(50) NOT NULL,
    model VARCHAR(50) NOT NULL,
    manufacture_year INT NOT NULL,
    event_date TIMESTAMP NOT NULL
);