-- Create rooms table
CREATE TABLE IF NOT EXISTS rooms (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    room_number VARCHAR(255) UNIQUE NOT NULL,
    room_type VARCHAR(255),
    price DOUBLE,
    available BOOLEAN DEFAULT TRUE,
    description TEXT,
    ai_concierge_active BOOLEAN DEFAULT TRUE,
    temperature DOUBLE DEFAULT 22.0,
    lighting_level INT DEFAULT 75,
    curtains_open BOOLEAN DEFAULT TRUE,
    music_playing VARCHAR(255)
);

-- Create users table
CREATE TABLE IF NOT EXISTS users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    first_name VARCHAR(255) NOT NULL,
    last_name VARCHAR(255) NOT NULL,
    email VARCHAR(255) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    phone_number VARCHAR(255),
    preferred_name VARCHAR(255),
    preferred_temperature DOUBLE DEFAULT 22.0,
    lighting_preference VARCHAR(255) DEFAULT 'medium',
    music_preference VARCHAR(255),
    voice_control_enabled BOOLEAN DEFAULT TRUE,
    role VARCHAR(255) DEFAULT 'GUEST',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Create bookings table
CREATE TABLE IF NOT EXISTS bookings (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    room_id BIGINT NOT NULL,
    check_in_date DATE NOT NULL,
    check_out_date DATE NOT NULL,
    number_of_guests INT DEFAULT 1,
    special_requests TEXT,
    status VARCHAR(255) DEFAULT 'CONFIRMED',
    total_amount DOUBLE,
    ai_concierge_enabled BOOLEAN DEFAULT TRUE,
    room_configuration TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id),
    FOREIGN KEY (room_id) REFERENCES rooms(id)
);