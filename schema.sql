-- Hotel loyalty system database schema.
-- Safe to run multiple times as it only creates if something does not exist.

CREATE DATABASE IF NOT EXISTS hotel_loyalty_system;
USE hotel_loyalty_system;

-- Members of the loyalty program.
CREATE TABLE IF NOT EXISTS members(
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    email VARCHAR (150) NOT NULL UNIQUE,
    phone_number VARCHAR(20),
    points_balance INT NOT NULL DEFAULT 0
);

-- Rewards that members can redeem with points.
CREATE TABLE IF NOT EXISTS rewards(
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR (100) NOT NULL,
    description VARCHAR (255),
    points_cost INT NOT NULL,
    available BOOLEAN NOT NULL DEFAULT TRUE
);

-- Hotel stays. Each stay belongs to one member.
-- A member with stays cannot be deleted: ON DELETE RESTRICT.
CREATE TABLE  IF NOT EXISTS stays(
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    member_id BIGINT NOT NULL,
    check_in_date DATE NOT NULL,
    check_out_date DATE NOT NULL,
    room_type VARCHAR(50) NOT NULL,
    total_amount DECIMAL(10, 2) NOT NULL,
    points_earned INT NOT NULL DEFAULT 0,
    CONSTRAINT fk_stays_member
        FOREIGN KEY (member_id) REFERENCES members(id)
        ON DELETE RESTRICT,
    CONSTRAINT chk_stays_total_amount CHECK (total_amount >= 0),
    CONSTRAINT chk_stays_points_earned CHECK (points_earned >= 0),
    CONSTRAINT chk_stays_dates CHECK (check_out_date > check_in_date)
);

-- Points transactions. Each belongs to one member.
-- A member with transactions cannot be deleted: ON DELETE RESTRICT.
CREATE TABLE IF NOT EXISTS points_transactions(
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    member_id BIGINT NOT NULL,
    type ENUM('EARN', 'REDEEM') NOT NULL,
    description VARCHAR(255) NOT NULL,
    points INT NOT NULL,
    transaction_date DATE NOT NULL,
    CONSTRAINT fk_transactions_member
        FOREIGN KEY (member_id) REFERENCES members(id)
        ON DELETE RESTRICT,
    CONSTRAINT chk_transaction_points CHECK (points >= 0)
);