CREATE DATABASE movie_system;
USE movie_system;

CREATE TABLE movies (
  id INT AUTO_INCREMENT PRIMARY KEY,
  title VARCHAR(255),
  genre VARCHAR(100),
  rating FLOAT,
  year INT
);

CREATE TABLE users (
  id INT AUTO_INCREMENT PRIMARY KEY,
  username VARCHAR(100),
  password VARCHAR(100)
);

INSERT INTO movies (title, genre, rating, year) VALUES
('Inception', 'Sci-Fi', 8.8, 2010),
('Interstellar', 'Sci-Fi', 8.6, 2014),
('The Dark Knight', 'Action', 9.0, 2008);

/* Save this file as
MovieSystem/database/movie_system.sql

Import it in phpMyAdmin → SQL tab → paste this code → click Go.*/