# ♻️ Smart Waste Management System

A desktop-based **Smart Waste Management System** built using **Java Swing** and **MySQL**, designed to efficiently manage waste reporting, monitoring, and status tracking.

The system helps users report waste-related issues while allowing administrators to manage, monitor, and update waste reports effectively. This project supports **SDG 11 – Sustainable Cities and Communities** by promoting cleaner and smarter waste management practices.

---

## 🚀 Features

### 🔐 Authentication & Role-Based Access

* Secure login system
* Separate dashboards for:

  * 👤 Users
  * 🛠 Admin

---

### 👤 User Module

* User Registration & Login
* Submit Waste Reports
* Add:

  * 📍 Location
  * ♻️ Waste Type
  * ⚠️ Danger Level
  * 📝 Description
* Logout Feature

---

### 🛠 Admin Module

* View all waste reports
* Search reports by location
* Select report ID
* Update waste report status
* Scrollable report management panel
* Clean two-sided admin dashboard

---

### 📋 Waste Report Management

* Submit and manage waste complaints
* Track report status
* Waste categorization system
* Danger level identification
* Location-based report filtering

---

## 🛠 Tech Stack

* **Frontend:** Java Swing (GUI)
* **Backend:** Java (JDBC)
* **Database:** MySQL
* **IDE:** Eclipse IDE

---

## 🗂 Database Design

The system uses a relational database with the following tables:

* `users` → Stores login credentials
* `reports` → Stores waste report details

---

## ⚙️ How to Run

1. Clone the repository:

   ```bash
   git clone https://github.com/yourusername/smart-waste-management-system.git
   ```

2. Import the project into your IDE (IntelliJ / Eclipse)

3. Configure MySQL database connection in:

   ```
   SmartWasteApp.java
   ```

4. Add MySQL Connector/J library to the project

5. Run:

   ```
   SmartWasteApp.java
   ```

---

## 💡 Key Highlights

* Role-based dashboard system
* Real-time waste report management
* Search and filtering functionality
* Scrollable admin report panel
* Responsive full-screen UI
* JDBC database integration

---

## 📈 Future Improvements

* Google Maps Integration
* Email Notifications
* AI-Based Waste Detection
* Analytics Dashboard
* Mobile Application Version
* Cloud Database Integration

---

Developed for college project by **Avani D**.
