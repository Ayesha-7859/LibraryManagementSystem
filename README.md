# Library Management System

## 1. Project Title and Description

**Project Name:** Library Management System

The Library Management System is a Java-based application designed to manage basic library operations. It helps users manage books, view available books, issue books, and return books.

The project is developed using Java and Object-Oriented Programming concepts. It consists of three main classes: Book, Library, and Main.

## 2. Features

The main features of this project include:

- Add new books to the library.
- Store book information such as ID, title, and author.
- Display available books.
- Issue books to users.
- Return issued books.
- Check book availability.
- Manage library operations through a simple menu-driven interface.

## 3. Instructions to Run the Program

**Requirements:**
- Java Development Kit (JDK 26)
- IntelliJ IDEA

**Steps:**

1. Install JDK 26 on your computer.
2. Open IntelliJ IDEA.
3. Open the Library Management System project.
4. Make sure the following files are available inside the `src` folder:
   - Book.java
   - Library.java
   - Main.java
5. Open Main.java.
6. Click the Run button to execute the program.

**Using Terminal:**

Open the terminal in the project directory and execute:

```bash
javac -d out src/Book.java src/Library.java src/Main.java
java -cp out Main
```

## 4. Usage Example

When the program starts, the user can select an operation from the displayed menu.

**Example operations:**

- Add a book.
- Display all books.
- Issue a book.
- Return a book.
- Exit the application.

**Example:**

```text
Library Management System

1. Add Book
2. Display Books
3. Issue Book
4. Return Book
5. Exit

Enter your choice: 1

Enter Book ID: 101
Enter Book Title: Java Programming
Enter Author Name: James Gosling

Book added successfully!
```

## 5. Author Information

**Author Name:** Ayesha Sohail

**Project:** Library Management System

**Language:** Java

**IDE:** IntelliJ IDEA

**Course:** Software Construction

**Documentation Tool:** Javadoc


## 6. UML Class Diagram

The following class diagram represents the structure and relationships between the Book, Library, and Main classes.

@startuml

class Book {
- int bookId
- String title
- String author
- boolean available

    + Book(int bookId, String title, String author)
    + int getBookId()
    + String getTitle()
    + String getAuthor()
    + boolean isAvailable()
    + void setAvailable(boolean available)
    + String getBookDetails()
}

class Library {
- ArrayList<Book> books

    + Library()
    + void addBook(Book book)
    + boolean issueBook(int bookId)
    + boolean returnBook(int bookId)
    + void displayBooks()
}

class Main {
+ Main()
+ static void main(String[] args)
}

Library "1" o-- "0..*" Book : manages
Main ..> Library : creates
Main ..> Book : creates

@enduml

## UML Class Diagram

The following UML diagram represents the structure
and relationships of the Library Management System.

![Library UML Diagram](docs/library-uml.png)

Relationships explained:
- Library o-- Book: One library manages multiple books. This is aggregation.
- Main ..> Library: Main creates a Library object.
- Main ..> Book: Main creates Book objects.

Usage example:

101 - Red, White & Royal Blue
102 - Clean Code
103 - Software Engineering

Issuing Book:
Red, White & Royal Blue issued successfully.

Returning Book:
Red, White & Royal Blue returned successfully.