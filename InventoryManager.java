
import java.util.ArrayList;
import java.util.Scanner;

class Product {

    int productId;
    String productName;
    int quantity;
    double price;

    Product(int id, String name, int quantity, double price) {
        this.productId = id;
        this.productName = name;
        this.quantity = quantity;
        this.price = price;
    }

    void displayProduct() {
        System.out.println("\nProduct ID: " + productId);
        System.out.println("Product Name: " + productName);
        System.out.println("Quantity: " + quantity);
        System.out.println("Price: Rs. " + price);
        System.out.println("Total Value: Rs. " + (quantity * price));
    }
}

public class InventoryManager {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Product> products = new ArrayList<>();

        int choice;

        do {
            System.out.println("\n===== INVENTORY MANAGEMENT =====");
            System.out.println("1. Add Product");
            System.out.println("2. View Products");
            System.out.println("3. Search Product");
            System.out.println("4. Update Stock");
            System.out.println("5. Delete Product");
            System.out.println("6. Calculate Total Inventory Value");
            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter product ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    boolean exists = false;

                    for (Product p : products) {
                        if (p.productId == id) {
                            exists = true;
                            break;
                        }
                    }

                    if (id <= 0 || exists) {
                        System.out.println("Invalid or duplicate product ID!");
                        break;
                    }

                    System.out.print("Enter product name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter quantity: ");
                    int quantity = sc.nextInt();

                    System.out.print("Enter price: ");
                    double price = sc.nextDouble();

                    if (quantity < 0 || price < 0) {
                        System.out.println("Invalid quantity or price!");
                        break;
                    }

                    products.add(new Product(id, name, quantity, price));
                    System.out.println("Product added successfully!");
                    break;

                case 2:
                    if (products.isEmpty()) {
                        System.out.println("No products available!");
                    } else {
                        for (Product p : products) {
                            p.displayProduct();
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter product ID to search: ");
                    int searchId = sc.nextInt();

                    boolean found = false;

                    for (Product p : products) {
                        if (p.productId == searchId) {
                            p.displayProduct();
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Product not found!");
                    }
                    break;

                case 4:
                    System.out.print("Enter product ID: ");
                    int updateId = sc.nextInt();

                    boolean updated = false;

                    for (Product p : products) {
                        if (p.productId == updateId) {

                            System.out.print("Enter new quantity: ");
                            int newQuantity = sc.nextInt();

                            if (newQuantity >= 0) {
                                p.quantity = newQuantity;
                                System.out.println("Stock updated successfully!");
                            } else {
                                System.out.println("Invalid quantity!");
                            }

                            updated = true;
                            break;
                        }
                    }

                    if (!updated) {
                        System.out.println("Product not found!");
                    }
                    break;

                case 5:
                    System.out.print("Enter product ID to delete: ");
                    int deleteId = sc.nextInt();

                    boolean deleted = false;

                    for (int i = 0; i < products.size(); i++) {
                        if (products.get(i).productId == deleteId) {
                            products.remove(i);
                            deleted = true;
                            System.out.println("Product deleted successfully!");
                            break;
                        }
                    }

                    if (!deleted) {
                        System.out.println("Product not found!");
                    }
                    break;

                case 6:
                    double totalValue = 0;

                    for (Product p : products) {
                        totalValue += p.quantity * p.price;
                    }

                    System.out.println("Total Inventory Value: Rs. " + totalValue);
                    break;

                case 7:
                    System.out.println("Thank you for using Inventory Manager!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 7);

        sc.close();
    }
}
