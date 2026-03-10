## REST API для управления банковскими картами.

![Java](https://img.shields.io/badge/Java-21-orange)
![Spring Boot](https://img.shields.io/badge/SpringBoot-3.3.5-brightgreen)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-Database-blue)
![Docker](https://img.shields.io/badge/Docker-Container-blue)
![Spring Security](https://img.shieldsio/badge/SpringSecurity-Authentication-green)
![JWT](https://img.shields.io/badge/JWT-Authentication-blue)
![Liquibase](https://img.shields.io/badge/Liquibase-Database%20Migration-red)


---

## Table of Contents

- [Overview](#overview)
- [Features](#features)
- [Tech Stack](#tech-stack)
- [Architecture](#architecture)
- [Running the Project](#running-the-project)
- [Authentication](#authentication)
- [API Endpoints](#api-endpoints)
- [Tests](#tests)

## Overview

Bank Card Management System — REST API сервис для управления банковскими картами.

Система позволяет:

- создавать карты
- управлять статусом карт
- выполнять переводы между картами
- использовать JWT-аутентификацию
- управлять доступом через роли

Проект реализован как backend-приложение на **Spring Boot**.

# Features

## Authentication
- JWT authentication
- Spring Security
- role-based access control
- roles:
    - `ADMIN`
    - `USER`

## Card Management
- create cards
- activate cards
- block cards
- view card list

## Transfers
- transfer money between cards
- balance validation
- transaction handling


## Tech Stack

| Technology | Purpose |
|-----------|--------|
| Java 21 | Backend language |
| Spring Boot | Application framework |
| Spring Security | Authentication & authorization |
| JWT | Token authentication |
| PostgreSQL | Database |
| Liquibase | Database migrations |
| Docker | Development environment |	

## Architecture

Client
↓
Controller Layer
↓
Service Layer
↓
Repository Layer
↓
PostgreSQL


## Running the Project
1. Clone repository
   git clone https://github.com/LagoonaB/bank-system.git
   cd bank-system
2. Start database
   docker compose up -d
3. Configure database connection(application.yaml)

4. Run application
   ./gradlew bootRun


## API Endpoints

## Auth API

| Method | Endpoint | Description |
|------|------|------|
| POST | `/api/auth/login` | User login and JWT token generation |

## Cards API

| Method | Endpoint | Description | Role |
|------|------|------|------|
| POST | `/api/cards` | Create card | ADMIN |
| GET | `/api/cards` | Get user cards | USER |
| POST | `/api/cards/{cardId}/block` | Block card | ADMIN |
| POST | `/api/cards/{cardId}/activate` | Activate card | ADMIN |

## Transfer API

| Method | Endpoint | Description | Role |
|------|------|------|------|
| POST | `/api/transfer` | Transfer money between cards | USER |



## API Documentation

Swagger UI доступен по адресу:

http://localhost:8080/swagger-ui/index.html

## Tests

Run unit tests:

```bash
./gradlew test

---


```markdown
## Author

Backend test assignment  
Spring Boot REST API
