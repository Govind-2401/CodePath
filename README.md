<div align="center">

# 🔗 CodePath

</div>
# 🧭 CodePath -- A Learning Companion for Data Structures and Algorithms

A beginner-friendly DSA learning platform that guides learners from
understanding concepts to approaching and solving coding problems.

**From Problem → Concept → Learn → Approach → Solve.**

[![Java](https://img.shields.io/badge/Java-21-orange.svg)](https://www.oracle.com/java/)
[![Spring
Boot](https://img.shields.io/badge/Spring%20Boot-4.x-brightgreen.svg)](https://spring.io/projects/spring-boot)
[![React](https://img.shields.io/badge/React-Frontend-61DAFB.svg)](https://react.dev/)
[![MySQL](https://img.shields.io/badge/MySQL-Database-blue.svg)](https://www.mysql.com/)
[![Vite](https://img.shields.io/badge/Vite-Build%20Tool-646CFF.svg)](https://vite.dev/)
:::

------------------------------------------------------------------------

## 📌 Table of Contents

-   [Overview](#-overview)
-   [Key Features](#-key-features)
-   [Tech Stack](#-tech-stack)
-   [Architecture & System Flow](#-architecture--system-flow)
-   [Project Structure](#-project-structure)
-   [Learning Content](#-learning-content)
-   [Getting Started](#-getting-started)
-   [API Documentation](#-api-documentation)
-   [Screenshots & UI Showcase](#-screenshots--ui-showcase)
-   [Current Project Status](#-current-project-status)
-   [Future Enhancements](#-future-enhancements)
-   [Contributing](#-contributing)

------------------------------------------------------------------------

## 🌐 Overview

**CodePath** is a web-based learning companion designed to make Data
Structures and Algorithms (DSA) more approachable, especially for
beginners.

Rather than jumping directly to solutions, learners can explore the
concepts connected to a problem, study structured notes and Java
examples, follow step-by-step dry runs, reveal hints progressively,
review pseudocode, and continue learning through curated resources.

The platform also provides a topic explorer, user authentication, a
dashboard, and problem-solving progress tracking.

------------------------------------------------------------------------

## ✨ Key Features

-   🔐 **User Authentication:** Registration and login with Spring
    Security, BCrypt password hashing, and JWT-based authentication.
-   🧩 **DSA Problem Catalogue:** Explore 50 problems across Easy,
    Medium, and Hard difficulty levels.
-   🔎 **Search & Filters:** Search by problem title or number and
    filter by difficulty.
-   📚 **Structured Learning Notes:** Beginner-friendly notes, Java
    examples, dry runs, key takeaways, and complexity analysis for 17
    curated problems.
-   💡 **Progressive Hints:** Three hints per curated problem to guide
    learners step by step.
-   📝 **Pseudocode:** Understand algorithmic steps before
    implementation.
-   🔗 **Curated Resources:** Access selected practice links, tutorials,
    articles, and Java documentation.
-   🧠 **Topic Explorer:** Explore 23 DSA topics with structured
    lessons, examples, prerequisites, and related problems.
-   📊 **Progress Tracking:** Mark problems as Attempted or Solved and
    retain progress after refresh.
-   📈 **Dashboard:** View problem-solving statistics and topic-wise
    learning information.

------------------------------------------------------------------------

## 🛠️ Tech Stack

### **Backend Frameworks & Tools**

-   **Language:** Java 21
-   **Framework:** Spring Boot 4.x
-   **REST APIs:** Spring Web
-   **Persistence:** Spring Data JPA / Hibernate
-   **Security:** Spring Security
-   **Authentication:** JWT
-   **Password Hashing:** BCrypt
-   **Database:** MySQL
-   **Build Tool:** Maven

### **Frontend & UI**

-   **Library:** React
-   **Language:** JavaScript
-   **Build Tool:** Vite
-   **Routing:** React Router
-   **HTTP Client:** Axios
-   **Icons:** Lucide React
-   **Learning Content Rendering:** React Markdown

### **Development & Testing**

-   **API Testing:** Postman
-   **IDE:** IntelliJ IDEA
-   **Version Control:** Git
-   **Repository Hosting:** GitHub

------------------------------------------------------------------------

## 🏗️ Architecture & System Flow

CodePath follows a client-server architecture. The React frontend
communicates with the Spring Boot REST API, while the backend manages
authentication, business logic, and database operations.

``` text
       +------------------------------------+
       |          Learner / Browser         |
       +------------------+-----------------+
                          |
                          v
       +------------------------------------+
       |       React + Vite Frontend        |
       | Login | Dashboard | Problems | Topics
       +------------------+-----------------+
                          |
                          | HTTP / REST (Axios)
                          | JWT Authorization
                          v
       +------------------------------------+
       |         Spring Boot Backend        |
       | Controllers | Services | Security  |
       +------------------+-----------------+
                          |
          +---------------+----------------+
          |               |                |
          v               v                v
   +-------------+ +-------------+ +-------------+
   | Authentication| | DSA Learning| |  Progress   |
   | & JWT        | | Modules     | |  Tracking   |
   +-------------+ +-------------+ +-------------+
          |               |                |
          +---------------+----------------+
                          |
                          v
       +------------------------------------+
       |               MySQL                |
       | Users | Problems | Topics | Notes   |
       | Hints | Resources | Progress       |
       +------------------------------------+
```

------------------------------------------------------------------------

## 📁 Project Structure

``` text
CodePath/
│
├── backend/
│   ├── src/main/
│   │   ├── java/com/codepath/backend/
│   │   │   ├── auth/
│   │   │   ├── config/
│   │   │   ├── problem/
│   │   │   ├── topic/
│   │   │   ├── note/
│   │   │   ├── hint/
│   │   │   ├── pseudocode/
│   │   │   ├── resource/
│   │   │   ├── progress/
│   │   │   └── dashboard/
│   │   └── resources/
│   │       ├── application.properties
│   │       └── data/
│   │           ├── problems.json
│   │           ├── topic-lessons.json
│   │           └── problem-learning-content.json
│   └── pom.xml
│
├── frontend/
│   ├── src/
│   │   ├── components/
│   │   ├── context/
│   │   ├── pages/
│   │   └── services/
│   │       └── api.js
│   ├── package.json
│   └── vite.config.js
│
└── README.md
```

*This tree highlights the main modules and key files; individual package
and component files may evolve.*

------------------------------------------------------------------------

## 📚 Learning Content

The application separates the full problem catalogue from the problems
that currently have expanded learning material.

  Learning Material                             Count
  ------------------------------------------- -------
  DSA problems in catalogue                        50
  DSA topics                                       23
  Problems with structured learning content        17
  Notes for curated problems                       18
  Progressive hints                                51
  Pseudocode entries                               17
  Learning resources                               51

### **Curated Problems**

    Problem No. Problem Name
  ------------- ------------------------------------------------
              1 Two Sum
              3 Longest Substring Without Repeating Characters
              9 Palindrome Number
             15 3Sum
             20 Valid Parentheses
             26 Remove Duplicates from Sorted Array
             27 Remove Element
             53 Maximum Subarray
            121 Best Time to Buy and Sell Stock
            125 Valid Palindrome
            136 Single Number
            141 Linked List Cycle
            169 Majority Element
            206 Reverse Linked List
            217 Contains Duplicate
            242 Valid Anagram
            704 Binary Search

**Learning flow:** Problem → Related Topics → Notes → Hints → Pseudocode
→ Learning Resources → Practice

------------------------------------------------------------------------

## 🚀 Getting Started

### Prerequisites

Ensure the following tools are installed:

-   **Java Development Kit (JDK) 21**
-   **Node.js** with npm
-   **MySQL Server**
-   **Git**
-   **IntelliJ IDEA** or another Java IDE
-   **VS Code** or another frontend editor (optional)

### Clone Repository

``` bash
git clone https://github.com/Govind-2401/CodePath.git
cd CodePath
```

### Database Configuration

1.  Start the MySQL server.
2.  Create the local database using the database name configured by the
    backend.
3.  Open `backend/src/main/resources/application.properties`.
4.  Verify the datasource URL and username.
5.  Supply the database password through the `DB_PASSWORD` environment
    variable.

Do not commit local database credentials or other secrets to GitHub.

### Environment Variables

The backend expects these environment variables:

  Variable        Description
  --------------- ----------------------------------------
  `DB_PASSWORD`   Password for the configured MySQL user
  `JWT_SECRET`    Secret key used to sign JWT tokens

Set both variables in your IDE's Run Configuration or local environment
before starting the backend. Keep the JWT secret private and
sufficiently long.

### Build and Run the Backend

Open the `backend` directory in IntelliJ IDEA.

1.  Configure **JDK 21** as the project SDK.
2.  Set `DB_PASSWORD` and `JWT_SECRET` in the application Run
    Configuration.
3.  Ensure MySQL is running and the database configuration is correct.
4.  Run the Spring Boot main application class.

Compile using the Maven wrapper:

**Windows PowerShell**

``` powershell
.\mvnw.cmd compile
```

**macOS / Linux**

``` bash
./mvnw compile
```

Backend base URL:

``` text
http://localhost:8080
```

### Run the Frontend

Open a separate terminal:

``` bash
cd frontend
npm install
npm run dev
```

If PowerShell blocks the `npm.ps1` script on Windows, use:

``` powershell
npm.cmd install
npm.cmd run dev
```

Frontend URL:

``` text
http://localhost:5173
```

Start the backend before using frontend features that require API
requests.

------------------------------------------------------------------------

## 📌 API Documentation

The backend provides REST APIs for authentication, problems, topics,
learning content, progress tracking, and dashboard statistics.

  ----------------------------------------------------------------------------------------
  Module                  Endpoint                                 Purpose
  ----------------------- ---------------------------------------- -----------------------
  Authentication          `/api/auth/register`                     Register a user

  Authentication          `/api/auth/login`                        Authenticate a user

  Problems                `/api/problems`                          Retrieve and manage DSA
                                                                   problems

  Topics                  `/api/topics`                            Retrieve and manage DSA
                                                                   topics

  Problem Topics          `/api/problems/{problemId}/topics`       Manage problem-topic
                                                                   mapping

  Notes                   `/api/notes`                             Manage learning notes

  Problem Notes           `/api/notes/problem/{problemId}`         Retrieve notes for a
                                                                   problem

  Hints                   `/api/hints`                             Manage progressive
                                                                   hints

  Problem Hints           `/api/hints/problem/{problemId}`         Retrieve hints for a
                                                                   problem

  Pseudocode              `/api/pseudocodes`                       Manage pseudocode

  Problem Pseudocode      `/api/pseudocodes/problem/{problemId}`   Retrieve problem
                                                                   pseudocode

  Resources               `/api/resources`                         Manage learning
                                                                   resources

  Problem Resources       `/api/resources/problem/{problemId}`     Retrieve resources for
                                                                   a problem

  Progress                `/api/progress`                          Manage problem-solving
                                                                   progress

  Dashboard               `/api/dashboard/stats`                   Retrieve dashboard
                                                                   statistics

  ----------------------------------------------------------------------------------------

### JWT Authorization

Protected endpoints require a valid JWT token in the request header:

``` http
Authorization: Bearer <your-jwt-token>
```

API requests can be tested using Postman while the backend is running.
For exact request and response formats, refer to the backend controllers
and DTOs.

------------------------------------------------------------------------

## 📸 Screenshots & UI Showcase

### Registration
![Registration](./Screenshot/registration.png)

### Login
![Login](./Screenshot/login.png)

### Dashboard
![Dashboard](./Screenshot/dashboard.png)

### Problems
![Problems](./Screenshot/problem.png)

### Problem Learning
![Problem Learning 1](./Screenshot/problem-learning1.png)

![Problem Learning 2](./Screenshot/problem-learning2.png)

![Problem Learning 3](./Screenshot/problem-learning3.png)

### Topics
![Topics](./Screenshot/topics.png)

### Topic Learning
![Topic Learning](./Screenshot/topic-learning.png)


------------------------------------------------------------------------

## ✅ Current Project Status

The following features have been implemented and verified during
development:

-   User registration and login.
-   Dashboard statistics and navigation.
-   50-problem catalogue with search and difficulty filters.
-   23 DSA topics and topic learning pages.
-   Structured learning content for all 17 curated problems.
-   Notes, Java examples, dry runs, hints, pseudocode, and learning
    resources.
-   Problem progress updates and persistence after refresh.
-   Backend compilation and learning-content database seeding.
-   Frontend navigation and core module verification.

### Known Follow-up Work

These improvements are planned and are **not claimed as completed**:

-   Automatic logout and redirect when a JWT expires.
-   Clear session-expired messaging and prevention of repeated failed
    API requests.
-   More consistent API error, loading, and empty-state handling.
-   Additional mobile and tablet responsiveness testing.
-   Further end-to-end testing and UI polish.

------------------------------------------------------------------------

## 🔮 Future Enhancements

-   🔐 **Improved Session Management:** Handle expired JWT sessions with
    automatic logout and a clear message.
-   📱 **Responsive UI Refinements:** Improve usability across mobile,
    tablet, and desktop screens.
-   ⚠️ **Enhanced Error Handling:** Add consistent API error messages,
    loading indicators, and empty states.
-   📚 **Expanded Learning Library:** Add structured learning material
    to more problems.
-   📊 **Advanced Progress Insights:** Add richer progress summaries and
    learning activity views.
-   🧪 **Expanded Testing:** Add broader automated and end-to-end test
    coverage.

------------------------------------------------------------------------

## 🤝 Contributing

Suggestions and improvements are welcome.

1.  Fork the repository.
2.  Create a feature branch:

``` bash
git checkout -b feature/your-feature
```

3.  Commit your changes:

``` bash
git commit -m "feat: describe your change"
```

4.  Push the branch:

``` bash
git push origin feature/your-feature
```

5.  Open a Pull Request.

------------------------------------------------------------------------

## 📄 License

This project, **CodePath: A Learning Companion for Data Structures and Algorithms**, is developed as an academic project for educational purposes as part of the Bachelor of Computer Applications (BCA) program.

© 2026 Govind Kumar. All Rights Reserved.

This project is intended for learning, academic demonstration, and educational purposes. Unauthorized commercial use, redistribution, or reproduction of this project without prior permission is not permitted.

------------------------------------------------------------------------

<div align="center">

**Made with ❤️ by [Govind Kumar](https://github.com/Govind-2401)**

</div>

[GitHub Repository](https://github.com/Govind-2401/CodePath)

*Learn the concept. Understand the approach. Solve with confidence.*
