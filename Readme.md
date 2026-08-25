# Inventory Management System (Java, Console-Based)

A simple console-based inventory management system built in Java as a learning project and portfolio piece. The program lets a user add, view, search, and update products stored in memory during runtime.

## Features

- **Add Product** — Enter an ID, name, price, and quantity to add a new product to the inventory.
- **View Products** — Display all products currently stored in the inventory.
- **Search Product** — Look up a product by either its ID or its Name.
- **Update Stock** — Find a product by ID and update its quantity.
- **Remove Product** — 🚧 *Planned, not yet implemented.*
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
- Based on the choice, it calls the corresponding method on an `Inventory` object (`addProduct()`, `viewProducts()`, `searchProducts()`, `updateStock()`).
- `Inventory.java` currently stores product data using **parallel arrays** (`ids[]`, `names[]`, `prices[]`, `quantities[]`) rather than an array of `Product` objects. This works but is a known limitation — see *Notes & Future Improvements* below.
- `Product.java` is a simple object with a constructor and a `toString()` override for clean display formatting, though it isn't fully wired into `Inventory` yet.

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

- Implement the **Remove Product** feature.
- Refactor `Inventory` to store an array of `Product` objects instead of four parallel arrays — this will simplify the code and reduce the risk of the arrays getting out of sync.
- Add input validation (e.g., handle non-numeric input, duplicate IDs, negative quantities).
- Add basic error handling to prevent crashes on invalid input.

## About This Project

This project was built as a hands-on exercise to practice core Java concepts: classes and objects, constructors, arrays, `Scanner` input, `switch` statements, and loops. It's part of an ongoing series of Java projects built while learning the language.