# 📁 Digital Asset Management System (DAMS)

[![Java](https://img.shields.io/badge/Java-17-orange)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-brightgreen)](https://spring.io/projects/spring-boot)
[![MySQL](https://img.shields.io/badge/MySQL-8.x-blue)](https://www.mysql.com/)
[![Maven](https://img.shields.io/badge/Build-Maven-red)](https://maven.apache.org/)

A robust backend application for managing digital assets — built with **Spring Boot** and **MySQL**. DAMS exposes a set of RESTful APIs that let you upload, store, search, update, and delete files while keeping rich metadata in a relational database.

---

## 📑 Table of Contents

- [Overview](#overview)
- [Features](#features)
- [Technology Stack](#technology-stack)
- [Project Structure](#project-structure)
- [Getting Started](#getting-started)
- [Configuration](#configuration)
- [REST API Endpoints](#rest-api-endpoints)
- [Database Schema](#database-schema)
- [API Documentation](#api-documentation)
- [Future Enhancements](#future-enhancements)
- [Documentation & Resources](#documentation--resources)
- [Author](#author)

---

## Overview

The **Digital Asset Management System (DAMS)** provides a simple yet extensible foundation for handling digital files at scale. Uploaded files are stored on local disk, while structured metadata (file name, type, size, path, and upload date) is persisted in a MySQL database — enabling fast search, retrieval, and lifecycle management of assets.

---

## Features

- 📤 **Upload digital assets** — single file upload with metadata capture
- 📦 **Bulk upload** — upload multiple files in a single request
- 🔍 **Retrieve asset details** — fetch metadata for stored assets
- 🔎 **Search assets** — query assets by metadata attributes
- ✏️ **Update asset information** — modify metadata for existing assets
- ⬇️ **Download files** — retrieve the original file from storage
- 🗑️ **Delete assets** — remove files and their associated metadata
- 📚 **Interactive API documentation** — explore and test endpoints via Swagger UI

---

## Technology Stack

| Category         | Technology              |
|------------------|--------------------------|
| Language         | Java 17                 |
| Framework        | Spring Boot             |
| Persistence      | Spring Data JPA         |
| Database         | MySQL                   |
| Build Tool       | Maven                   |
| API Docs         | Swagger UI               |
| Version Control  | Git & GitHub            |

---

## Project Structure

```
src
├── controller   # REST controllers handling HTTP requests
├── service      # Business logic layer
├── repository   # Spring Data JPA repositories
├── entity       # JPA entity classes (database models)
├── config       # Application & Swagger configuration
└── resources    # application.properties, static resources
```

---

## Getting Started

### Prerequisites

- Java 17+
- Maven 3.8+
- MySQL 8.x
- Git

### Installation

```bash
# Clone the repository
git clone https://github.com/<your-username>/digital-asset-management-system.git
cd digital-asset-management-system

# Build the project
mvn clean install

# Run the application
mvn spring-boot:run
```

The application will start on `http://localhost:8081` by default.

---

## Configuration

Update the database and storage settings in `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/dams_db
spring.datasource.username=root
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update

# Local storage path for uploaded files
file.upload-dir=./uploads
```

---

## REST API Endpoints

| Method | Endpoint           | Description              |
|--------|--------------------|---------------------------|
| POST   | `/upload`          | Upload a file              |
| POST   | `/uploadMultiple`  | Upload multiple files      |
| GET    | `/assets`          | Retrieve all assets        |
| GET    | `/search`          | Search assets               |
| PUT    | `/update/{id}`     | Update asset details        |
| DELETE | `/delete/{id}`     | Delete an asset              |

> 💡 GET endpoints for downloading individual files (e.g. `/download/{id}`) can be added as the API surface grows.

---

## Database Schema

Asset metadata is stored in MySQL with the following fields:

| Field         | Description                          |
|---------------|----------------------------------------|
| Asset ID      | Unique identifier (Primary Key)         |
| File Name     | Original name of the uploaded file       |
| File Path     | Storage location on disk                  |
| File Type     | MIME type / file extension                  |
| File Size     | Size of the file in bytes                     |
| Upload Date   | Timestamp of when the file was uploaded        |

---

## API Documentation

Once the application is running, interactive API documentation is available via **Swagger UI**:

```
http://localhost:8081/swagger-ui/index.html
```

---

## Future Enhancements

- 🔐 JWT Authentication
- 👥 Role-Based Access Control (RBAC)
- ☁️ Cloud Storage Integration (AWS S3)
- 🕘 File Version Management

---

## Documentation & Resources

- 📘 [Project Documentation](#)
- 📊 [Project Presentation](#)

---

## Author

**Gali Naga Sai Prasanna**


