# Inventory Management System (Java, Console-Based)

A simple console-based inventory management system built in Java as a learning project and portfolio piece. The program lets a user add, view, search, and update products stored in memory during runtime.

## Features

- **Add Product** — Enter an ID, name, price, and quantity to add a new product to the inventory.
- **View Products** — Display all products currently stored in the inventory.
- **Search Product** — Look up a product by either its ID or its Name.
- **Update Stock** — Find a product by ID and update its quantity.
- **Remove Product** — Search by ID or Name and remove the matching product from the inventory.
- **Exit** — Cleanly exits the program.

## Project Structure

```
src/
├── Main.java                  # Entry point; handles the menu loop and user choice routing
└── Objects/
    ├── Inventory.java         # Stores product data and handles core inventory operations
    └── Product.java           # Represents a single product (id, name, price, quantity)
```

## How It Works

- `Main.java` displays a menu in a loop and reads the user's numeric choice with `Scanner`.
- Based on the choice, it calls the corresponding method on an `Inventory` object (`addProduct()`, `viewProducts()`, `searchProducts()`, `updateStock()`, `removeProduct()`).
- `Inventory.java` stores products in a single `Product[]` array, along with a `numberOfProducts` counter to track how many slots are filled. Adding a product creates a new `Product` object and inserts it at the next open index.
- Searching and updating loop through the array and compare each product's ID (via `getId()`) or name (via `getName()`) against the user's input.
- Removing a product finds the matching index, then shifts every subsequent product one position to the left to close the gap, sets the now-unused last slot to `null`, and decrements `numberOfProducts`.
- `Product.java` encapsulates its fields as `private` and exposes them through getters (and a `setQuantity()` setter for stock updates), with a `toString()` override for clean display formatting.

## Requirements

- Java JDK 17 or later (uses `switch` arrow syntax)
- Any Java IDE (IntelliJ IDEA recommended) or the command line

## How to Run

**Using an IDE:**
1. Open the project folder in your IDE.
2. Run `Main.java`.

**Using the command line:**
```bash
cd src
javac Main.java Objects/Product.java Objects/Inventory.java
java Main
```

## Notes & Future Improvements

This project is a work in progress as I continue learning Java. Planned improvements include:

- Add input validation (e.g., handle non-numeric input, duplicate IDs, negative quantities).
- Add basic error handling to prevent crashes on invalid input (e.g., `InputMismatchException` from `Scanner`).
- Replace the fixed-size `Product[100]` array with a dynamic structure (`ArrayList`) once collections are covered, removing the 100-product limit.
- Consider adding a "Search by partial name" option instead of requiring an exact match.

## About This Project

This project was built as a hands-on exercise to practice core Java concepts: classes and objects, constructors, encapsulation (private fields with getters/setters), arrays and array manipulation (including shifting elements to remove an item), `Scanner` input, `switch` statements, and loops. It's part of an ongoing series of Java projects built while learning the language.