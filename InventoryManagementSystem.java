import java.util.ArrayList;
import java.util.Scanner;

class Product {
    private int id;
    private String name;
    private String category;
    private double price;
    private int quantity;

    Product(int id, String name, String category, double price, int quantity) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
    }

    int getId() {
        return id;
    }

    String getName() {
        return name;
    }

    String getCategory() {
        return category;
    }

    double getPrice() {
        return price;
    }

    int getQuantity() {
        return quantity;
    }

    void sell(int q) {
        quantity -= q;
    }

    void restock(int q) {
        quantity += q;
    }

    void display() {
        System.out.printf("%-5d %-22s %-15s %-10.2f %-8d%n",
                id, name, category, price, quantity);
    }
}

class Inventory {
    private ArrayList<Product> products = new ArrayList<>();

    void addProduct(Product p) {
        if (findById(p.getId()) != null) {
            System.out.println("Product ID already exists. Product not added.");
            return;
        }
        products.add(p);
        System.out.println("Product added successfully.");
    }

    Product findById(int id) {
        for (Product p : products) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    void showAll() {
        if (products.isEmpty()) {
            System.out.println("No products in inventory.");
            return;
        }
        System.out.printf("%-5s %-22s %-15s %-10s %-8s%n",
                "ID", "Name", "Category", "Price", "Quantity");
        for (Product p : products) {
            p.display();
        }
    }

    void search(String key) {
        boolean found = false;
        for (Product p : products) {
            if (p.getName().toLowerCase().contains(key.toLowerCase())
                    || p.getCategory().toLowerCase().contains(key.toLowerCase())) {
                if (!found) {
                    System.out.printf("%-5s %-22s %-15s %-10s %-8s%n",
                            "ID", "Name", "Category", "Price", "Quantity");
                }
                p.display();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No matching product found.");
        }
    }

    void sellProduct(int id, int q) {
        Product p = findById(id);
        if (p == null) {
            System.out.println("Product not found.");
        } else if (q <= 0) {
            System.out.println("Invalid quantity.");
        } else if (p.getQuantity() < q) {
            System.out.println("Insufficient stock.");
        } else {
            System.out.printf("Sale successful. Amount: Rs. %.2f%n", (p.getPrice() * q));
            p.sell(q);
        }
    }

    void restockProduct(int id, int q) {
        Product p = findById(id);
        if (p == null) {
            System.out.println("Product not found.");
        } else if (q <= 0) {
            System.out.println("Invalid quantity.");
        } else {
            p.restock(q);
            System.out.println("Product restocked successfully.");
        }
    }

    void removeProduct(int id) {
        Product p = findById(id);
        if (p == null) {
            System.out.println("Product not found.");
        } else if (p.getQuantity() > 0) {
            System.out.println("Cannot remove. Stock is available.");
        } else {
            products.remove(p);
            System.out.println("Product removed successfully.");
        }
    }

    void totalValue() {
        double total = 0;
        for (Product p : products) {
            total += p.getPrice() * p.getQuantity();
        }
        System.out.printf("Total Inventory Value: Rs. %.2f%n", total);
    }
}

public class InventoryManagementSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Inventory inv = new Inventory();
        int choice;

        do {
            System.out.println("\n===== INVENTORY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Product");
            System.out.println("2. Display All Products");
            System.out.println("3. Search Product");
            System.out.println("4. Sell Product");
            System.out.println("5. Restock Product");
            System.out.println("6. Remove Product");
            System.out.println("7. Inventory Value");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Product ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Product Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Category: ");
                    String category = sc.nextLine();
                    System.out.print("Enter Price: ");
                    double price = sc.nextDouble();
                    System.out.print("Enter Quantity: ");
                    int qty = sc.nextInt();
                    inv.addProduct(new Product(id, name, category, price, qty));
                    break;

                case 2:
                    inv.showAll();
                    break;

                case 3:
                    System.out.print("Enter name or category to search: ");
                    inv.search(sc.nextLine());
                    break;

                case 4:
                    System.out.print("Enter Product ID: ");
                    int sellId = sc.nextInt();
                    System.out.print("Enter quantity to sell: ");
                    int sellQty = sc.nextInt();
                    inv.sellProduct(sellId, sellQty);
                    break;

                case 5:
                    System.out.print("Enter Product ID: ");
                    int restockId = sc.nextInt();
                    System.out.print("Enter quantity to add: ");
                    int addQty = sc.nextInt();
                    inv.restockProduct(restockId, addQty);
                    break;

                case 6:
                    System.out.print("Enter Product ID to remove: ");
                    inv.removeProduct(sc.nextInt());
                    break;

                case 7:
                    inv.totalValue();
                    break;

                case 8:
                    System.out.println("Thank you for using the Inventory Management System.");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 8);

        sc.close();
    }
                                     }
