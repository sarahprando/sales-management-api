<div align="center">

# 💰 Sales Management API

### Backend system for managing sales, sellers, and commissions — built with Java, JDBC & MySQL

*DAO Pattern • Clean Architecture • Real-world backend foundation*

<br/>

![Java](https://img.shields.io/badge/Java-17+-ED8B00?style=for-the-badge\&logo=openjdk\&logoColor=white)
![JDBC](https://img.shields.io/badge/JDBC-007396?style=for-the-badge\&logo=java\&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-4479A1?style=for-the-badge\&logo=mysql\&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge\&logo=apachemaven\&logoColor=white)
![License](https://img.shields.io/badge/license-MIT-blue?style=for-the-badge)

<br/>

<img src="https://skillicons.dev/icons?i=java,mysql,maven,git,github" alt="Tech stack icons" />

</div>

<br/>

## 📑 Table of Contents

* [🧭 Overview](#-overview)
* [⚙️ Tech Stack](#️-tech-stack)
* [🏗️ Architecture](#️-architecture)
* [🧠 Practices Adopted](#-practices-adopted)
* [🗄️ Database Configuration](#️-database-configuration-mysql)
* [📦 Core Features](#-core-features)
* [📡 Data Operations](#-data-operations)
* [🚀 How to Run the Project](#-how-to-run-the-project)
* [🚧 Improvements under construction](#-improvements-under-construction)
* [🧩 Design Decisions](#-design-decisions)
* [📝 Notes](#-notes)
* [✅ Final Result](#-final-result)

<br/>

## 🧭 Overview

> **Sales Management API** is a backend system designed to manage sellers, departments, and sales operations, including commission-based earnings.

This project provides a structured implementation of **CRUD operations using JDBC**, applying the **DAO Pattern** to ensure clean separation of concerns and maintainability.

It simulates a **real-world business scenario**, where sales performance, organizational structure, and financial data are managed efficiently.

<br/>

## ⚙️ Tech Stack

<div align="left">
<img src="https://skillicons.dev/icons?i=java,mysql,maven" alt="Tech stack" />
</div>

| Technology     | Purpose                       |
| -------------- | ----------------------------- |
| ☕ **Java 17+** | Core programming language     |
| 🔌 **JDBC**    | Database connectivity         |
| 🐬 **MySQL**   | Relational database           |
| 📦 **Maven**   | Dependency & build management |

<br/>

## 🏗️ Architecture

The project follows the **DAO (Data Access Object) Pattern**, ensuring clear separation between business logic and data access.

```
┌────────────────────┐
│      (Future)       │
│     Controller      │  → REST endpoints (planned)
├────────────────────┤
│      (Future)       │
│       Service       │  → Business rules (planned)
├────────────────────┤
│         DAO         │  → Data access logic (JDBC)
├────────────────────┤
│       Entity        │  → Domain models (Seller, Department)
├────────────────────┤
│      Database       │  → MySQL
└────────────────────┘
```

<br/>

## 🧠 Practices Adopted

* ✅ **DAO Pattern** for data access abstraction
* ✅ **Separation of concerns**
* ✅ **Clean Code principles**
* ✅ **Reusability and modularization**
* ✅ Structured **exception handling**
* ✅ Prepared statements for **SQL safety**

<br/>

## 🗄️ Database Configuration (MySQL)

Example configuration using `db.properties`:

```properties
user=root
password=123456
dburl=jdbc:mysql://localhost:3306/salesdb?allowPublicKeyRetrieval=true&useSSL=false
```

Example database creation:

```sql
CREATE DATABASE salesdb;
```

<br/>

## 📦 Core Features

* 👤 Seller management (CRUD)
* 🏢 Department management (CRUD)
* 💰 Sales tracking structure (extensible)
* 📊 Commission-based logic (planned/extendable)
* 🔎 Search operations by ID and department
* 📋 Ordered listings and filtering

<br/>

## 📡 Data Operations

### Seller

| Operation          | Description                |
| ------------------ | -------------------------- |
| `findById`         | Retrieve seller by ID      |
| `findAll`          | List all sellers           |
| `findByDepartment` | List sellers by department |
| `insert`           | Create a new seller        |
| `update`           | Update seller data         |
| `delete`           | Remove seller              |

<br/>

### Example Query

```sql
SELECT seller.*, department.Name as DepName
FROM seller
INNER JOIN department
ON seller.DepartmentId = department.Id
WHERE seller.Id = ?
```

<br/>

## 🚀 How to Run the Project

### 1️⃣ Clone the repository

```bash
git clone https://github.com/sarahprando/sales-management-api.git
```

### 2️⃣ Configure MySQL

Create the database:

```sql
CREATE DATABASE salesdb;
```

Update your credentials in `db.properties`.

### 3️⃣ Run the application

* Import project into **Eclipse** (or your IDE)
* Ensure MySQL is running
* Run the main program class

<br/>

## 🚧 Improvements under construction

* [ ] 🌐 REST API with Spring Boot
* [ ] 🧠 Service layer implementation
* [ ] 💰 Sales entity and commission calculation
* [ ] 🔐 Authentication & authorization
* [ ] 📄 Pagination and filtering
* [ ] 🐳 Docker containerization

<br/>

## 🧩 Design Decisions

* 🏗️ **DAO Pattern** to isolate database logic
* 🔌 **JDBC** for low-level control and learning foundation
* 🐬 **MySQL** as a robust relational database
* 📦 Modular structure for future scalability
* 🔄 Designed to evolve into a **Spring Boot REST API**

<br/>

## 📝 Notes

> This project started as a learning exercise and was extended into a **real-world backend foundation**, focusing on scalability and clean architecture.

It can be easily adapted to support:

* REST APIs
* Business rule layers
* Advanced database relationships

<br/>

## ✅ Final Result

A **clean, structured, and scalable backend system**, demonstrating strong backend fundamentals and ready to evolve into a production-level API. 🚀

<br/>

<div align="center">

Made with ☕ and 💻

<img src="https://skillicons.dev/icons?i=java,mysql" />

</div>
