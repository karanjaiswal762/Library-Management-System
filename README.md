# Library Management System

# Library Management System

A console-based Library Management System built in Java to practice Object-Oriented Programming concepts.

## Features (Tested)

- Add books to the library inventory (TextBook and NovelBook)
- Register users (Member and Librarian)
- Display all books and all registered users
- Lend a book to a member
- Prevent lending a book that is already lent
- Return a book and make it available again
- Borrowing limit: a member can borrow a maximum of 5 books
- Search books by title
- Search books by type (TextBook or NovelBook)

## OOP Concepts Used

- Abstraction: abstract classes User and Book
- Inheritance: Member and Librarian extend User; TextBook and NovelBook extend Book
- Polymorphism: method overriding and method overloading (searchBooks)
- Encapsulation: private fields with getters and setters
- Interface: Lendable
- Static and final: user counter and borrow limit constant
- Collections: List of books and List of users
- Enum: Booktype

## How to Run

1. Clone the repository
2. Open it in IntelliJ IDEA
3. Run the Client class
