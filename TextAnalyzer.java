
import java.util.Scanner;

public class TextAnalyzer {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Get a sentence from the user
        System.out.println("===== TEXT ANALYZER =====");
        System.out.print("Enter a sentence: ");
        String text = sc.nextLine();

        // Initialize counters
        int characters = text.length();
        int words = 0;
        int vowels = 0;
        int consonants = 0;
        int digits = 0;
        int spaces = 0;

        boolean insideWord = false;

        // Check every character
        for (int i = 0; i < text.length(); i++) {

            char ch = text.charAt(i);

            // Count spaces
            if (ch == ' ') {
                spaces++;
                insideWord = false;
            }

            // Count words
            else {
                if (!insideWord) {
                    words++;
                    insideWord = true;
                }
            }

            // Count vowels and consonants
            if (Character.isLetter(ch)) {

                char lower = Character.toLowerCase(ch);

                if (lower == 'a' || lower == 'e' ||
                    lower == 'i' || lower == 'o' ||
                    lower == 'u') {

                    vowels++;
                } else {
                    consonants++;
                }
            }

            // Count digits
            if (Character.isDigit(ch)) {
                digits++;
            }
        }

        // Display results
        System.out.println("\n===== ANALYSIS RESULT =====");
        System.out.println("Total characters: " + characters);
        System.out.println("Total words: " + words);
        System.out.println("Vowels: " + vowels);
        System.out.println("Consonants: " + consonants);
        System.out.println("Digits: " + digits);
        System.out.println("Spaces: " + spaces);

        sc.close();
    }
}
