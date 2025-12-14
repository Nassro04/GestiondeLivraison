CREATE TABLE drivers (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    first_name VARCHAR(255) NOT NULL,
    last_name VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    phone VARCHAR(255) NOT NULL,
    license_number VARCHAR(50) NOT NULL UNIQUE,
    years_of_experience INTEGER,
    status VARCHAR(20) NOT NULL
);

CREATE TABLE vehicles (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    license_plate VARCHAR(20) NOT NULL UNIQUE,
    make VARCHAR(255) NOT NULL,
    model VARCHAR(255) NOT NULL,
    year INTEGER,
    type VARCHAR(30) NOT NULL,
    capacity_kg DECIMAL(10, 2) NOT NULL,
    volume_m3 DECIMAL(10, 2),
    status VARCHAR(20) NOT NULL,
    mileage INTEGER
);

CREATE TABLE routes (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    date DATE NOT NULL,
    total_distance_km DECIMAL(10, 2),
    estimated_duration_minutes INTEGER,
    status VARCHAR(20) NOT NULL,
    notes VARCHAR(1000),
    created_at DATETIME(6) NOT NULL
);

CREATE TABLE deliveries (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    package_id BIGINT NOT NULL UNIQUE,
    driver_id BIGINT,
    vehicle_id BIGINT,
    route_id BIGINT,
    scheduled_date DATETIME(6),
    actual_delivery_date DATETIME(6),
    status VARCHAR(30) NOT NULL,
    priority VARCHAR(20) NOT NULL,
    notes VARCHAR(1000),
    attempt_count INTEGER DEFAULT 0,
    created_at DATETIME(6) NOT NULL,
    updated_at DATETIME(6) NOT NULL,
    FOREIGN KEY (driver_id) REFERENCES drivers(id),
    FOREIGN KEY (vehicle_id) REFERENCES vehicles(id),
    FOREIGN KEY (route_id) REFERENCES routes(id)
);
