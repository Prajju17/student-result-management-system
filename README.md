# 🎓 Student Result Management System

A full-stack Java web application to manage student academic records with semester-wise tracking, SGPA/CGPA calculation, and a modern dashboard interface.

---

## 🚀 Features

- 📚 Semester-wise marks entry
- 📊 Automatic SGPA & CGPA calculation
- 👨‍🏫 Teacher dashboard to view students by semester
- ✏️ Update/Delete subject marks
- 🔍 Search student by USN
- ➕ Add next semester marks seamlessly
- 🎨 Modern UI with background images and glassmorphism design
- 🔒 Duplicate prevention using database constraints

---

## 🛠️ Tech Stack

- Java (Servlets, JSP)
- MySQL
- Apache Tomcat
- HTML, CSS (Modern UI)

---

## 📂 Project Structure

- `servlet/` → Controllers
- `service/` → DB connection & logic
- `WEB-INF/` → Protected JSP pages
- `WebContent/` → UI pages

---

## ⚙️ How to Run

1. Clone the repo
2. Import into Eclipse (Dynamic Web Project)
3. Configure Apache Tomcat
4. Setup MySQL database (`student_db`)
5. Run on server

---

## 🎯 Key Highlights

- Designed normalized database schema
- Implemented SGPA/CGPA logic
- Built responsive UI with modern styling
- Ensured data integrity with unique constraints

---

## 📌 Future Improvements

- Role-based login (Student/Teacher)
- Graph visualization of CGPA
- PDF export of results
