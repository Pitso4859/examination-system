# 🎓 Examination System

![Spring
Boot](https://img.shields.io/badge/Spring%20Boot-3.5.7-brightgreen)
![Java](https://img.shields.io/badge/Java-21-orange)
![MySQL](https://img.shields.io/badge/MySQL-8.0-blue)
![Bootstrap](https://img.shields.io/badge/Bootstrap-5.3.3-purple)
![Thymeleaf](https://img.shields.io/badge/Thymeleaf-3.1-green)

A comprehensive, full-stack web application for creating and managing
online examinations with role-based access control.

------------------------------------------------------------------------

## 📋 Overview

The Examination System is a modern web-based platform that digitalizes
the entire examination process. Built with Spring Boot and featuring a
responsive UI, it provides educational institutions with a complete
solution for creating, administering, and grading online exams
efficiently.

------------------------------------------------------------------------

## ✨ Features

### 🔐 Authentication & Security

-   Multi-role Access for Students, Lecturers & Administrators\
-   Secure Registration with role-specific validation\
-   BCrypt Password Encryption\
-   Session Management & secure login/logout

### 📝 Exam Management

-   Practical Exams (MCQ-only) and Final Exams (MCQ + True/False)\
-   Customizable duration and question count\
-   Automated grading with analytics

### 🎨 User Experience

-   Fully responsive UI (Bootstrap 5.3.3)\
-   Clean, intuitive design\
-   Role‑based dashboards\
-   Real‑time feedback

### 🛠️ Technical Excellence

-   RESTful Architecture\
-   MySQL persistence with proper relationships\
-   Client & server-side validation\
-   Robust error handling

------------------------------------------------------------------------

## 🏗️ Tech Stack

### Backend

-   Java 21\
-   Spring Boot 3.5.7\
-   Spring Security 6\
-   Spring Data JPA / Hibernate\
-   MySQL 8.0\
-   Maven

### Frontend

-   Thymeleaf\
-   Bootstrap 5.3.3\
-   JavaScript\
-   HTML5 / CSS3

### Tools

-   IntelliJ IDEA\
-   MySQL Workbench\
-   Git

------------------------------------------------------------------------

## 🚀 Installation

### Prerequisites

-   Java 21+\
-   MySQL 8+\
-   Maven 3.6+

### 1️⃣ Clone Repository

``` bash
git clone https://github.com/your-username/examination-system.git
cd examination-system
```

### 2️⃣ Database Setup

``` sql
CREATE DATABASE examination_system;
```

### 3️⃣ Configure Application Properties

Edit: `src/main/resources/application.properties`

``` properties
spring.datasource.username=your_mysql_username
spring.datasource.password=your_mysql_password
```

### 4️⃣ Build Project

``` bash
mvn clean package
```

### 5️⃣ Run Application

``` bash
java -jar target/examination-system-1.0.0.jar
```

Visit: **http://localhost:8080**

------------------------------------------------------------------------

## 👥 User Guides

### Students

-   Register & log in\
-   Take available exams\
-   Submit answers & view detailed results

### Lecturers

-   Create exams\
-   Add questions (MCQ / True-False)\
-   Monitor performance analytics

------------------------------------------------------------------------

## 📁 Project Structure

    examination-system/
    ├── controller/
    ├── service/
    ├── model/
    ├── dto/
    ├── repository/
    ├── config/
    └── ExaminationSystemApplication.java

------------------------------------------------------------------------

## 🔧 API Endpoints

  -----------------------------------------------------------------------------
  Method    Endpoint            Description                  Access
  --------- ------------------- ---------------------------- ------------------
  GET       /                   Home                         Public

  GET       /login              Login page                   Public

  GET       /signup             Registration                 Public

  POST      /signup             Register                     Public

  POST      /login              Authenticate                 Public

  GET       /exam/setup         Exam setup form              Lecturer

  POST      /exam/create        Create exam                  Lecturer

  GET       /exam/take          Take exam                    Student

  POST      /exam/answer        Submit answers               Student

  GET       /exam/results       View exam results            Student/Lecturer
  -----------------------------------------------------------------------------

------------------------------------------------------------------------

## 🗃️ Database Schema

Core Tables: - `users` - `students` - `lecturers` - `exams` -
`questions` - `answers`

------------------------------------------------------------------------

## 🎯 Usage Examples

### Creating an Exam (Lecturer)

1.  Login → Exam Setup\
2.  Choose type (Practical/Final)\
3.  Configure settings\
4.  Add questions

### Taking an Exam (Student)

1.  Login → Available Exams\
2.  Answer MCQ/TF questions\
3.  Submit → Instant results

------------------------------------------------------------------------

## 🐛 Troubleshooting

### Database Connection Failed

-   Ensure MySQL is running\
-   Verify credentials\
-   Confirm `examination_system` DB exists

### Port Conflict

Add in `application.properties`:

``` properties
server.port=8081
```

### Maven Issues

``` bash
mvn clean install
```

------------------------------------------------------------------------

## 🤝 Contributing

1.  Fork repo\
2.  Create a branch\
3.  Commit changes\
4.  Push and open PR

------------------------------------------------------------------------

## 📄 License

MIT License -- see LICENSE file.

------------------------------------------------------------------------

## 👨‍💻 Author

Nkotolane Pitso 

------------------------------------------------------------------------

## 🙏 Acknowledgments

-   Spring Boot Team\
-   Bootstrap Community\
-   MySQL Developers\
-   All Contributors

------------------------------------------------------------------------

⭐ **If this project helped you, leave a star!**
