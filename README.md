# Event Management System

A backend web application built with **Java**, **Spring Boot**, and **Spring Data JPA** for creating, storing, and managing campus events with persistent local storage.

> **Status:** Active development — built as a core backend project while preparing for Summer 2027 software engineering internships.

## Tech Stack

* **Language:** Java

* **Framework:** Spring Boot (`spring-boot-starter-web`, `spring-boot-starter-data-jpa`)

* **Database:** H2 Database (file-based persistence)

* **Build Tool:** Maven

## Features

* Persistent event storage using a file-based H2 database (`./data/campus_db`)

* Layered Spring Boot architecture (`model` & `repository` with `JpaRepository`)

* Built-in H2 Web Console enabled for quick database inspection

* SQL query logging enabled via Hibernate (`spring.jpa.show-sql=true`)

## Prerequisites

* Java 17 or higher

* Maven (or use the included Maven wrapper / IntelliJ IDEA)

## Getting Started

1. **Clone the repository**

   ```
   git clone https://github.com/MayankYadav19/event-management-system.git
   cd event-management-system
   
   ```

2. **Run the application**

   * **IntelliJ IDEA:** Open the project and run the main Spring Boot application class.

   * **Terminal:**

     ```
     ./mvnw spring-boot:run
     
     ```

     *(On Windows PowerShell/CMD, use `mvnw.cmd spring-boot:run`.)*

3. **Access the app**
   The server starts on:

   ```
   http://localhost:8080
   
   ```

## Viewing Saved Events (H2 Console)

1. While the application is running, open **`http://localhost:8080/h2-console`** in your browser.

2. Enter these connection details:

   * **Driver Class:** `org.h2.Driver`

   * **JDBC URL:** `jdbc:h2:file:./data/campus_db`

   * **User Name:** `sa`

   * **Password:** `password`

3. Click **Connect**, then run:

   ```
   SELECT * FROM EVENT;
   
   ```

   *(Update the table name if your `@Table` annotation uses a different name.)*

## API Endpoints

| Method | Endpoint | Description | 
| ----- | ----- | ----- | 
| `GET` | `/events` | List all saved events *(update to match your controller)* | 
| `POST` | `/events` | Create a new event *(update to match your controller)* | 

## Project Structure

```
src/main/java/eventmanagement/
├── model/
│   └── Event.java
└── repository/
    └── EventRepository.java
src/main/resources/
└── application.properties

```

## Roadmap

* \[ \] Complete full CRUD REST API (`GET`, `POST`, `PUT`, `DELETE`) with input validation

* \[ \] Add user authentication (Spring Security / JWT)

* \[ \] Migrate from local H2 to PostgreSQL / MySQL for deployment

* \[ \] Connect a clean HTML/CSS/JS frontend and deploy live

## Author

**Mayank Yadav** — 2nd-year B.Tech CSE @ VIT Bhopal

GitHub: @MayankYadav19
