🏥 Hospital Management System

A backend-driven Hospital Management System built using Java, Spring Boot, Hibernate (JPA), and MySQL. The application manages core hospital workflows including patients, doctors, departments, insurance records, and appointments through well-structured RESTful APIs.

🚀 Overview

This project simulates a real-world hospital backend system designed using monolithic layered architecture. It focuses on proper entity relationships, optimized data retrieval using projections, and clean separation of concerns across controller, service, and repository layers.

The system ensures maintainability, modularity, and efficient database interactions using industry-standard backend practices.

🛠️ Tech Stack

Language: Java

Framework: Spring Boot

ORM: Hibernate (JPA)

Database: MySQL

Build Tool: Maven

Architecture: Monolithic (Layered Architecture)

API Testing: Postman

🏗️ Architecture Design

The application follows a structured layered architecture:

Controller Layer – Exposes RESTful endpoints

Service Layer – Handles business logic

Repository Layer – Manages database operations using Spring Data JPA

Database Layer – MySQL relational database

Each entity has its own:

Repository Interface

Service Class

Service Implementation

Ensuring proper abstraction and separation of concerns.

📦 Core Entities

The system includes the following entities:

Patient

Doctor

Department

Appointment

Insurance

🔹 Blood Group Enum

An enum is used to standardize and restrict valid blood group values, improving data integrity and consistency within the Patient entity.

Example:

A_POSITIVE

B_POSITIVE

O_NEGATIVE

AB_POSITIVE

🔗 Entity Relationships (JPA Mappings)

The system implements structured entity relationships using JPA annotations:

One-to-Many

One Department → Many Doctors

One Doctor → Many Appointments

One Patient → Many Appointments

Many-to-One

Many Doctors → One Department

Many Appointments → One Patient

Many Appointments → One Doctor

One-to-One

One Patient → One Insurance

All relationships are implemented using proper foreign key constraints and mapped using:

@OneToMany

@ManyToOne

@OneToOne

@JoinColumn

This ensures referential integrity and structured data modeling.

🔄 REST API Features

The application exposes RESTful APIs for:

👤 Patient Management

Create patient

Update patient

View patient details

Delete patient

👨‍⚕️ Doctor & Department Management

Add doctors

Assign doctors to departments

Retrieve department-wise doctor lists

📅 Appointment Management

Schedule appointment

View appointment details

Link appointments to patient and doctor

🛡️ Insurance Management

Add insurance details

Link insurance with patient

All APIs follow REST conventions using proper HTTP methods:

GET

POST

PUT

DELETE

📊 Projections for Optimized Queries

To improve performance and reduce unnecessary data loading, the system uses JPA Projections.

Projections are used to:

Fetch selective fields instead of entire entity objects

Optimize query performance

Reduce payload size in API responses

This demonstrates efficient database querying practices suitable for scalable backend systems.