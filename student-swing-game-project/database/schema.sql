-- SQL script to initialize the database and tables for the Game Project
-- This script is tailored for PostgreSQL

-- Note: In PostgreSQL, database creation is typically done separately.
-- You can run: CREATE DATABASE game_project;
-- Then connect to game_project and run the table creation code below.

DROP TABLE IF EXISTS players;

CREATE TABLE players (
    id SERIAL PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    wins INT DEFAULT 0,
    losses INT DEFAULT 0,
    draws INT DEFAULT 0,
    score INT DEFAULT 0
);

-- Seed initial data
INSERT INTO players (username, password, wins, losses, draws, score) VALUES 
('student1', '12345', 0, 0, 0, 0),
('student2', '12345', 0, 0, 0, 0),
('student3', '12345', 0, 0, 0, 0),
('student4', '12345', 0, 0, 0, 0),
('student5', '12345', 0, 0, 0, 0);
