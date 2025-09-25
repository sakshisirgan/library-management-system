drop database librarydb;
CREATE DATABASE librarydb;
USE librarydb;

CREATE TABLE books (
    id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(100) NOT NULL,
    author VARCHAR(100) NOT NULL,
    isIssued BOOLEAN DEFAULT FALSE
);

INSERT INTO books (title, author, isIssued) VALUES
('The Secret', 'Rhonda Byrne', false),
('Death: An Inside Story', 'Sadhguru', true),
('The Art of Detachment', 'Shubham Kumar Singh', false),
('You Become What You Think', 'Shubham Kumar Singh', true),
('Rich Dad Poor Dad', 'Robert T. Kiyosaki', false),
('The Power of Your Subconscious Mind', 'Joseph Murphy', true),
('Learning How to Fly', 'A.P.J. Abdul Kalam', false),
('Fear Not: Be Strong', 'Swami Vivekananda', true),
('You Can', 'George Matthew Adams', false),
('Think and Grow Rich', 'Napoleon Hill', false);

select * from books;


