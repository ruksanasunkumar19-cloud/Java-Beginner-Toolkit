
import java.util.Scanner;

public class AttendanceTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();

        if (n <= 0) {
            System.out.println("Invalid number of students!");
            sc.close();
            return;
        }

        String[] names = new String[n];
        String[] status = new String[n];

        int present = 0;
        int absent = 0;

        // Get student details
        for (int i = 0; i < n; i++) {

            System.out.print("Enter student name: ");
            names[i] = sc.nextLine();

            System.out.print("Is " + names[i] + " present? (yes/no): ");
            String answer = sc.nextLine();

            if (answer.equalsIgnoreCase("yes")) {
                status[i] = "Present";
                present++;
            } else {
                status[i] = "Absent";
                absent++;
            }
        }

        // Display report
        System.out.println("\n===== ATTENDANCE REPORT =====");

        for (int i = 0; i < n; i++) {
            System.out.println(names[i] + " : " + status[i]);
        }

        double percentage = (present * 100.0) / n;

        System.out.println("\nTotal Students: " + n);
        System.out.println("Present: " + present);
        System.out.println("Absent: " + absent);
        System.out.printf("Attendance Percentage: %.2f%%\n",
                          percentage);

        sc.close();
    }
}
