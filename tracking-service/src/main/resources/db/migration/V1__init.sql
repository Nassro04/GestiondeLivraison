CREATE TABLE locations (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    latitude DECIMAL(10, 7) NOT NULL,
    longitude DECIMAL(10, 7) NOT NULL,
    formatted_address VARCHAR(500),
    city VARCHAR(100),
    postal_code VARCHAR(20),
    country VARCHAR(100),
    timestamp DATETIME(6) NOT NULL
);

CREATE TABLE events (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    package_id BIGINT NOT NULL,
    event_type VARCHAR(50) NOT NULL,
    category VARCHAR(20) NOT NULL,
    details VARCHAR(1000),
    performed_by VARCHAR(100),
    timestamp DATETIME(6) NOT NULL,
    location_id BIGINT,
    FOREIGN KEY (location_id) REFERENCES locations(id)
);

CREATE TABLE status_history (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    package_id BIGINT NOT NULL,
    status VARCHAR(30) NOT NULL,
    description VARCHAR(500),
    timestamp DATETIME(6) NOT NULL,
    location VARCHAR(100)
);
