
import java.util.Scanner;

public class ElectricityBillCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== ELECTRICITY BILL CALCULATOR =====");

        System.out.print("Enter customer name: ");
        String name = sc.nextLine();

        System.out.print("Enter customer ID: ");
        int customerId = sc.nextInt();

        System.out.print("Enter electricity units consumed: ");
        int units = sc.nextInt();

        if (customerId <= 0 || units < 0) {
            System.out.println("Invalid customer ID or units!");
            sc.close();
            return;
        }

        double bill = 0;

        if (units <= 100) {
            bill = units * 2;
        }
        else if (units <= 200) {
            bill = (100 * 2) + ((units - 100) * 3);
        }
        else if (units <= 300) {
            bill = (100 * 2) + (100 * 3)
                    + ((units - 200) * 5);
        }
        else {
            bill = (100 * 2) + (100 * 3) + (100 * 5)
                    + ((units - 300) * 7);
        }

        System.out.println("\n===== ELECTRICITY BILL =====");

        System.out.println("Customer Name: " + name);
        System.out.println("Customer ID: " + customerId);
        System.out.println("Units Consumed: " + units);

        System.out.printf("Total Bill: Rs. %.2f%n", bill);

        System.out.println("============================");

        sc.close();
    }
}
