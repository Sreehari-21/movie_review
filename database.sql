CREATE DATABASE movie_tracker;
USE movie_tracker;

CREATE TABLE movies (
    movie_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    genre VARCHAR(50),
    language VARCHAR(50),
    status VARCHAR(20)
);

CREATE TABLE ratings (
    rating_id INT AUTO_INCREMENT PRIMARY KEY,
    movie_id INT,
    rating INT,
    FOREIGN KEY (movie_id) REFERENCES movies(movie_id)
);