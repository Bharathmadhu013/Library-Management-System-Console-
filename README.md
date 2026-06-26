# 📚 Console-Based Library Management System

A lightweight, high-performance terminal application designed to fully automate core library workflows. This software provides separate, secure interactive portals for administrators (librarians) and regular members to manage digital record catalogs seamlessly through a command-line interface.

---

## 🎯 Key Features

### 👤 User Authentication
* **Multi-Role Access**: Dedicated dashboard menus tailored separately for Librarians and Members.
* **Secure Storage**: Safe credential verification logic preventing unauthorized admin system shifts.

### 🛠️ Librarian (Admin) Operations
* **Add Books**: Insert new book entries containing title, author, ISBN, and available quantity.
* **Remove Books**: Delete obsolete titles entirely or reduce specific stock levels in real-time.
* **Manage Members**: Register new student/patron profiles and track their active account status.
* **View Records**: Generate complete tabular overviews of inventory and checkout histories.

### 📖 Member (Patron) Operations
* **Book Search**: Query the catalog instantly using key filters like Title, Author, or ISBN.
* **Issue System**: Check out available books automatically while validating strict max-borrowing limits.
* **Return System**: Process easy manual check-ins that automatically restock the library inventory.
* **Fine Tracking**: Compute overdue penalties using dynamic date-difference calculation algorithms.

---

## 🏗️ Architecture & Concepts Demonstrated

* **Object-Oriented Programming (OOP)**: Clear separation using Inheritance (Person → Member/Librarian), Polymorphism, and Encapsulation.
* **Data Persistence**: Local database updates using lightweight flat-file handling (`.txt` / `.csv`) or serialization.
* **Decoupled Service Layers**: Strict structural design dividing User Interface layouts from underlying storage controllers.

---

## ⚙️ Installation & Setup

### Prerequisites
Ensure your local machine has the appropriate compiler/runtime environment installed:
* For Java: **Java JDK 8 or higher**

### Quick Setup Steps

1. **Clone the repository:**
   ```bash
   git clone https://github.com
   cd YOUR_REPO_NAME
   ```

2. **Compile the source code:**
   * **Java:**
     ```bash
     javac Main.java
     ```
 

3. **Run the application:**
   * **Java:**
     ```bash
     java Main
     ```
  


## 🖥️ Terminal Interface Preview

```text

==============================
LIBRARY MANAGEMENT SYSTEM
==============================
1. Add Book
2. View Books
3. Search Book
4. Issue Book
5. Return Book
6. Delete Book
7. Exit
Enter Choice : 1
Enter Book ID : 0012
Enter Book Title : Alices adventures in wonderland 
Enter Author Name : Lewis Carroll
Book Added Successfully.

---
