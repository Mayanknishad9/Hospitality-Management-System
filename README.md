# 🏨 Hospitality Management System (Java + Swing + MySQL)

A complete desktop application built using **Core Java**, **Swing GUI**, and **MySQL** that allows users to manage hotel data, room bookings, guest information, and reservations — all from an intuitive interface.

---

## 📌 Features

- ✅ Add/View Hotels  
- ✅ Add/View Rooms for each hotel  
- ✅ Register/View Guests  
- ✅ Make/View Reservations (Guest ↔ Room)  
- ✅ Dashboard-based navigation  
- ✅ Live MySQL integration with JDBC  
- ✅ Exported `.jar` for standalone execution

---

## 📁 Project Structure

```
Hospitality-Management-System/
├── Project/                  # All Java source files
│   ├── Hotel.java
│   ├── Room.java
│   ├── Guest.java
│   ├── Reservation.java
│   ├── HotelDAO.java
│   ├── GuestGUI.java
│   ├── DashboardGUI.java
│   └── ...etc
├── SDE.jar                  # Compiled runnable application
├── database_schema.sql      # SQL file to create required tables
```

---

## 💾 Database Setup

1. Install MySQL and open the MySQL Command Line or Workbench.
2. Create the database:
   ```sql
   CREATE DATABASE hospitality_db;
   USE hospitality_db;
   ```
3. Run the contents of `database_schema.sql` to create tables.
4. The app connects as `root` / `root` to `jdbc:mysql://localhost:3306/hospitality_db`. If your MySQL user or password differ, edit `URL`, `USER` and `PASSWORD` in `Project/DatabaseConnector.java` and rebuild.

---

## 🚀 How to Run

### 📦 Option 1: Run the `.jar` File

1. Make sure you have Java installed:
   ```bash
   java -version
   ```
2. Run the app:
   ```bash
   java -jar SDE.jar
   ```

> 💡 Requires MySQL server running and the `hospitality_db` database set up.

---

## 🛠 Tech Stack

- Java 8/11/17
- Swing (GUI)
- MySQL 8+
- JDBC

---

## 🙋 Author

**Mayank Nishad**  
Software Engineering Expert @ xAI (SpacexAI) | Open Source Contributor  
📧 [mayankn051@gmail.com](mailto:mayankn051@gmail.com)  
🔗 [GitHub @Mayanknishad9](https://github.com/Mayanknishad9) | [LinkedIn](https://linkedin.com/in/mayanknishad)

---

## 📸 Screenshots
![image](https://github.com/user-attachments/assets/881a6715-982f-4da5-b783-d7f16680fa6d)

---

## 📜 License

This project is for educational use. All rights reserved © 2025-2026.
