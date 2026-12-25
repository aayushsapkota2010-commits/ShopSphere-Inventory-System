# ShopSphere – Java Inventory & Order Management System

ShopSphere is a console-based inventory and order management application built using Java.

It allows users to manage products, maintain stock, place customer orders, and store product and order information in text files.

## Features

- Add and view products.
- Increase and decrease product stock.
- Low-stock alerts.
- Place orders containing multiple products.
- Automatically reduce stock after successful orders.
- Reject orders when stock is insufficient.
- View order history.
- Cancel pending orders and restore stock.
- Save and load products and orders using text files.
- Handle missing and corrupted file records.

## Technologies Used

- Java
- Object-Oriented Programming
- ArrayList and Collections
- Enums
- BufferedReader and BufferedWriter
- File Handling
- Exception Handling

## Project Structure

```text
ShopSphere/
├── Main.java
├── Product.java
├── Inventory.java
├── OrderItem.java
├── Order.java
├── OrderService.java
├── FileStorage.java
├── products.txt
└── orders.txt
```

## How to Run

1. Clone this repository.
2. Open the project folder in VS Code.
3. Open the terminal.
4. Compile the Java files:

```bash
javac *.java
```

5. Run the application:

```bash
java Main
```

## Learning Outcomes

Through this project, I practised object-oriented programming, composition, collections, enums, file handling, exception handling, and basic order management logic.

## Internship

Skill-Me-Intern – Java Development Internship

**Task 2: Orders and File Storage**
