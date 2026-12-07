# ElectroMove Charging Platform

## Overview
REST API to query charging stations and register charging sessions.
Built with Java 27, Spring Boot 4.2.0, Spring Data JPA and MySQL.

## Authorship
- Author: Jorge Mateo León Naupari
- Student code: u202422549
- GitHub user: mateool10
- Repository: https://github.com/mateool10/eb7773u202422549

## Database
- Schema: electromove_charging_os (created automatically)
- MySQL user: root
- MySQL password: 12345Mysql$

If your MySQL uses another password, change `spring.datasource.password` in `src/main/resources/application.properties`.

## Run
```
mvn spring-boot:run
```
Swagger UI: http://localhost:8080/swagger-ui/index.html

## Endpoints
- `GET /api/v1/charging-stations`
- `POST /api/v1/charging-sessions`

Example request body for the POST:
```json
{
  "stationId": 1,
  "vehiclePlate": "ABC123",
  "requestedEnergy": {
    "amount": 25.0,
    "unit": "KWH"
  },
  "requestedAt": "2026-12-01 07:00:00"
}
```
