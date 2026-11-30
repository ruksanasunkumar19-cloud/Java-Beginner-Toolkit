
import java.io.*;
import java.util.Scanner;

public class NotesManager {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String fileName = "my_notes.txt";

        int choice;

        do {
            System.out.println("\n===== NOTES MANAGER =====");
            System.out.println("1. Write a new note");
            System.out.println("2. View all notes");
            System.out.println("3. Add another note");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    // Write a new note (replaces old notes)
                    System.out.print("Enter your note: ");
                    String newNote = sc.nextLine();

                    try {
                        FileWriter writer = new FileWriter(fileName);
                        writer.write(newNote + "\n");
                        writer.close();

                        System.out.println("Note saved successfully!");

                    } catch (IOException e) {
                        System.out.println("Error saving note!");
                    }
                    break;

                case 2:
                    // View all saved notes
                    try {
                        File file = new File(fileName);

                        if (!file.exists() || file.length() == 0) {
                            System.out.println("No notes found.");
                        } else {
                            BufferedReader reader =
                                new BufferedReader(new FileReader(fileName));

                            String line;

                            System.out.println("\n===== YOUR NOTES =====");

                            while ((line = reader.readLine()) != null) {
                                System.out.println(line);
                            }

                            reader.close();
                        }

                    } catch (IOException e) {
                        System.out.println("Error reading notes!");
                    }
                    break;

                case 3:
                    // Add another note without deleting old notes
                    System.out.print("Enter your new note: ");
                    String anotherNote = sc.nextLine();

                    try {
                        FileWriter writer = new FileWriter(fileName, true);
                        writer.write(anotherNote + "\n");
                        writer.close();

                        System.out.println("New note added successfully!");

                    } catch (IOException e) {
                        System.out.println("Error adding note!");
                    }
                    break;

                case 4:
                    System.out.println("Thank you for using Notes Manager!");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }

        } while (choice != 4);

        sc.close();
    }
}
