#  Student Management System (Spring Boot)

##  Project Overview

The **Student Management System** is a backend REST API project developed using **Spring Boot**.
It allows users to perform basic student record operations such as adding, updating, retrieving, and deleting student details.

This project demonstrates my understanding of:

* REST API development
* Layered architecture (Controller → Service → Repository)
* Spring Data JPA
* MySQL database integration
* CRUD operations using Spring Boot

---

##  Technologies Used

* Java
* Spring Boot
* Spring Data JPA
* MySQL
* Maven
* REST API
* Git & GitHub

---

##  Project Structure

src/main/java
├── controller
├── service
├── repository
├── entity

---

##  Features Implemented

✔ Add Student
✔ Update Student
✔ Delete Student
✔ View All Students
✔ Database Integration using MySQL
✔ Clean Layered Architecture

---

##  API Endpoints

### Add Student

POST /student/add

### Get All Students

GET /student/get

### Update Student

PUT /student/update/{id}

### Delete Student

DELETE /student/delete/{id}

---

##  How to Run the Project

1. Clone repository
   git clone https://github.com/Ezhil-java/student-management-system.git

2. Open project in IDE (STS / IntelliJ / Eclipse)

3. Configure MySQL database in:
   application.properties

4. Run Spring Boot application

---

##  Future Improvements

* Add validation using Hibernate Validator
* Implement Exception Handling
* Add Swagger API Documentation
* Add Login Authentication using Spring Security

---

##  Author

**Ezhil**
Java Backend Developer (Fresher)
Spring Boot | REST API | MySQL
