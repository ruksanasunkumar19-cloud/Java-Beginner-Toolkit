
import java.util.ArrayList;
import java.util.Scanner;

public class SavingsTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<String> descriptions = new ArrayList<>();
        ArrayList<Double> amounts = new ArrayList<>();
        ArrayList<String> types = new ArrayList<>();

        double income = 0;
        double expenses = 0;

        int choice;

        do {

            System.out.println("\n===== PERSONAL SAVINGS TRACKER =====");
            System.out.println("1. Add Income");
            System.out.println("2. Add Expense");
            System.out.println("3. View Transactions");
            System.out.println("4. View Financial Summary");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter income source: ");
                    String incomeSource = sc.nextLine();

                    System.out.print("Enter income amount: ");
                    double incomeAmount = sc.nextDouble();

                    if (incomeAmount <= 0) {
                        System.out.println("Enter a valid amount!");
                    } else {
                        descriptions.add(incomeSource);
                        amounts.add(incomeAmount);
                        types.add("Income");

                        income += incomeAmount;

                        System.out.println("Income added successfully!");
                    }
                    break;

                case 2:
                    System.out.print("Enter expense description: ");
                    String expenseName = sc.nextLine();

                    System.out.print("Enter expense amount: ");
                    double expenseAmount = sc.nextDouble();

                    if (expenseAmount <= 0) {
                        System.out.println("Enter a valid amount!");
                    } else {
                        descriptions.add(expenseName);
                        amounts.add(expenseAmount);
                        types.add("Expense");

                        expenses += expenseAmount;

                        System.out.println("Expense added successfully!");
                    }
                    break;

                case 3:
                    System.out.println("\n===== TRANSACTION HISTORY =====");

                    if (descriptions.isEmpty()) {
                        System.out.println("No transactions found!");
                    } else {
                        for (int i = 0; i < descriptions.size(); i++) {
                            System.out.println(
                                (i + 1) + ". " + types.get(i)
                                + " - " + descriptions.get(i)
                                + " - Rs. " + amounts.get(i)
                            );
                        }
                    }
                    break;

                case 4:
                    double savings = income - expenses;

                    System.out.println("\n===== FINANCIAL SUMMARY =====");
                    System.out.println("Total Income: Rs. " + income);
                    System.out.println("Total Expenses: Rs. " + expenses);
                    System.out.println("Remaining Savings: Rs. " + savings);
                    break;

                case 5:
                    System.out.println("Thank you for using Savings Tracker!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 5);

        sc.close();
    }
}
