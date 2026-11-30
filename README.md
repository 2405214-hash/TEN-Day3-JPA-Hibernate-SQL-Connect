# TEN Day 3 – JPA Hibernate SQL Connect

A beginner-level Spring Boot project demonstrating database integration using **Spring Data JPA, Hibernate, and H2 Database**.

## Overview

This project demonstrates how to:
- Create JPA entities using Hibernate annotations.
- Define repository interfaces using `JpaRepository`.
- Perform database operations using Spring Data JPA.
- Write custom JPQL queries.
- Connect and interact with an H2 in-memory database.

## Technologies Used

- Java 25
- Spring Boot 4.2.0
- Spring Data JPA
- Hibernate
- H2 Database
- Maven
- IntelliJ IDEA

## Project Structure


src/main/java/
└── org.example.tenday3jpahibernatesqlconnect/
    ├── entity/
    │   └── Student.java
    ├── repository/
    │   └── StudentRepository.java
    └── TenDay3JpaHibernateSqlConnectApplication.java

src/main/resources/
└── application.properties

## Features

### 1. Student Entity

The `Student` entity maps Java objects to the `students` database table.

Fields:
- id
- name
- email
- age

### 2. Student Repository

The repository extends `JpaRepository<Student, Long>` and provides built-in database operations.

### 3. Custom JPQL Queries

Two custom queries are implemented:

**Search students by name**
```java
@Query("SELECT s FROM Student s WHERE s.name = :name")
List<Student> findStudentsByName(@Param("name") String name);
```

**Find students older than a given age**
```java
@Query("SELECT s FROM Student s WHERE s.age > :age")
List<Student> findStudentsOlderThan(@Param("age") int age);
```

### 4. H2 Database Integration

The project uses an in-memory H2 database.

H2 Console URL:
`http://localhost:8083/h2-console`

Connection details:
- JDBC URL: `jdbc:h2:mem:studentdb`
- Username: `sa`
- Password: Leave blank

## Sample Data

The application inserts four sample student records:

| Name | Email | Age |
|---|---|---:|
| Rahul | rahul@gmail.com | 21 |
| Priya | priya@gmail.com | 22 |
| Aman | aman@gmail.com | 19 |
| Neha | neha@gmail.com | 24 |

## How to Run

1. Clone this repository.
2. Open the project in IntelliJ IDEA.
3. Allow Maven to download dependencies.
4. Run `TenDay3JpaHibernateSqlConnectApplication.java`.
5. Open the H2 Console at `http://localhost:8083/h2-console`.
6. Connect using the database credentials listed above.

## Learning Outcome

Successfully implemented JPA entity mapping, repository interfaces, Hibernate database integration, H2 database connectivity, and custom JPQL queries.

---

**TEN – Day 3 | Task 1: JPA Hibernate SQL Connect**
