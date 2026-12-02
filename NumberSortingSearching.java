
import java.util.Scanner;
import java.util.Arrays;

public class NumberSortingSearching {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Invalid array size!");
            sc.close();
            return;
        }

        int[] numbers = new int[n];

        // Input numbers
        System.out.println("Enter " + n + " numbers:");

        for (int i = 0; i < n; i++) {
            numbers[i] = sc.nextInt();
        }

        // Sort the array
        Arrays.sort(numbers);

        System.out.println("\n===== SORTED NUMBERS =====");

        for (int i = 0; i < n; i++) {
            System.out.print(numbers[i] + " ");
        }

        // Search for a number
        System.out.print("\n\nEnter number to search: ");
        int target = sc.nextInt();

        int position = -1;

        // Binary search
        int low = 0;
        int high = n - 1;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (numbers[mid] == target) {
                position = mid;
                break;
            }

            else if (numbers[mid] < target) {
                low = mid + 1;
            }

            else {
                high = mid - 1;
            }
        }

        if (position != -1) {
            System.out.println("Number found!");
            System.out.println("Position: " + (position + 1));
        } else {
            System.out.println("Number not found!");
        }

        sc.close();
    }
}
