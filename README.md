# 🍽️ TastyHub - Culinary Management Platform

[![Java](https://img.shields.io/badge/Java-17-orange?style=for-the-badge&logo=openjdk)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.1.3-brightgreen?style=for-the-badge&logo=spring)](https://spring.io/projects/spring-boot)
[![MySQL](https://img.shields.io/badge/MySQL-8.0-blue?style=for-the-badge&logo=mysql)](https://www.mysql.com/)
[![H2](https://img.shields.io/badge/H2-In--Memory-lightgrey?style=for-the-badge)](https://www.h2database.com/)
[![License](https://img.shields.io/badge/License-MIT-yellow?style=for-the-badge)](LICENSE)

**TastyHub** is a modern, full-stack culinary management system built with **Spring Boot 3**, designed for food service businesses to manage inventory, customers, orders, and administrative operations with enterprise-grade security and scalability.

**👨‍💻 Developed by:** Manish Singh Chouhan  
**📦 Version:** 2.0.0  
**📅 Year:** 2026

---

## 📋 Table of Contents

- [Overview](#-overview)
- [Features](#-features)
- [Technology Stack](#-technology-stack)
- [Architecture](#-architecture)
- [Getting Started](#-getting-started)
- [Configuration](#️-configuration)
- [API Documentation](#-api-documentation)
- [Database Schema](#-database-schema)
- [Security](#-security)
- [Deployment](#-deployment)
- [Contributing](#-contributing)
- [License](#-license)

---

## 🎯 Overview

The **Culinary Management Platform** is an enterprise-ready web application that streamlines operations for food service businesses. Built with modern Java technologies and following industry best practices, it provides a robust, scalable solution for managing culinary operations.

### ✨ Key Highlights

- 🏗️ **Clean Architecture**: Layered design with clear separation of concerns
- 🔐 **Secure**: Spring Security with role-based access control
- 💾 **Flexible Database**: Supports both MySQL (production) and H2 (development)
- 🎨 **Modern UI**: Responsive design with Thymeleaf templates
- 📊 **Rich Domain Model**: Comprehensive entities with proper validation
- ⚡ **High Performance**: Optimized queries and connection pooling
- 🧪 **Testable**: Built with testing in mind
- 📝 **Well Documented**: Comprehensive JavaDocs and README

---

## 🚀 Features

### 👥 Customer Management
- ✅ Customer registration and authentication
- ✅ Profile management with validation
- ✅ Purchase history tracking
- ✅ Account status management (active/inactive)
- ✅ Email uniqueness validation

### 📦 Product Catalog
- ✅ Culinary item CRUD operations
- ✅ Category-based organization
- ✅ Price management with BigDecimal precision
- ✅ Availability status tracking
- ✅ Advanced search and filtering
- ✅ Automatic timestamp tracking (created/modified)

### 🛒 Order Management
- ✅ Intuitive order placement
- ✅ Automatic total calculation
- ✅ Order status workflow (Pending → Confirmed → Processing → Shipped → Delivered)
- ✅ Order cancellation support
- ✅ Customer order history
- ✅ Revenue analytics
- Customer order history
- Revenue analytics and reporting

### Administrative Dashboard
- Centralized management interface
- User account administration
- Product catalog control
- Order monitoring and management
- System analytics and insights

### Security & Authentication
- Secure login for administrators and customers
- Password-protected accounts
- Role-based access control
- Session management

---

## 🏗️ Technical Architecture

### Package Structure
```
com.culinaryapp.platform/
├── models/              # Entity classes (Customer, Administrator, CulinaryItem, PurchaseOrder)
├── repositories/        # Data access layer (JPA Repositories)
├── businesslogic/       # Service layer with business logic
├── web/                 # Controllers handling HTTP requests
├── dto/                 # Data Transfer Objects
├── security/            # Security configuration
├── utilities/           # Helper classes and utilities
└── exceptions/          # Exception handlers
```

### Technology Stack

**Backend:**
- Java 17
- Spring Boot 3.1.3
- Spring Data JPA (Hibernate)
- Spring Security
- Spring Web MVC
- Maven

**Frontend:**
- Thymeleaf Template Engine
- HTML5 & CSS3
- JavaScript (Vanilla)
- Bootstrap-inspired custom CSS

**Database:**
- MySQL 8.0
- JDBC Driver

**Tools & IDE:**
- Spring Tool Suite (STS) / IntelliJ IDEA
- Maven Build Tool
- Git for version control

---

## 📋 Prerequisites

Before running this application, ensure you have:

- **Java Development Kit (JDK) 17** or higher
- **MySQL Server 8.0** or higher
- **Maven 3.6+** (or use included Maven wrapper)
- **IDE**: Eclipse, IntelliJ IDEA, or VS Code with Java extensions

---

## 🚀 Installation & Setup

### 1. Clone the Repository
```bash
git clone https://github.com/your-username/culinary-management-platform.git
cd culinary-management-platform
```

### 2. Configure MySQL Database
Create a new MySQL database (the application will auto-create tables):
```sql
CREATE DATABASE CulinaryPlatformDB;
```

Update `src/main/resources/application.properties` with your MySQL credentials:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/CulinaryPlatformDB?createDatabaseIfNotExist=true
spring.datasource.username=your_mysql_username
spring.datasource.password=your_mysql_password
```

### 3. Build the Project
Using Maven wrapper:
```bash
./mvnw clean install
```

Or using system Maven:
```bash
mvn clean install
```

### 4. Run the Application
```bash
./mvnw spring-boot:run
```

Or:
```bash
mvn spring-boot:run
```

### 5. Access the Application
Open your web browser and navigate to:
```
http://localhost:8080
```

---

## 🎮 Usage Guide

### For Administrators

1. **Access Admin Login**: Navigate to `/authenticate` or `/signin`
2. **Dashboard**: After login, access `/management/dashboard`
3. **Manage Customers**: Add, edit, or remove customer accounts
4. **Manage Products**: Control the culinary item catalog
5. **Monitor Orders**: View and manage all purchase orders
6. **Admin Accounts**: Create and manage other administrator accounts

### For Customers

1. **Browse Catalog**: Visit `/catalog` or `/items/browse`
2. **Customer Login**: Use `/authenticate` for purchasing
3. **Place Orders**: Search for items and place orders
4. **Order History**: View your purchase history
5. **Profile Management**: Update account information

---

## 📊 Database Schema

### Main Entities

**Customers Table**
- customer_id (PK)
- full_name
- email_address (unique)
- account_password
- contact_number
- registration_date
- is_active

**Administrators Table**
- administrator_id (PK)
- administrator_name
- administrator_email (unique)
- administrator_password
- phone_number
- role_designation
- account_creation_date
- last_login_timestamp
- active_status

**Culinary Items Table**
- item_id (PK)
- item_name
- item_price
- item_description
- category
- availability_status
- created_timestamp
- modified_timestamp

**Purchase Orders Table**
- purchase_order_id (PK)
- ordered_item_name
- unit_price
- ordered_quantity
- order_placement_date
- total_order_amount
- order_status
- customer_reference_id (FK)

---

## 🔐 Security Features

- **Spring Security Integration**: Comprehensive security layer
- **Password Protection**: All accounts secured with passwords
- **Role-Based Access**: Different access levels for admins and customers
- **CSRF Protection**: Cross-site request forgery prevention
- **Session Management**: Secure session handling

---

## 🛠️ API Endpoints

### Public Endpoints
- `GET /` - Homepage
- `GET /catalog` - Browse products
- `GET /find-us` - Location information
- `GET /about-us` - About page
- `GET /authenticate` - Login page
- `GET /register-account` - Registration page

### Management Endpoints (Admin)
- `POST /management/admin-authenticate` - Admin login
- `GET /management/dashboard` - Admin dashboard
- `POST /management/admin/register-new` - Add administrator
- `POST /management/customer/register` - Add customer
- `POST /items/create-new` - Add product

### Order Endpoints (Customer)
- `POST /orders/customer-signin` - Customer login
- `POST /orders/item/search` - Search products
- `POST /orders/item/place-order` - Place order
- `GET /orders/item/return-to-catalog` - Return to catalog

---

## 📝 Development Notes

### Code Quality
- Follows Spring Boot best practices
- Clean separation of concerns (MVC pattern)
- Comprehensive JavaDoc documentation
- Proper exception handling
- Transaction management with `@Transactional`

### Design Patterns Used
- **MVC Pattern**: Clear separation of Model, View, Controller
- **Repository Pattern**: Data access abstraction
- **Service Layer Pattern**: Business logic encapsulation
- **DTO Pattern**: Data transfer objects for APIs
- **Builder Pattern**: Entity construction

---

## 🤝 Contributing

This is a portfolio project developed by Manish Singh Chouhan. Suggestions and feedback are welcome!

---

## 📄 License

This project is open source and available under the MIT License.

---

## 👨‍💻 Author

**Manish Singh Chouhan**  
Full Stack Java Developer  
Email: [your-email@example.com]  
LinkedIn: [your-linkedin-profile]  
GitHub: [your-github-profile]

---

## 🙏 Acknowledgments

- Spring Boot Documentation
- Spring Data JPA Reference
- Thymeleaf Documentation
- MySQL Documentation

---

## 📞 Support

For questions or issues, please open an issue on GitHub or contact the developer directly.

---

**© 2026 Manish Singh Chouhan. All Rights Reserved.**

    - Update `application.properties` with your MySQL credentials:
      ```properties
      spring.datasource.url=jdbc:mysql://localhost:3306/tastyhub
      spring.datasource.username=root
      spring.datasource.password=root
      spring.jpa.hibernate.ddl-auto=update
      ```

4. Run the project:
    ```bash
    mvn spring-boot:run
    ```

5. Access the application:
    - Navigate to `http://localhost:8080` in your browser. 
## Website Screenshot

Here is a preview of the TastyHub interface:

![Screenshot 2025-05-19 143351](https://github.com/user-attachments/assets/3e34f54c-c986-42ac-96a4-ed7ad18035a6)
![Screenshot 2025-05-19 143427](https://github.com/user-attachments/assets/a4046d4e-8c3d-4629-8913-5543d709e80e)
![Screenshot 2025-05-19 143441](https://github.com/user-attachments/assets/09c92348-ec06-4607-9ae4-88b28cc1e0ec)
![Screenshot 2025-05-19 143452](https://github.com/user-attachments/assets/0e73aece-a28c-413d-9363-245358a0e439)
![Screenshot 2025-05-19 143504](https://github.com/user-attachments/assets/ac26bd92-0fcd-473d-a175-9bc45fdb12ba)


![image](https://github.com/user-attachments/assets/3d407958-efbe-449f-b4e1-5b08b9f8a28b)


![Screenshot 2024-08-24 194958](https://github.com/user-attachments/assets/c11a4710-69f8-42fd-b9d7-2b5278b2c8a3) 


![Screenshot 2024-08-24 220831](https://github.com/user-attachments/assets/d3cd3cdd-cda5-460a-a253-24e45cf600b0)  
![Screenshot 2024-08-24 195054](https://github.com/user-attachments/assets/733afb94-a251-4a6d-86a4-3a124e8c3469)
![Screenshot 2024-08-24 195106](https://github.com/user-attachments/assets/ef09886f-7936-4ef7-b01e-4da0008fd047) 
![Screenshot 2024-08-24 195121](https://github.com/user-attachments/assets/219272b8-3938-4b7f-ba78-817e507beee9)
![Screenshot 2024-10-03 093051](https://github.com/user-attachments/assets/d4da51a4-dfe8-4cc1-ae49-745f6e1ae17a) 
![Screenshot 2024-10-03 093106](https://github.com/user-attachments/assets/09c31cf7-e960-4ea5-a858-8807317486b7)
![Screenshot 2024-10-03 093133](https://github.com/user-attachments/assets/b1da1faa-7e71-49be-972a-432029a1e7c3) 
![Screenshot 2024-10-03 093424](https://github.com/user-attachments/assets/b0a9a1e2-6018-475a-95fc-d64980677ee7) 
![Screenshot 2024-10-03 093437](https://github.com/user-attachments/assets/b860f905-2c35-4af3-9df8-38cda70b4406)

## Project Structure

```bash
src/
├── main/
│   ├── java/
│   │   └── com.culinaryapp.platform/
│   │       ├── web/             # Contains all controllers
│   │       ├── models/          # Contains entity classes
│   │       ├── repositories/    # Repository interfaces for database interaction
│   │       └── businesslogic/   # Service layer with business logic
│   ├── resources/
│   │   ├── templates/           # Thymeleaf templates for views
│   │   ├── static/              # Static assets (CSS, JavaScript)
│   │   └── application.properties  # Project configuration
│   └── webapp/
│       └── WEB-INF/
│           └── views/           # Additional view files
└── test/                        # Test cases for unit testing
