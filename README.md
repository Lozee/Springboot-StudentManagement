Student Management System

A simple Spring Boot project to manage students using a REST API and H2 database.

Features

CRUD operations for Student entity

REST endpoints tested with Postman

In-memory H2 database

Requirements

Java 21

Maven

Run the Project
mvn spring-boot:run


Access API at http://localhost:8080/students

H2 console: http://localhost:8080/h2-console

Endpoints
Method	URL	Action
GET	/students	Get all students
GET	/students/{id}	Get student by ID
POST	/students	Add a student
PUT	/students/{id}	Update student
DELETE	/students/{id}	Delete student