# Inventory Management System

A console-based inventory and billing application written in Core Java. This project manages store products, handles customer billing, and stores inventory records in a local text file so data persists across sessions.

## Features
- Add new products with ID, name, price, and stock quantity
- View all available products and current stock levels
- Process customer sales with stock validation and automatic bill calculation
- Save and load inventory records automatically using file handling (`inventory.txt`)

## Tech Stack
- Java (Core Java, OOP, Collections, File I/O)
- Git & GitHub
- Eclipse IDE

## Project Files
- `Product.java` - Model class representing product attributes and getters/setters
- `InventoryManager.java` - Contains business logic for adding, viewing, selling, and file operations
- `Main.java` - Console menu interface using `Scanner`

## How to Run
1. Clone this repository:
   git clone https://github.com/mgmamatha06/Inventory-Management-System.git
2. Import the project into Eclipse (or compile via `javac src/*.java`).
3. Run `Main.java` and follow the menu options in the console.
