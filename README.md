<h1 align="center">🔐 Full Stack Login & CRUD System</h1>

<p align="center">
  A complete login and user management system built with <b>Spring Boot (Backend)</b> and <b>Angular (Frontend)</b>.  
  It supports authentication with JWT, secure password encryption, and CRUD operations for users.
</p>

---

## 📌 Table of Contents
- [📖 Project Description](#-project-description)
- [🚀 Features](#-features)
- [🛠️ Technologies Used](#️-technologies-used)
- [📂 Project Structure](#-project-structure)
- [⚙️ Installation & Setup](#️-installation--setup)
- [👨‍💻 Author](#-author)
- [📄 License](#-license)

---

## 📖 Project Description
This project is a **full stack application** that allows users to log in securely using JWT-based authentication and manage user data through a CRUD interface. It includes:
- Backend with Spring Boot
- Frontend with Angular
- Encrypted passwords using Spring Security
- Token-based authentication for secure API access

---

## 🚀 Features
- ✅ **User Login** with JWT authentication  
- 🧑‍💼 **Admin Panel** to manage users (Create, Read, Update, Delete)  
- 🔐 **Password encryption** using BCrypt  
- 🌐 **CORS configuration** for Angular ↔ Spring Boot integration  
- 📊 Clean and responsive UI for the CRUD module

---

## 🛠️ Technologies Used

### Backend
- ☕ **Java 17**
- 🌱 **Spring Boot**
- 🔐 **Spring Security + JWT**
- 🗃️ **JPA / Hibernate**
- 🧪 **H2 / MySQL (optional)**

### Frontend
- ⚡ **Angular 17**
- 🧭 **Angular Router**
- 🌐 **HttpClient**
- 💅 **CSS (Custom styling)**

---

## 📂 Project Structure
root/
│
├── backend/ # Spring Boot application
│ ├── src/
│ └── pom.xml
│
├── frontend/ # Angular application
│ ├── src/
│ └── angular.json
│
└── README.md # Project documentation


---

## ⚙️ Installation & Setup

### 1️⃣ Clone the repository
```bash
git clone https://github.com/your-username/your-repository.git
cd your-repository
```

### 2️⃣ Run the backend Backend Setup (Spring Boot)
```bash
cd backend
./mvnw spring-boot:run
```
> The backend will run by default on http://localhost:8080

### 3️⃣ Run the frontend Frontend Setup (Angular)
```bash
cd frontend
npm install
ng serve
```
> The frontend will run by default on http://localhost:4200

---

## 👨‍💻 Author
**José Luis Carvajal**  
[GitHub Profile](https://github.com/JoseCarvajal1264)

---

## 📄 License
This project is licensed under the **MIT License**.
