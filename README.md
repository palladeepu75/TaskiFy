# 🚀 TaskiFy – Full-Stack Todo Management Application

TaskiFy is a full-stack Todo management web application built with **React.js** (Frontend) and **Spring Boot** (Backend).

It provides secure JWT authentication, task management, and email integration with a modern responsive interface.

---

## 🏷️ Tech Stack

`Java` `Spring Boot` `React` `JWT` `MySQL`

---

# 📑 Table of Contents

- Overview  
- Features  
- Tech Stack  
- Architecture  
- Project Structure  
- Installation & Setup  
- API Endpoints  
- Security Features  
- Email Integration  
- Usage  
- License  

---

# 📖 Overview

TaskiFy allows users to:

- Register and login securely
- Create and manage daily tasks
- Update and delete tasks
- Mark tasks as completed
- Receive email notifications

The project follows a clean separation between frontend and backend.

---

# ✨ Features

## 🔐 Authentication & Security

- JWT-based authentication
- Secure login & registration
- Role-based authorization
- Password encryption
- Protected REST APIs

---

## 📝 Todo Management

- Create new tasks
- View all tasks
- Update tasks
- Delete tasks
- Mark tasks as completed
- Set due dates

---

## 📧 Email Integration

- Gmail SMTP integration
- HTML email templates
- Email testing functionality

---

# 🛠️ Tech Stack

## 🎨 Frontend (React)

- React 18
- React Router
- Axios
- Formik
- Bootstrap
- JWT Decode

## ⚙️ Backend (Spring Boot)

- Spring Boot 3
- Spring Security
- Spring Data JPA
- MySQL
- Java Mail Sender
- JWT Authentication

---

# 🏗️ Architecture

```
Client (React - Port 5173)
        │
        │ HTTP (REST APIs)
        ▼
Spring Boot Backend (Port 8080)
        │
        ▼
MySQL Database
        │
        ▼
SMTP Server (Email Service)
```

---

# 📁 Project Structure

```
TaskiFy/
│
├── Backend/
│   └── Taskify/              # Spring Boot Backend Application
│       ├── src/main/java/
│       ├── src/main/resources/
│       └── pom.xml
│
├── Frontend/
│   └── todo-app/             # React Frontend Application
│       ├── src/
│       ├── public/
│       └── package.json
│
└── .gitignore
```

---

# ⚙️ Installation & Setup

## 1️⃣ Clone the Repository

```bash
git clone https://github.com/palladeepu75/TaskiFy.git
cd TaskiFy
```

---

## ▶️ Run Backend

1. Open:

```
Backend/Taskify
```

2. Open in Eclipse or IntelliJ
3. Configure MySQL in:

```
src/main/resources/application.properties
```

4. Run the Spring Boot application

Backend runs on:

```
http://localhost:8080
```

---

## ▶️ Run Frontend

```bash
cd Frontend/todo-app
npm install
npm run dev
```

Frontend runs on:

```
http://localhost:5173
```

---

# 🔗 Sample API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST   | /auth/login | User login |
| POST   | /auth/register | User registration |
| GET    | /todos | Get all todos |
| POST   | /todos | Create todo |
| PUT    | /todos/{id} | Update todo |
| DELETE | /todos/{id} | Delete todo |

---

# 🔒 Security Features

- JWT Token Authentication
- Password Encryption
- Protected API Endpoints
- Role-Based Access Control

---

# 📧 Email Configuration

Add your Gmail credentials inside:

```
Backend/Taskify/src/main/resources/application.properties
```

Example:

```
spring.mail.host=smtp.gmail.com
spring.mail.port=587
spring.mail.username=your_email@gmail.com
spring.mail.password=your_app_password
spring.mail.properties.mail.smtp.auth=true
spring.mail.properties.mail.smtp.starttls.enable=true
```

---

# 🚀 Usage

1. Register a new account  
2. Login to receive JWT token  
3. Manage your todos  
4. Mark tasks complete  
5. Receive email notifications  

---

# 📄 License

This project is licensed under the MIT License.

---

⭐ If you like TaskiFy, consider giving it a star!
