# 🛒 Cartify – Full Stack E-Commerce Application

Cartify is a full-stack e-commerce platform built using modern technologies to deliver a seamless and scalable online shopping experience. It features a robust backend with Spring Boot and a dynamic frontend using React.

---

## 🚀 Features

* 🔍 Product Search & Filtering (by name, brand, type)
* 📄 Pagination & Sorting
* 🛍️ Product Listing & Details
* 🔐 User Authentication (JWT - planned)
* 📦 Order Management (planned)
* ⚡ Optimized backend using JPA Specifications
* 🧱 Clean architecture (Controller → Service → Repository)

---

## 🛠️ Tech Stack

### Backend

* Java
* Spring Boot
* Spring Data JPA
* Hibernate
* PostgreSQL
* Lombok

### Frontend

* React.js
* Tailwind CSS

### Tools

* Postman (API Testing)
* Git & GitHub

---

## 📁 Project Structure

```
com.ecommerce.cartify
│
├── controller
├── service
├── repository
├── entity
├── model
├── specification
```

---

## ⚙️ API Example

### Get Products with Filters

```
GET /products?page=0&size=10&keyword=iphone&brandId=1&typeId=2&sort=name&order=asc
```

---

## 🔧 Setup Instructions

### 1. Clone the repository

```
git clone https://github.com/your-username/cartify.git
cd cartify
```

### 2. Configure Database

Update `application.properties`:

```
spring.datasource.url=jdbc:postgresql://localhost:5432/ecomdb
spring.datasource.username=your_username
spring.datasource.password=your_password
```

### 3. Run the backend

```
mvn spring-boot:run
```

### 4. Run frontend (if added)

```
npm install
npm run dev
```

---

## 📌 Future Enhancements

* 🧾 Invoice generation (PDF)
* 💳 Payment gateway integration
* 📊 Admin dashboard
* 🔔 Notification system
* 📦 Order tracking

---

## 💼 Author

**Dhruv Goel**

