# MotoXpert 🚗

**A Car Service Booking Web Application built using Java and Spring Boot.**

MotoXpert is a web-based car service booking application that helps customers explore car services and submit service booking requests.

## 🚀 Features

- Customer registration and login
- Secure authentication using Spring Security
- Car service booking
- Multiple service categories:
  - Car Washing
  - Car Painting
  - Car Modification
  - Car Show
- Booking details management
- Admin-side booking management

*Note: Keep only the features that are implemented and working in your current project.*

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java 21 | Backend programming |
| Spring Boot 4.1.2 | Backend framework |
| Spring Security | Authentication and security |
| Spring Data JPA | Database operations |
| MySQL | Database |
| HTML | Page structure |
| CSS | Styling |
| JavaScript | Frontend functionality |
| Maven | Dependency management and build |

## 📸 Screenshots

Add your actual project screenshots in a folder named `screenshots`.

### Home Page
![Home Page](screenshot/home.png)

### homedownservice Page
![Booking Page](screenshots/home2.png)

### Login Page
![Login Page](screenshots/login.png)

### service select Page
![Booking Page](screenshots/serviceselect.png)

### Booking Page
![Booking Page](screenshots/book.png)

### Admin Page
![Admin Page](screenshots/admin.png)

## ⚙️ Installation and Setup

### Prerequisites

Install the following:

- Java JDK 21
- MySQL Server
- MySQL Workbench
- Git

### 1. Clone the repository

```bash
git clone https://github.com/odinzmart/MotoXpert.git
```

### 2. Open the project

Open the cloned `MotoXpert` folder in Eclipse IDE or another Java IDE.

### 3. Create the database

Open MySQL Workbench and execute:

```sql
CREATE DATABASE motoxpert;
```

If you use a different database name, update the JDBC URL accordingly.

### 4. Configure database credentials

Open:

`src/main/resources/application.properties`

Configure these environment variables:

| Variable | Example |
|---|---|
| DB_URL | jdbc:mysql://localhost:3306/motoxpert |
| DB_USERNAME | root |
| DB_PASSWORD | Your MySQL password |

Do not upload your actual database password to GitHub.

### 5. Run the application

On Windows, open Command Prompt inside the project folder and execute:

```bash
mvnw.cmd spring-boot:run
```

Alternatively, run the main Spring Boot application class from Eclipse.

### 6. Open the application

Visit:

```text
http://localhost:8080
```

## 📂 Project Structure

```text
MotoXpert/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com/project/
│       │       └── MotoXpert/
│       │
│       └── resources/
│           ├── static/
│           ├── templates/
│           └── application.properties
│
├── screenshots/
├── pom.xml
├── mvnw
├── mvnw.cmd
└── README.md
```

*Folder names may vary depending on your current project structure.*

## 👨‍💻 Developer

**Ganga Chanthnu**

B.Sc. Computer Science Graduate

GitHub: https://github.com/odinzmart

---

⭐ If you find this project interesting, feel free to explore the repository.
