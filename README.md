# 📚 Library Book Management System

<div align="center">

<img src="https://readme-typing-svg.demolab.com?font=Fira+Code&weight=600&size=25&pause=1000&color=36BCF7&center=true&vCenter=true&width=650&lines=Library+Book+Management+REST+API;Built+with+Java+%26+Spring+Boot;Manage+Books+Through+RESTful+APIs" alt="Animated typing introduction" />

<br/>

**A Spring Boot REST API for managing library book records efficiently.**

<br/>

<img src="https://img.shields.io/badge/Java-Backend-orange?style=for-the-badge&logo=openjdk" />
<img src="https://img.shields.io/badge/Spring%20Boot-REST%20API-6DB33F?style=for-the-badge&logo=springboot" />
<img src="https://img.shields.io/badge/Spring%20Data-JPA-6DB33F?style=for-the-badge&logo=spring" />
<img src="https://img.shields.io/badge/Build-Maven-C71A36?style=for-the-badge&logo=apachemaven" />

<br/><br/>

[![GitHub Repository](https://img.shields.io/badge/GitHub-Repository-181717?style=for-the-badge&logo=github)](https://github.com/seshadrinaidu/library-book-managementsystem)

</div>

---

## 🚀 Project Overview

The **Library Book Management System** is a backend application developed using Java and Spring Boot. It provides RESTful endpoints to manage library book information, including book titles, authors, categories, prices, publication years, and available copies.

The application follows a layered architecture and uses Spring Data JPA for database persistence and CRUD operations.

## ✨ Features

- 📖 Add new books to the library.
- 📚 Retrieve all available book records.
- 🔍 Find individual books using their unique ID.
- 🏷️ Filter books by category.
- ✏️ Update existing book information.
- 🗑️ Delete book records using their ID.
- 🔗 RESTful API design using HTTP methods.
- 🗄️ Database interaction using Spring Data JPA.

## 🛠️ Technology Stack

| Technology | Purpose |
|---|---|
| Java | Backend programming |
| Spring Boot | Application development |
| Spring Web | REST API development |
| Spring Data JPA | Database operations |
| Hibernate | ORM implementation |
| Jakarta Persistence | Entity mapping |
| Lombok | Getter and setter generation |
| Maven | Dependency management and build |
| Postman | REST API testing |

## 🏗️ Application Architecture

```text
             Client / Postman
                    |
                    v
            BookController
                    |
                    v
              BookService
                    |
                    v
               BooksImpl
                    |
                    v
                BookRepo
                    |
                    v
             Database Table
                 (books)
```

### Layer Responsibilities

| Layer | Responsibility |
|---|---|
| Entity | Defines book properties and database mapping |
| Repository | Performs database operations through JpaRepository |
| Service | Implements book management operations |
| Controller | Exposes REST API endpoints |

## 📂 Project Structure

```text
src/main/java/com/msn/librarybookmanagementsystem/
│
├── entity/
│   └── BookEntity.java
│
├── repository/
│   └── BookRepo.java
│
├── service/
│   ├── BookService.java
│   └── BooksImpl.java
│
├── controller/
│   └── BookController.java
│
└── LibraryBookManagementSystemApplication.java

src/main/resources/
└── application.properties

pom.xml
README.md
```

## 📋 Book Entity

The `BookEntity` class represents the `books` database table.

| Field | Data Type | Description |
|---|---|---|
| bookId | Long | Unique book identifier |
| bookTitle | String | Name of the book |
| author | String | Book author |
| category | String | Book category |
| price | Double | Book price |
| publishedYear | Integer | Year of publication |
| availableCopies | Integer | Number of available copies |

## 🔗 REST API Documentation

**Base URL**

```text
http://localhost:8431/books
```

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/books` | Create a new book |
| GET | `/books` | Retrieve all books |
| GET | `/books/getBookById/{id}` | Retrieve a book by ID |
| GET | `/books/category/{category}` | Retrieve books by category |
| PUT | `/books/updateBookById/{id}` | Update a book |
| DELETE | `/books/deleteBookById/{id}` | Delete a book |

## 🧪 API Request Examples

### 1. Create a Book

**POST** `/books`

```json
{
  "bookTitle": "Clean Code",
  "author": "Robert C. Martin",
  "category": "Programming",
  "price": 550.00,
  "publishedYear": 2008,
  "availableCopies": 10
}
```

### 2. Retrieve All Books

**GET** `/books`

### 3. Retrieve Book by ID

**GET** `/books/getBookById/1`

### 4. Retrieve Books by Category

**GET** `/books/category/Programming`

### 5. Update Book

**PUT** `/books/updateBookById/1`

```json
{
  "bookTitle": "Clean Code",
  "author": "Robert C. Martin",
  "category": "Software Engineering",
  "price": 600.00,
  "publishedYear": 2008,
  "availableCopies": 15
}
```

### 6. Delete Book

**DELETE** `/books/deleteBookById/1`

## ⚙️ Getting Started

### Prerequisites

- Java JDK
- Maven
- Configured relational database
- IntelliJ IDEA or any Java IDE
- Postman

### 1. Clone the Repository

```bash
git clone https://github.com/seshadrinaidu/library-book-managementsystem.git
```

### 2. Navigate to the Project

```bash
cd library-book-managementsystem
```

### 3. Configure Database

Update your database connection settings inside:

```text
src/main/resources/application.properties
```

Configure the appropriate database URL, username, password, and JPA settings.

### 4. Run the Application

```bash
mvn spring-boot:run
```

### 5. Test Using Postman

```text
http://localhost:8431/books
```

Use the documented HTTP methods and endpoints to test the application.

## 🎯 Learning Outcomes

This project helped me strengthen my understanding of:

- Spring Boot REST API development.
- CRUD operations using Spring Data JPA.
- Entity and repository mapping.
- Custom query methods such as `findByCategory()`.
- Layered application architecture.
- HTTP request mappings and path variables.
- Database persistence and backend development.

## 👨‍💻 Developer

<div align="center">

### Seshadri Naidu

**Java Backend Developer | MCA Graduate**

[![GitHub](https://img.shields.io/badge/GitHub-seshadrinaidu-181717?style=for-the-badge&logo=github)](https://github.com/seshadrinaidu)
[![LinkedIn](https://img.shields.io/badge/LinkedIn-Connect-0A66C2?style=for-the-badge&logo=linkedin)](https://www.linkedin.com/in/seshadrinaidu/)

<br/>

*Building practical backend applications and continuously improving my Java development skills.*

</div>

---

<div align="center">

<img src="https://capsule-render.vercel.app/api?type=waving&color=0:36BCF7,100:6DB33F&height=100&section=footer" width="100%" alt="Animated gradient footer"/>

**⭐ Explore the repository and follow my Java Backend Development journey!**

</div>
