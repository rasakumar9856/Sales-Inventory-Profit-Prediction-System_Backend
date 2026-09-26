# 📊 Sales & Inventory Profit Prediction System

A full-stack **Sales & Inventory Management System** developed using **React, Spring Boot, and MySQL**.

This application helps users manage products, track sales, monitor stock, calculate profits, and predict upcoming stock requirements and profits based on previous sales data.

## 🚀 Features

### 🔐 Authentication

* User Registration
* User Login
* Secure authentication
* User-specific product and sales data

### 📦 Product Management

* Add new products
* Store product name, image, cost price, selling price, and stock quantity
* View available products
* Track current stock
* Manage products based on the logged-in user

### 🛒 Sales Management

* Record product sales
* Enter the quantity sold
* Automatically calculate total profit
* Automatically reduce product stock after a sale

### 💰 Profit Calculation

Profit is calculated using:

```text
Profit = (Selling Price - Cost Price) × Quantity Sold
```

Example:

```text
Cost Price      = ₹100
Selling Price   = ₹150
Quantity Sold   = 5

Profit = (150 - 100) × 5
       = ₹250
```

### 📈 Dashboard

* View today's profit
* View sales information
* View available stock
* Monitor overall business performance
* Admin/all-user dashboard for total profit information

### 🔮 Profit & Stock Prediction

The system provides prediction information based on sales data to help users understand:

* Expected future stock requirements
* Expected future profit
* Product sales trends

This can help users make better inventory planning decisions.

---

## 🛠️ Technologies Used

### Frontend

* React.js
* HTML5
* CSS3
* JavaScript
* Bootstrap

### Backend

* Java
* Spring Boot
* Spring Data JPA
* Spring Security
* REST APIs

### Database

* MySQL

### Tools

* Git
* GitHub
* VS Code
* IntelliJ IDEA
* Postman

---

## 🏗️ Project Architecture

```text
React Frontend
      |
      | REST API
      ↓
Spring Boot Backend
      |
      | JPA / Hibernate
      ↓
MySQL Database
```

---

## 📂 Project Structure

### Frontend

```text
frontend/
│
├── src/
│   ├── components/
│   ├── pages/
│   ├── services/
│   ├── App.jsx
│   └── main.jsx
│
├── public/
├── package.json
└── README.md
```

### Backend

```text
backend/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── ...
│       └── resources/
│           └── application.properties
│
└── pom.xml
```

---

## 🔗 API Endpoints

### Authentication

```text
POST /auth/register
```

Used to register a new user.

```text
POST /auth/login
```

Used to authenticate an existing user.

### Product Management

Product APIs are used to:

* Add products
* Get products
* Update products
* Delete products
* Manage stock

### Sales Management

Sales APIs are used to:

* Record sales
* Calculate profit
* Upda
