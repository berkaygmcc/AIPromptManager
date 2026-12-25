# AI Prompt Manager

A web-based application built with React and Spring Boot for managing and organizing AI prompts.

The application provides a user-friendly interface for creating, editing, deleting, and organizing AI prompts. It uses a Spring Boot backend and a MySQL database to manage application data.

The frontend is developed with React and Vite, and Electron is used to run the web application as a desktop application.

## Screenshots

<!-- Add your application screenshots here -->

### Login
<img width="1180" height="759" alt="Login" src="https://github.com/user-attachments/assets/8608eba6-db79-4b4c-a32f-22dd6a4f1b74" />

### Register
<img width="1180" height="760" alt="Register" src="https://github.com/user-attachments/assets/6a2b0188-abad-4c3b-9010-a082f1c0b32d" />

### Dashboard
<img width="1180" height="760" alt="Dashboard" src="https://github.com/user-attachments/assets/409f5c0f-8b77-4063-a1b0-0c9af61b032b" />

### Prompt Details
<img width="1179" height="759" alt="PromptDetails" src="https://github.com/user-attachments/assets/6882c1d7-ab5f-4d8a-88c4-5410c4cbe7b8" />

### Edit Prompt
<img width="1184" height="757" alt="EditPrompt" src="https://github.com/user-attachments/assets/5cf6aac2-5468-4eea-9ee8-a986637dddce" />

### New Prompt
<img width="1181" height="759" alt="NewPrompt" src="https://github.com/user-attachments/assets/0a22d028-57a4-4e0a-bf46-a58dea09d574" />


## Features

- **User Authentication:** User registration and login.
- **Prompt Management:** Create, view, update, and delete AI prompts.
- **AI Model Management:** Organize prompts according to AI providers and models.
- **Category Management:** Categorize prompts for easier organization.
- **MySQL Database:** Store user information, prompts, categories, and AI model data.
- **REST API:** Communicate between the frontend and backend using HTTP requests and JSON.

## Technologies Used

### Frontend
- React
- JavaScript
- Vite
- Electron

### Backend
- Java 21
- Spring Boot
- Spring MVC
- Spring JDBC
- Maven

### Database
- MySQL

### Other Tools
- Git & GitHub
- MySQL Workbench
- BCrypt Password Hashing

## Project Architecture

The application is built with a web-based frontend and a Java backend. Electron provides a desktop environment for running the React application.

```text
       Web Browser / Electron
                 |
           React + Vite
                 |
            HTTP / JSON
                 |
          Spring Boot API
                 |
             Controller
                 |
              Service
                 |
             Repository
             JdbcTemplate
                 |
               MySQL
```

- **React + Vite:** Builds the web-based user interface.
- **Electron:** Allows the frontend to run as a desktop application.
- **Controller:** Handles incoming HTTP requests.
- **Service:** Contains the application's business logic.
- **Repository:** Performs database operations using JdbcTemplate.
- **MySQL:** Stores application data.

## Database Structure

The application uses a MySQL database named `ai_prompt_manager`.

| Table | Description |
|---|---|
| `users` | Stores user account information. |
| `ai_models` | Stores AI providers and model information. |
| `categories` | Stores prompt categories. |
| `prompts` | Stores prompts and their related information. |

## Installation and Setup

### Prerequisites

Make sure you have the following installed:

- Java JDK 21
- Node.js and npm
- MySQL Server
- Git

### 1. Clone the Repository

```bash
git clone https://github.com/berkaygmcc/AI-Prompt-Manager.git
cd AI-Prompt-Manager
```

### 2. Configure the Database

Create a MySQL database:

```sql
CREATE DATABASE ai_prompt_manager;
```

Configure your database connection settings in the backend's `application.properties` file.

### 3. Run the Backend

Open a terminal:

```bash
cd backend
```

Run the Spring Boot application:

**Windows:**
```bash
mvnw.cmd spring-boot:run
```

**Linux / macOS:**
```bash
./mvnw spring-boot:run
```

### 4. Run the Frontend

Open another terminal:

```bash
cd desktop
npm install
npm run dev
```

The Vite development server will provide a local address in the terminal. Open that address in your browser.

### 5. Run the Desktop Application with Electron

Open another terminal in the desktop directory and run:

```bash
npm run electron
```
This starts the Electron desktop application, allowing you to use the web-based application in a desktop window.

## Project Purpose

This project was developed to practice full-stack web application development using Java, Spring Boot, React, Electron, and MySQL.

It focuses on building a practical web application that can also run as a desktop application through Electron. The project covers user authentication, database operations, REST API communication, and a layered backend architecture.
