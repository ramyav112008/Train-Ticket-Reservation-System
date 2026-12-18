-- TRAIN TICKET RESERVATION SYSTEM
-- DATABASE CREATION SCRIPT

CREATE DATABASE IF NOT EXISTS train_reservation_system;

USE train_reservation_system;

-- 1. CREATE TRAINS TABLE

CREATE TABLE IF NOT EXISTS trains (
    train_id INT AUTO_INCREMENT PRIMARY KEY,
    train_name VARCHAR(100) NOT NULL,
    source VARCHAR(100) NOT NULL,
    destination VARCHAR(100) NOT NULL,
    departure_time TIME,
    arrival_time TIME,
    total_seats INT NOT NULL,
    available_seats INT NOT NULL,
    fare DECIMAL(10,2) NOT NULL
);

-- 2. CREATE PASSENGERS TABLE

CREATE TABLE IF NOT EXISTS passengers (
    passenger_id INT AUTO_INCREMENT PRIMARY KEY,
    passenger_name VARCHAR(100) NOT NULL,
    age INT NOT NULL,
    gender VARCHAR(20),
    phone VARCHAR(15)
);

-- 3. CREATE BOOKINGS TABLE

CREATE TABLE IF NOT EXISTS bookings (
    booking_id INT AUTO_INCREMENT PRIMARY KEY,
    passenger_id INT NOT NULL,
    train_id INT NOT NULL,
    journey_date DATE NOT NULL,
    seats_booked INT NOT NULL,
    total_fare DECIMAL(10,2) NOT NULL,
    booking_status VARCHAR(20) DEFAULT 'CONFIRMED',
    FOREIGN KEY (passenger_id)
        REFERENCES passengers(passenger_id),
    FOREIGN KEY (train_id)
        REFERENCES trains(train_id)
);

-- 4. INSERT SAMPLE TRAIN DETAILS

INSERT INTO trains
(train_name, source, destination, departure_time,
arrival_time, total_seats, available_seats, fare)
VALUES
('Chennai Express', 'Chennai', 'Bangalore',
'06:00:00', '12:00:00', 100, 100, 450.00),

('Coimbatore Express', 'Chennai', 'Coimbatore',
'08:30:00', '16:00:00', 120, 120, 550.00),

('Mysore Express', 'Bangalore', 'Mysore',
'09:00:00', '12:30:00', 80, 80, 300.00),

('Pandian Express', 'Chennai', 'Madurai',
'21:00:00', '06:00:00', 150, 150, 600.00);

-- END OF SCRIPT
