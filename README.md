# 💸 Expense Tracker — Java OOP Learning Project

A console-based Expense Tracker built in Java while learning Object-Oriented Programming (OOP) concepts through project-based learning.

This project demonstrates core OOP principles applied to a real-world use case.

---

# 🎯 Purpose

This project was built as part of my journey to learn Java OOP concepts hands-on.

Instead of only learning theory, I applied concepts like:

- Inheritance
- Abstraction
- Interfaces
- Encapsulation
- Polymorphism

directly into a working project.

---

# ✨ Features

- Enter your name for a personalized session
- Add Food Expenses 🍔 with title and amount
- Add Travel Expenses 🚗 with description and amount
- View all expenses in a formatted list
- View only high-value expenses (above ₹300) with a warning
- Pay all expenses through a unified payment interface
- Save expenses automatically to a file (`Data/expenses.txt`)
- Input validation for invalid text and negative amounts
- Auto-incremented expense IDs
- Interactive menu-driven console application

---

# 🧠 OOP Concepts Covered

| Concept | Where It's Used |
|---|---|
| Abstraction | `Expense` is an abstract class forcing subclasses to implement `displayExpense()` |
| Inheritance | `FoodExpense` and `TravelExpense` extend `Expense` |
| Polymorphism | `displayExpense()` behaves differently for each expense type |
| Encapsulation | Fields are private with getters/setters |
| Interface | `PaymentMethod` interface implemented by expense classes |
| Static Members | `totalExpenses` counter and `showTotalExpenses()` |
| Method Overloading | `displayExpense()` and `displayExpense(boolean detailed)` |

---

# 📂 Project Structure

```text
ExpenseTracker/
├── src/
│   ├── main/
│   │   └── Main.java
│   │
│   ├── model/
│   │   ├── Expense.java
│   │   ├── FoodExpense.java
│   │   ├── TravelExpense.java
│   │   └── PaymentMethod.java
│   │
│   └── service/
│       └── User.java
│
├── Data/
│   └── expenses.txt
│
├── README.md
└── .gitignore
```

---

# 🛠️ Tech Stack

- Java SE 8+
- IntelliJ IDEA
- OOP Concepts
- File I/O
- Exception Handling
- Collections (`ArrayList`)

---

# 🚀 How to Run

## 1️⃣ Clone the Repository

```bash
git clone https://github.com/Anniket-singh/expense-tracker.git
cd expense-tracker
```

## 2️⃣ Compile the Project

```bash
javac -d out src/main/Main.java src/model/*.java src/service/User.java
```

## 3️⃣ Run the Application

```bash
java -cp out main.Main
```

---

# 🖥️ Sample Output

```text
Enter your name: Aniket

Welcome, Aniket! 👋

╔══════════════════════════╗
║     EXPENSE TRACKER      ║
╠══════════════════════════╣
║ 1. Add Food Expense  🍔  ║
║ 2. Add Travel Expense 🚗 ║
║ 3. View All Expenses     ║
║ 4. View High Expenses ⚠  ║
║ 5. Save to File 💾       ║
║ 6. Pay & Exit            ║
╚══════════════════════════╝

Enter choice: 1
Enter food item name: Biryani
Enter amount (₹): 250

✅ Food expense added!
```

---

# 📚 What I Learned

- Designing class hierarchies using abstract classes
- Using interfaces for shared behaviour
- Protecting data using encapsulation
- Applying polymorphism in real projects
- File handling using `FileWriter`
- Safe file operations using `try-with-resources`
- Building menu-driven console applications
- Managing collections using `ArrayList`
- Handling invalid user input properly

---

# 👨‍💻 Author

**Aniket Singh**  
B.E. — Information Science & Engineering  
Nitte Meenakshi Institute of Technology (NMIT), Bangalore

---

# ⭐ Future Improvements

- Add database integration (MySQL)
- Add GUI using JavaFX or Swing
- Export expenses as CSV/PDF
- Monthly expense analytics
- User authentication system