# 🏥 Hospital Management System

A **Java-based Hospital Management System** developed using **Hibernate ORM** and **Maven**. This project is a console-based application that performs complete **CRUD (Create, Read, Update, Delete)** operations on patient records while interacting with a relational database.

The project demonstrates the implementation of **Hibernate ORM**, **Maven dependency management**, and **database connectivity** in Java.

---

# 📌 Features

- ➕ Add a new patient
- 📋 View all patient records
- 🔍 Search patient by ID
- ✏️ Update patient details
- ❌ Delete patient record
- 💾 Database integration using Hibernate ORM
- 📦 Maven project structure
- 🖥️ Console-based user interface

---

# 🛠️ Technologies Used

| Technology | Purpose |
|------------|---------|
| Java | Programming Language |
| Hibernate ORM | Object Relational Mapping |
| Maven | Dependency Management & Build Tool |
| MySQL | Database |
| JDBC | Database Connectivity |
| Eclipse / VS Code / IntelliJ IDEA | IDE |

---

# 📁 Project Structure

```
HospitalManagementSystem
│
├── src
│   ├── main
│   │   ├── java
│   │   │
│   │   ├── project
│   │   │   ├── app
│   │   │   │      MainApp.java
│   │   │   │
│   │   │   ├── dao
│   │   │   │      PatientDAO.java
│   │   │   │
│   │   │   ├── entity
│   │   │   │      Patient.java
│   │   │   │
│   │   │   └── util
│   │   │          HibernateUtil.java
│   │   │
│   │   └── resources
│   │          hibernate.cfg.xml
│
├── pom.xml
│
└── README.md
```

---

# 🗄️ Database

### Database Name

```
hospital_db
```

### Patient Table

| Column | Type |
|---------|------|
| patientId | INT (Primary Key) |
| patientName | VARCHAR(100) |
| age | INT |
| disease | VARCHAR(100) |
| doctorName | VARCHAR(100) |

---

# ⚙️ Setup and Installation

## Step 1

Clone the repository

```bash
git clone https://github.com/yourusername/HospitalManagementSystem.git
```

---

## Step 2

Open the project in:

- Eclipse
- IntelliJ IDEA
- VS Code

---

## Step 3

Configure MySQL Database

Create database

```sql
CREATE DATABASE hospital_db;
```

Update the database credentials in

```
hibernate.cfg.xml
```

Example:

```xml
<property name="hibernate.connection.url">
jdbc:mysql://localhost:3306/hospital_db
</property>

<property name="hibernate.connection.username">
root
</property>

<property name="hibernate.connection.password">
your_password
</property>
```

---

## Step 4

Install Maven Dependencies

```bash
mvn clean install
```

---

## Step 5

Run the project

Execute

```
MainApp.java
```

---

# ▶️ Usage

When the application starts, the following menu is displayed:

```
===== HOSPITAL MANAGEMENT SYSTEM =====

1. Add Patient
2. View All Patients
3. Search Patient
4. Update Patient
5. Delete Patient
6. Exit

Enter your choice:
```

### Example

#### Add Patient

```
Enter Patient ID:
101

Enter Patient Name:
Rahul Sharma

Enter Age:
25

Enter Disease:
Fever

Enter Doctor Name:
Dr. Patel

Patient Added Successfully!
```

---

#### View Patients

```
-------------------------------------------
Patient ID : 101
Name       : Rahul Sharma
Age        : 25
Disease    : Fever
Doctor     : Dr. Patel
-------------------------------------------
```

---

#### Update Patient

```
Enter Patient ID:
101

Enter New Disease:
Typhoid

Patient Updated Successfully.
```

---

#### Delete Patient

```
Enter Patient ID:
101

Patient Deleted Successfully.
```

---

# 📸 Sample Output

> Add screenshots of your application here.

Example:

```
assets/
    home.png
    add_patient.png
    view_patient.png
```

---

# 🚀 Future Enhancements

- GUI using JavaFX or Swing
- Doctor Management Module
- Appointment Booking System
- Billing Management
- Login Authentication
- Search by Patient Name
- Medical History Tracking
- Report Generation (PDF)
- Dashboard with Statistics
- Spring Boot REST API Integration

---

# 🎯 Learning Outcomes

This project helps in understanding:

- Java Programming
- Hibernate ORM
- Maven Project Management
- CRUD Operations
- Database Connectivity
- Object Relational Mapping
- Console Application Development

---

# 📦 Maven Dependency

```xml
<dependency>
    <groupId>org.hibernate.orm</groupId>
    <artifactId>hibernate-core</artifactId>
    <version>6.5.2.Final</version>
</dependency>

<dependency>
    <groupId>com.mysql</groupId>
    <artifactId>mysql-connector-j</artifactId>
    <version>9.0.0</version>
</dependency>
```

---

# 👨‍💻 Author

**Disharth Patel**

- B.Tech Computer Science Engineering
- AI & Data Science Enthusiast
- Java | Hibernate | SQL | Maven

GitHub:
```
https://github.com/Disharth-Patel
```

LinkedIn:
```
https://linkedin.com/in/disharth-patel
```

---

# ⭐ If you found this project helpful, consider giving it a Star on GitHub!
