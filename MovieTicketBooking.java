
import java.util.Scanner;

public class MovieTicketBooking {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] movies = {
            "Avengers",
            "Interstellar",
            "Inception",
            "Jawan"
        };

        int[] availableSeats = {50, 40, 35, 45};

        double ticketPrice = 150;

        int choice;

        do {
            System.out.println("\n===== MOVIE TICKET BOOKING =====");

            System.out.println("1. View Movies");
            System.out.println("2. Book Tickets");
            System.out.println("3. Check Available Seats");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("\nAvailable Movies:");

                    for (int i = 0; i < movies.length; i++) {
                        System.out.println((i + 1) + ". " + movies[i]);
                    }
                    break;

                case 2:
                    System.out.println("\nSelect a Movie:");

                    for (int i = 0; i < movies.length; i++) {
                        System.out.println((i + 1) + ". " + movies[i]);
                    }

                    System.out.print("Enter movie number: ");
                    int movieChoice = sc.nextInt();

                    if (movieChoice < 1 || movieChoice > movies.length) {
                        System.out.println("Invalid movie selection!");
                        break;
                    }

                    int index = movieChoice - 1;

                    System.out.print("Enter number of tickets: ");
                    int tickets = sc.nextInt();

                    if (tickets <= 0) {
                        System.out.println("Enter a valid ticket quantity!");
                    } else if (tickets > availableSeats[index]) {
                        System.out.println("Not enough seats available!");
                    } else {

                        availableSeats[index] -= tickets;

                        double total = tickets * ticketPrice;

                        System.out.println("\n===== BOOKING CONFIRMED =====");
                        System.out.println("Movie: " + movies[index]);
                        System.out.println("Tickets: " + tickets);
                        System.out.println("Price per ticket: Rs. " + ticketPrice);
                        System.out.println("Total Amount: Rs. " + total);
                        System.out.println("Remaining Seats: " + availableSeats[index]);
                    }
                    break;

                case 3:
                    System.out.println("\nAvailable Seats:");

                    for (int i = 0; i < movies.length; i++) {
                        System.out.println(
                            movies[i] + " - " + availableSeats[i] + " seats"
                        );
                    }
                    break;

                case 4:
                    System.out.println("Thank you for booking with us!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 4);

        sc.close();
    }
}
