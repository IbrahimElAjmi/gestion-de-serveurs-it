# Gestion de Serveurs IT

A Spring Boot REST API for managing IT servers: storing server records (IP address, RAM, rental price, admin password), querying them with various filters, and authenticating administrators.

## Overview

This project exposes a RESTful service backed by an in-memory H2 database. Each server entry stores an IP address, RAM size (in GB, must be a power of two), rental price, and an administrator password that is BCrypt-hashed before persistence. The API provides CRUD operations plus filtering, sorting, aggregation, and admin authentication endpoints.

## Problem Statement / Motivation

Managing a small fleet of IT servers (addresses, capacity, cost, credentials) manually is error-prone. This service centralizes server inventory and exposes it through a simple HTTP API, with validation on IP addresses and RAM sizes and hashed admin passwords.

## Features

- Create, read, update, and delete server records.
- Validate IP addresses (IPv4) and RAM sizes (powers of two).
- Prevent duplicate servers by IP address.
- Filter servers by RAM (greater than / less than a threshold).
- Filter servers whose RAM is greater than 64 GB.
- Search servers by IP segment.
- Sort servers by rental price (ascending / descending).
- Compute the total RAM across all servers.
- Authenticate an administrator by IP and password (BCrypt).
- H2 in-memory database with seeded sample data.
- Global exception handling with proper HTTP status codes.
- OpenAPI/Swagger UI documentation.

## Technologies & Tools

| Category | Technology |
|---|---|
| Language | Java 21 |
| Framework | Spring Boot 4.0.3 |
| Web | Spring Web MVC |
| Persistence | Spring Data JPA, Hibernate |
| Database | H2 (in-memory) |
| Security | Spring Security (CSRF disabled, all endpoints permitted), BCrypt |
| Validation | Jakarta Bean Validation |
| API Docs | springdoc-openapi 2.5.0 |
| Build | Maven (wrapper included) |

## Architecture / Project Structure

```
src/main/java/com/projetTechnique/gestionDeServeursIT/
├── GestionDeServeursItApplication.java   # Entry point
├── config/SecurityConfig.java            # Security filter chain
├── controller/ServeurController.java     # REST endpoints (/serveur)
├── model/Serveur.java                    # JPA entity
├── repository/ServeurDao.java            # Spring Data JPA repository
├── service/ServeurService.java           # Business logic
└── exceptions/                           # Custom exceptions + global handler
src/main/resources/
├── application.properties
├── schema.sql
└── data.sql
```

## Installation & Setup

Prerequisites: Java 21 and Maven (or use the included wrapper).

```bash
./mvnw spring-boot:run
```

On Windows:

```bat
mvnw.cmd spring-boot:run
```

The application starts on `http://localhost:8080`.

## Configuration

`src/main/resources/application.properties` configures the H2 in-memory database (`jdbc:h2:mem:testDb`), H2 console at `/h2-console`, and SQL initialization from `schema.sql`/`data.sql`. No external environment variables are required.

## Usage / Execution

Base URL: `http://localhost:8080/serveur`

| Method | Endpoint | Description |
|---|---|---|
| GET | `/serveur` | List all servers |
| GET | `/serveur/{id}` | Get server by id |
| POST | `/serveur/insert` | Create a server |
| PUT | `/serveur/update/{id}` | Update a server |
| DELETE | `/serveur/{id}` | Delete a server |
| GET | `/serveur/findGreater64` | Servers with RAM > 64 GB |
| GET | `/serveur/findGreater/{ram}` | Servers with RAM > ram |
| GET | `/serveur/findLess/{ram}` | Servers with RAM < ram |
| POST | `/serveur/auth` | Admin authentication (form params: adresseIp, modeDePasseAdmin) |
| GET | `/serveur/findBySegment/{segment}` | Servers whose IP contains segment |
| GET | `/serveur/findAllByOrderAsc` | Servers sorted by price ascending |
| GET | `/serveur/findAllByOrderDesc` | Servers sorted by price descending |
| GET | `/serveur/sumRam` | Total RAM across all servers |

Swagger UI: `http://localhost:8080/swagger-ui.html`. H2 console: `http://localhost:8080/h2-console`.

## Testing

Only a Spring Boot context-load smoke test exists (`GestionDeServeursItApplicationTests`). Run:

```bash
./mvnw test
```

## Future Improvements

- Add authentication/authorization instead of permitting all requests.
- Disable H2 console and web-allow-others in production.
- Hash seeded passwords in `data.sql` or seed via service.
- Add unit/integration tests for service and controller layers.
- Replace in-memory H2 with a persistent database for production use.

## Author

Ibrahim
EOF
echo done