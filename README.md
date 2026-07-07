# Batch Booking System - Java Spring Boot

A REST API for managing training batch bookings with automatic slot assignment based on country.

## Features

- Country-based pricing (India = INR 999, International = USD 49)
- Automatic slot assignment (India = Saturday, International = Sunday)
- Maximum 20 people per batch
- Global exception handling with clean JSON error responses
- 3-layer architecture (Controller, Service, Repository)

## Tech Stack

- Java 17
- Spring Boot 3.2.5
- Spring Data JPA
- MySQL
- Maven

## API Endpoints

| Method | URL | Description |
|---|---|---|
| GET | /api/pricing?country=IN | Get pricing by country |
| GET | /api/slots?country=IN | Get available slots |
| POST | /api/booking/register | Register a booking |
| PUT | /api/booking/confirm/{id} | Confirm payment |
| GET | /api/admin/bookings | View all bookings |

## Setup

1. Clone the repository
2. Create MySQL database: CREATE DATABASE batchbooking;
3. Copy application.properties.example to application.properties
4. Update database credentials
5. Run: mvn spring-boot:run
6. Test using Postman at http://localhost:8080

## Author

Srikant Chaudhary - Java Spring Boot Developer
GitHub: github.com/S-R-I-K-A-N-T
