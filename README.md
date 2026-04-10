# 🍽️ Restaurant Management System (OOP2 Assignment)

## 📌 Overview

This project is a **Java-based Restaurant Management System** developed as part of the OOP2 module.
It demonstrates modern Java features such as **Streams, Lambdas, Concurrency, NIO2, Localization, Records, and Sealed Classes**.

The application allows users to interact with a restaurant menu through a **console-based interface**.

---

## 🚀 Features

### ✅ Core Features

* View full menu
* Filter vegetarian items
* Sort menu by price
* Group items by category
* Partition veg and non-veg items
* Find cheapest item
* Count total items

---

### ⚡ Advanced Features

* 🔹 **Concurrency** using `ExecutorService`
* 🔹 **File Handling (NIO2)** to save menu data
* 🔹 **Localization** (English & French)
* 🔹 **Date & Time API**
* 🔹 **Switch Expressions**

---

### 🧠 Modern Java Concepts

* ✔ Records (`MenuItem`)
* ✔ Sealed Classes (`FoodItem`, `VegFood`, `NonVegFood`)
* ✔ Functional Interfaces (`Predicate`)
* ✔ Streams API (Intermediate + Terminal operations)

---

## 🖥️ Interactive Console Menu

The application provides a user-driven interface:

```text
1. View Full Menu
2. View Veg Items
3. Sort by Price
4. Group by Category
5. Process Orders (Concurrency)
6. Save Menu to File
7. Show Date & Time
8. Add New Menu Item
9. Show Cheapest Item
10. Exit
```

---

## 📂 Project Structure

```text
src/
 ├── app/
 │    └── Main.java
 │
 ├── model/
 │    ├── Category.java
 │    ├── MenuItem.java
 │    ├── FoodItem.java
 │    ├── VegFood.java
 │    ├── NonVegFood.java
 │    └── Order.java
 │
 ├── service/
 │    └── RestaurantService.java
 │
 ├── util/
 │
 ├── messages_en.properties
 ├── messages_fr.properties
```

---

## 🛠️ Technologies Used

* Java (JDK 17+ / 21 / 25 features)
* Java Streams API
* Java Concurrency (ExecutorService)
* Java NIO2
* ResourceBundle (Localization)

---

## ▶️ How to Run

1. Clone the repository:

```bash
git clone https://github.com/your-username/restaurant-app.git
```

2. Open in Eclipse / IntelliJ

3. Run:

```bash
Main.java
```

---

## 📄 Sample Output

```text
---- FULL MENU ----
MenuItem[name=Pizza, price=12.5, category=VEG]
MenuItem[name=Burger, price=10.0, category=NON_VEG]
...

---- CONCURRENT ORDER PROCESSING ----
Processing Order 1 by pool-1-thread-1
Processing Order 2 by pool-1-thread-2
```

---

## 🌍 Localization

Supports:

* English 🇬🇧
* French 🇫🇷

Uses `ResourceBundle` with `.properties` files.

---

## 📊 Learning Outcomes

This project demonstrates:

* Effective use of Java Streams and Lambdas
* Clean object-oriented design
* Handling concurrency in Java
* File operations using NIO2
* Building interactive console applications

---

## 🔮 Future Improvements

* Add database integration (MySQL/PostgreSQL)
* Build GUI using JavaFX
* Convert to REST API (Spring Boot)
* Add authentication system

---

## 👨‍💻 Author

**Subhash Reddy**
MSc Software Design with Cloud Native Computing
Technological University of the Shannon, Athlone

---
