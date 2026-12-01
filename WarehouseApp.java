import java.io.*;
import java.util.*;

// Parent class
class Product {
    private int id;
    private String name;
    private int quantity;
    private double price;

    Product(int id, String name, int quantity, double price) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
        this.price = price;
    }

    int getId() { return id; }
    String getName() { return name; }
    int getQuantity() { return quantity; }
    double getPrice() { return price; }

    void addStock(int amount) {
        quantity = quantity + amount;
    }

    void removeStock(int amount) throws Exception {
        if (amount > quantity) {
            throw new Exception("Not enough stock! Available: " + quantity);
        }
        quantity = quantity - amount;
    }

    String getType() { return "Product"; }

    String getExtra() { return ""; }

    void display() {
        System.out.println(id + " | " + name + " | " + getType() + " | Qty: " + quantity
                + " | Price: " + price + " | " + getExtra());
    }
}

// Child class 1
class ElectronicProduct extends Product {
    private int warranty;

    ElectronicProduct(int id, String name, int quantity, double price, int warranty) {
        super(id, name, quantity, price);
        this.warranty = warranty;
    }

    String getType() { return "Electronics"; }

    String getExtra() { return String.valueOf(warranty); }

    void display() {
        System.out.println(getId() + " | " + getName() + " | Electronics | Qty: " + getQuantity()
                + " | Price: " + getPrice() + " | Warranty: " + warranty + " months");
    }
}

// Child class 2
class GroceryProduct extends Product {
    private String expiry;

    GroceryProduct(int id, String name, int quantity, double price, String expiry) {
        super(id, name, quantity, price);
        this.expiry = expiry;
    }

    String getType() { return "Grocery"; }

    String getExtra() { return expiry; }

    void display() {
        System.out.println(getId() + " | " + getName() + " | Grocery | Qty: " + getQuantity()
                + " | Price: " + getPrice() + " | Expiry: " + expiry);
    }
}

// Class that manages the products
class Warehouse {
    private ArrayList<Product> products = new ArrayList<Product>();
    private int nextId = 101;

    // Read products from the text file
    void loadFromFile(String fileName) {
        try {
            BufferedReader br = new BufferedReader(new FileReader(fileName));
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split(",");
                int id = Integer.parseInt(p[1]);
                String name = p[2];
                int qty = Integer.parseInt(p[3]);
                double price = Double.parseDouble(p[4]);

                if (p[0].equals("Electronics")) {
                    products.add(new ElectronicProduct(id, name, qty, price, Integer.parseInt(p[5])));
                } else {
                    products.add(new GroceryProduct(id, name, qty, price, p[5]));
                }
                if (id >= nextId) {
                    nextId = id + 1;
                }
            }
            br.close();
            System.out.println(products.size() + " products loaded from file.");
        } catch (IOException e) {
            System.out.println("File not found. Starting with empty warehouse.");
        }
    }

    // Write products back to the text file
    void saveToFile(String fileName) {
        try {
            PrintWriter pw = new PrintWriter(new FileWriter(fileName));
            for (Product p : products) {
                pw.println(p.getType() + "," + p.getId() + "," + p.getName() + ","
                        + p.getQuantity() + "," + p.getPrice() + "," + p.getExtra());
            }
            pw.close();
            System.out.println("Data saved to file.");
        } catch (IOException e) {
            System.out.println("Error saving file.");
        }
    }

    void addElectronic(String name, int qty, double price, int warranty) {
        products.add(new ElectronicProduct(nextId, name, qty, price, warranty));
        System.out.println("Product added with ID " + nextId);
        nextId++;
    }

    void addGrocery(String name, int qty, double price, String expiry) {
        products.add(new GroceryProduct(nextId, name, qty, price, expiry));
        System.out.println("Product added with ID " + nextId);
        nextId++;
    }

    Product findProduct(int id) {
        for (Product p : products) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    void viewAll() {
        if (products.isEmpty()) {
            System.out.println("No products in warehouse.");
            return;
        }
        for (Product p : products) {
            p.display();
        }
    }

    void deleteProduct(int id) {
        Product p = findProduct(id);
        if (p == null) {
            System.out.println("Product not found.");
        } else {
            products.remove(p);
            System.out.println("Product deleted.");
        }
    }

    void lowStock() {
        boolean found = false;
        for (Product p : products) {
            if (p.getQuantity() < 10) {
                p.display();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No low stock products.");
        }
    }
}

// Main class
public class WarehouseApp {
    static Scanner sc = new Scanner(System.in);

    static int readInt(String msg) {
        while (true) {
            try {
                System.out.print(msg);
                return Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    static double readDouble(String msg) {
        while (true) {
            try {
                System.out.print(msg);
                return Double.parseDouble(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    static void addProductMenu(Warehouse w) {
        System.out.println("1. Electronics");
        System.out.println("2. Grocery");
        int type = readInt("Choose type: ");
        if (type != 1 && type != 2) {
            System.out.println("Invalid type.");
            return;
        }
        System.out.print("Enter name: ");
        String name = sc.nextLine();
        int qty = readInt("Enter quantity: ");
        double price = readDouble("Enter price: ");

        if (type == 1) {
            int warranty = readInt("Enter warranty (months): ");
            w.addElectronic(name, qty, price, warranty);
        } else {
            System.out.print("Enter expiry date: ");
            String expiry = sc.nextLine();
            w.addGrocery(name, qty, price, expiry);
        }
    }

    public static void main(String[] args) {
        Warehouse warehouse = new Warehouse();
        warehouse.loadFromFile("products.txt");
        int choice;

        do {
            System.out.println("\n===== WAREHOUSE MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Product");
            System.out.println("2. View All Products");
            System.out.println("3. Search Product");
            System.out.println("4. Add Stock");
            System.out.println("5. Remove Stock");
            System.out.println("6. Delete Product");
            System.out.println("7. Low Stock Products");
            System.out.println("0. Exit");
            choice = readInt("Enter choice: ");

            if (choice == 1) {
                addProductMenu(warehouse);
            } else if (choice == 2) {
                warehouse.viewAll();
            } else if (choice == 3) {
                Product p = warehouse.findProduct(readInt("Enter product ID: "));
                if (p == null) {
                    System.out.println("Product not found.");
                } else {
                    p.display();
                }
            } else if (choice == 4) {
                Product p = warehouse.findProduct(readInt("Enter product ID: "));
                if (p == null) {
                    System.out.println("Product not found.");
                } else {
                    p.addStock(readInt("Enter quantity to add: "));
                    System.out.println("Stock updated. New quantity: " + p.getQuantity());
                }
            } else if (choice == 5) {
                Product p = warehouse.findProduct(readInt("Enter product ID: "));
                if (p == null) {
                    System.out.println("Product not found.");
                } else {
                    try {
                        p.removeStock(readInt("Enter quantity to remove: "));
                        System.out.println("Stock updated. New quantity: " + p.getQuantity());
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                }
            } else if (choice == 6) {
                warehouse.deleteProduct(readInt("Enter product ID: "));
            } else if (choice == 7) {
                warehouse.lowStock();
            } else if (choice == 0) {
                warehouse.saveToFile("products.txt");
                System.out.println("Goodbye!");
            } else {
                System.out.println("Invalid choice.");
            }
        } while (choice != 0);
    }
}
