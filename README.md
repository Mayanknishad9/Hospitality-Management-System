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
- ✅ Exported `.jar` for standalone execution.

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

1. Install MySQL 8 and start the server.
2. From the project folder, create the database and tables (the script creates `hospitality_db` itself):
   ```bash
   mysql -u root -p -e "source database_schema.sql"
   ```
   In MySQL Workbench, open `database_schema.sql` and run it.

| Table | Columns |
|-------|---------|
| `Hotels` | `hotel_id` (PK), `name`, `location`, `amenities` |
| `Rooms` | `room_id` (PK), `hotel_id` (FK to Hotels), `room_number`, `type`, `price`, `status` |
| `Guests` | `guest_id` (PK), `name`, `email`, `phone` |
| `Reservations` | `reservation_id` (PK), `guest_id` (FK to Guests), `room_id` (FK to Rooms), `check_in_date`, `check_out_date` |

3. Set the connection details as environment variables. The password is not stored in the code.

| Variable | Default |
|----------|---------|
| `DB_URL` | `jdbc:mysql://localhost:3306/hospitality_db` |
| `DB_USER` | `root` |
| `DB_PASSWORD` | empty |

```bash
# Windows PowerShell
$env:DB_PASSWORD = "your-password"
# Windows cmd
set DB_PASSWORD=your-password
# macOS / Linux
export DB_PASSWORD=your-password
```

Set the variable in the same terminal you start the app from.

---

## 🚀 How to Run

You need Java 8 or newer (`java -version`), a running MySQL server and the database above.

### 📦 Option 1: Run the `.jar` file

`SDE.jar` includes the MySQL JDBC driver.

```bash
java -jar SDE.jar
```

### 🔧 Option 2: Build from source

Needs a JDK. The commands use the driver bundled inside `SDE.jar`; a downloaded [MySQL Connector/J](https://dev.mysql.com/downloads/connector/j/) jar works in its place.

```bash
javac -encoding UTF-8 -d out Project/*.java

# Windows
java -cp "out;SDE.jar" Project.DashboardGUI
# macOS / Linux
java -cp "out:SDE.jar" Project.DashboardGUI
```

### ✅ Tests

The date rules can be checked without a database:

```bash
javac -encoding UTF-8 -d out Project/*.java
java -cp out Project.TestReservation
```

`Project.TestHotelDAO` is a manual check that inserts a sample hotel into your database.

---

## 📅 Booking Rules

- Dates use the `YYYY-MM-DD` format and must be real calendar dates.
- Check-out must be after check-in.
- A room cannot be booked for dates that overlap an existing reservation. A new stay may start on the day another one ends.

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
