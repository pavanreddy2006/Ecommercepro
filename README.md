<div align="center">

# 🛒 E-Commerce Web Application

**A full-stack e-commerce platform built with Java Spring Boot**

![Java](https://img.shields.io/badge/Java-17+-orange?style=flat-square&logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-MVC-brightgreen?style=flat-square&logo=springboot)
![MySQL](https://img.shields.io/badge/MySQL-Database-blue?style=flat-square&logo=mysql)
![Maven](https://img.shields.io/badge/Build-Maven-red?style=flat-square&logo=apachemaven)
![License](https://img.shields.io/badge/License-Educational-lightgrey?style=flat-square)

</div>

---

## 📖 Project Overview

This project demonstrates the development of a complete e-commerce application using the **Spring Boot** framework. It follows the **MVC architecture** and includes product management, user management, database integration, and a web-based frontend — all wrapped in a clean, responsive interface.

---

## ✨ Features

- 🔐 User registration and login
- 🛍️ Product listing
- 📄 Product details page
- 🗂️ Category-based product organization
- 🖼️ Image display for products
- 🗄️ MySQL database integration
- 📱 Responsive user interface
- 🏗️ Spring Boot MVC architecture
- ♻️ CRUD operations for products and users

---

## 🧰 Tech Stack

<table>
<tr>
<td valign="top" width="25%">

**Backend**
- Java
- Spring Boot
- Spring MVC
- Spring Data JPA
- Hibernate
- Maven

</td>
<td valign="top" width="25%">

**Database**
- MySQL

</td>
<td valign="top" width="25%">

**Frontend**
- HTML5
- CSS3
- JavaScript
- Thymeleaf

</td>
<td valign="top" width="25%">

**Tools & IDE**
- Spring Tool Suite (STS)
- Git
- GitHub
- Maven

</td>
</tr>
</table>

---

## 📁 Project Structure

```text
src
├── main
│   ├── java/com/example/demo
│   │   ├── controller
│   │   │   ├── HomeController.java
│   │   │   ├── ProductController.java
│   │   │   └── UserController.java
│   │   ├── entity
│   │   │   ├── Product.java
│   │   │   └── User.java
│   │   ├── repository
│   │   │   ├── ProductRepository.java
│   │   │   └── UserRepository.java
│   │   ├── service
│   │   └── serviceimplementation
│   └── resources
│       ├── static
│       │   ├── css
│       │   └── images
│       ├── templates
│       └── application.properties
└── pom.xml
```

---

## ⚙️ Installation & Setup

### Prerequisites

- Java 17 or above
- Maven
- MySQL
- Spring Tool Suite / IntelliJ IDEA

### 1️⃣ Clone the Repository

```bash
git clone https://github.com/pavanreddy2006/Planning-to-Travel.git
```

### 2️⃣ Navigate to the Project

```bash
cd Planning-to-Travel
```

### 3️⃣ Configure MySQL

Update the `application.properties` file:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/ecommerce
spring.datasource.username=your_username
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

### 4️⃣ Build the Project

```bash
mvn clean install
```

### 5️⃣ Run the Application

```bash
mvn spring-boot:run
```

Then open your browser at:

```text
http://localhost:8080
```

---

## 🖼️ Screenshots

> Add screenshots of the following pages:
> - Home Page
> - Product Listing
> - Product Details
> - User Login
> - User Registration

```markdown
![Home Page](src/main/resources/static/images/homepage.png)
```

---

## 🗄️ Database Schema

### Product

| Field    | Type   |
|----------|--------|
| id       | Long   |
| name     | String |
| category | String |
| price    | Double |
| image    | String |

### User

| Field    | Type   |
|----------|--------|
| id       | Long   |
| username | String |
| email    | String |
| password | String |

---

## 🔌 API Endpoints

| Method | Endpoint         | Description             |
|--------|------------------|--------------------------|
| GET    | `/`              | Home page                |
| GET    | `/products`      | View all products        |
| GET    | `/product/{id}`  | View product details     |
| GET    | `/login`         | User login page          |
| GET    | `/register`      | User registration page   |

---

## 🎓 Learning Outcomes

Through this project, I gained practical experience in:

- Spring Boot application development
- MVC architecture
- RESTful web application concepts
- Database integration with MySQL
- JPA and Hibernate
- CRUD operations
- Maven project management
- Git and GitHub version control

---

## 🚀 Future Enhancements

- [ ] Shopping cart functionality
- [ ] Order management
- [ ] Payment gateway integration
- [ ] Admin dashboard
- [ ] Product search and filters
- [ ] Wishlist feature
- [ ] JWT authentication
- [ ] Role-based access control

---

## 👤 Author

**Pavan Reddy**

[![GitHub](https://img.shields.io/badge/GitHub-pavanreddy2006-181717?style=flat-square&logo=github)](https://github.com/pavanreddy2006)
[![LinkedIn](https://img.shields.io/badge/LinkedIn-pavanreddy2006-0077B5?style=flat-square&logo=linkedin)](https://www.linkedin.com/in/pavanreddy2006)

---

## 📄 License

This project is created for **educational, learning, and portfolio purposes**.
