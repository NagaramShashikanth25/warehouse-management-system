# Warehouse Management System (Java OOP)

## Project description
This is a simple console-based Warehouse Management System made using Java.
It helps a user add, view, search, update and delete products, manage stock,
check low-stock products and calculate the total value of the inventory.

## Files
- `Main.java` - contains the menu, user input and warehouse operations.
- `Product.java` - contains the Product parent class and two child classes:
  `ElectronicProduct` and `GeneralProduct`.

## Requirements
- Java JDK installed
- Any code editor or terminal (VS Code is fine)

## How to run
1. Keep `Main.java` and `Product.java` in the same folder.
2. Open a terminal in that folder.
3. Compile both files:

   ```bash
   javac Main.java Product.java
   ```

4. Run the program:

   ```bash
   java Main
   ```

## Menu options
1. Add Product
2. View All Products
3. Search Product
4. Update Product
5. Delete Product
6. Add or Remove Stock
7. View Low Stock Products
8. Total Inventory Value
9. Exit

## OOP concepts used
- **Encapsulation:** Product details are private and accessed using getters and setters.
- **Abstraction:** `Product` is an abstract class with an abstract `getCategory()` method.
- **Inheritance:** `ElectronicProduct` and `GeneralProduct` extend `Product`.
- **Polymorphism:** Both child classes provide their own version of `getCategory()`.

## Other Java concepts
- `ArrayList` stores the products while the program is running.
- `Scanner` takes input from the user.
- `try-catch` handles invalid number input.
- Loops and a `switch` statement create the menu-driven program.

## Note
Products are stored in an ArrayList, so the data is available only while the
program is running. Closing the program clears the product list. This version
does not use a database or save products to a file.
