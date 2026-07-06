CREATE DATABASE library_db;

USE library_db;

CREATE TABLE books (
    book_id INT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(100) NOT NULL,
    author VARCHAR(100) NOT NULL,
    category VARCHAR(50) NOT NULL,
    quantity INT NOT NULL
);


INSERT INTO books(title, author, category, quantity)
VALUES
('Java Programming', 'James Gosling', 'Programming', 10),
('Database System', 'Korth', 'Database', 8),
('Computer Networks', 'Forouzan', 'Networking', 5),
('Data Structures', 'Mark Allen Weiss', 'Programming', 12),
('Operating System', 'Galvin', 'System', 6);

SELECT * FROM books;

CREATE TABLE students (
    student_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    department VARCHAR(100) NOT NULL,
    year INT NOT NULL,
    phone VARCHAR(15) UNIQUE
);

SELECT * FROM students;

CREATE TABLE issued_books (
    issue_id INT AUTO_INCREMENT PRIMARY KEY,
    book_id INT NOT NULL,
    student_id INT NOT NULL,
    issue_date DATE NOT NULL,
    due_date DATE NOT NULL,
    return_date DATE,
    status VARCHAR(20) DEFAULT 'Issued',

    FOREIGN KEY (book_id) REFERENCES books(book_id),
    FOREIGN KEY (student_id) REFERENCES students(student_id)
);


SELECT * FROM issued_books;
SELECT * FROM students;

ALTER TABLE issued_books
ADD COLUMN fine DECIMAL(10,2) DEFAULT 0;
DESC issued_books;

SELECT issue_id, due_date, return_date, fine, status
FROM issued_books;
UPDATE issued_books
SET due_date='2026-06-25', status='Issued', return_date=NULL, fine=0
WHERE issue_id=2;
SELECT issue_id,due_date,return_date,fine,status
FROM issued_books;

ALTER TABLE issued_books
ADD COLUMN fine DECIMAL(10,2) DEFAULT 0;