
import java.util.Scanner;

public class FoodOrderingSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] foodItems = {
            "Pizza",
            "Burger",
            "Sandwich",
            "French Fries",
            "Pasta"
        };

        double[] prices = {250, 120, 100, 80, 180};

        int[] quantities = new int[5];

        int choice;

        do {

            System.out.println("\n===== FOOD ORDERING SYSTEM =====");
            System.out.println("1. View Food Menu");
            System.out.println("2. Add Food to Cart");
            System.out.println("3. View Cart");
            System.out.println("4. Generate Bill");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("\n===== FOOD MENU =====");

                    for (int i = 0; i < foodItems.length; i++) {
                        System.out.println(
                            (i + 1) + ". " + foodItems[i]
                            + " - Rs. " + prices[i]
                        );
                    }
                    break;

                case 2:
                    System.out.print("Enter food item number (1-5): ");
                    int item = sc.nextInt();

                    if (item < 1 || item > foodItems.length) {
                        System.out.println("Invalid food selection!");
                        break;
                    }

                    System.out.print("Enter quantity: ");
                    int quantity = sc.nextInt();

                    if (quantity <= 0) {
                        System.out.println("Invalid quantity!");
                    } else {
                        quantities[item - 1] += quantity;
                        System.out.println("Food added to cart!");
                    }
                    break;

                case 3:
                    System.out.println("\n===== YOUR CART =====");

                    boolean empty = true;

                    for (int i = 0; i < foodItems.length; i++) {

                        if (quantities[i] > 0) {
                            double amount = quantities[i] * prices[i];

                            System.out.println(
                                foodItems[i] + " x " + quantities[i]
                                + " = Rs. " + amount
                            );

                            empty = false;
                        }
                    }

                    if (empty) {
                        System.out.println("Your cart is empty!");
                    }
                    break;

                case 4:
                    double total = 0;

                    System.out.println("\n===== FINAL BILL =====");

                    for (int i = 0; i < foodItems.length; i++) {

                        if (quantities[i] > 0) {

                            double amount = quantities[i] * prices[i];

                            System.out.println(
                                foodItems[i] + " x " + quantities[i]
                                + " = Rs. " + amount
                            );

                            total += amount;
                        }
                    }

                    if (total == 0) {
                        System.out.println("No items in your cart!");
                    } else {
                        System.out.println("-----------------------");
                        System.out.println("Total Amount: Rs. " + total);
                        System.out.println("Thank you for ordering!");
                    }
                    break;

                case 5:
                    System.out.println("Thank you! Visit again.");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 5);

        sc.close();
    }
}
