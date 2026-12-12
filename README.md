# 📦 Inventory Management System (Java)

A console-based **Inventory Management System** built in Java using Object-Oriented Programming (OOP) concepts. This menu-driven application stores product records in memory and allows users to manage stock operations, process sales, and calculate total inventory valuation.

---

## ✨ Features

- **Add Product:** Register new products with a unique ID, name, category, price, and initial stock quantity (prevents duplicate product IDs).
- **Display All Products:** View all available inventory items in a clean, tabular format.
- **Search Product:** Perform case-insensitive keyword searches across product names and categories.
- **Sell Product:** Process sales by validating stock availability, reducing product quantity, and calculating the total bill amount.
- **Restock Product:** Increase stock quantities for existing products using their Product ID.
- **Remove Product:** Safely delete products from the inventory once their stock quantity reaches zero.
- **Inventory Valuation:** Automatically compute the total monetary value of all stock (`Price × Quantity`).

---

## 🛠️ Technologies & Java Concepts Used

- **Language:** Java (JDK 8 or above; JDK 11+ recommended)
- **IDE:** Eclipse IDE (compatible with VS Code, IntelliJ IDEA, NetBeans, or CLI)
- **Core Concepts:**
  - **Classes & Objects:** Modular design separated into `Product`, `Inventory`, and `InventoryManagementSystem`.
  - **Encapsulation:** Private fields with public/package getter methods and controlled state updates (`sell()`, `restock()`).
  - **Collections Framework:** Dynamic storage using `ArrayList<Product>`.
  - **Control Flow & I/O:** `Scanner` for user input, `do-while` loops, `switch-case` statements, and formatted console output (`System.out.printf`).

---

## 🏗️ Class Architecture

| Class | Data Members | Key Methods |
| :--- | :--- | :--- |
| **`Product`** | `id`, `name`, `category`, `price`, `quantity` | `sell()`, `restock()`, `display()`, getters |
| **`Inventory`** | `products` (`ArrayList<Product>`) | `addProduct()`, `findById()`, `showAll()`, `search()`, `sellProduct()`, `restockProduct()`, `removeProduct()`, `totalValue()` |
| **`InventoryManagementSystem`** | `Scanner`, `Inventory` | `main()` (Menu-driven CLI interface) |

---

## 🚀 Getting Started

### Prerequisites
- Java Development Kit (**JDK 8** or higher) installed on your system.

### Running via Command Line

1. **Clone the repository:**
   ```bash
   git clone [https://github.com/your-username/inventory-management-system-java.git](https://github.com/your-username/inventory-management-system-java.git)
   cd inventory-management-system-java
