
import java.util.Scanner;

public class TemperatureAnalyzer {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of days: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Invalid number of days!");
            sc.close();
            return;
        }

        double[] temperatures = new double[n];

        double sum = 0;
        double highest;
        double lowest;
        int hotDays = 0;

        // Get temperatures
        for (int i = 0; i < n; i++) {

            System.out.print("Enter temperature for day "
                             + (i + 1) + ": ");

            temperatures[i] = sc.nextDouble();

            sum += temperatures[i];

            if (temperatures[i] > 35) {
                hotDays++;
            }
        }

        // Initialize highest and lowest
        highest = temperatures[0];
        lowest = temperatures[0];

        // Find highest and lowest
        for (int i = 1; i < n; i++) {

            if (temperatures[i] > highest) {
                highest = temperatures[i];
            }

            if (temperatures[i] < lowest) {
                lowest = temperatures[i];
            }
        }

        double average = sum / n;

        // Display results
        System.out.println("\n===== TEMPERATURE REPORT =====");

        System.out.printf("Average Temperature: %.2f°C\n",
                          average);

        System.out.println("Highest Temperature: " + highest + "°C");
        System.out.println("Lowest Temperature: " + lowest + "°C");
        System.out.println("Hot Days: " + hotDays);

        sc.close();
    }
}

