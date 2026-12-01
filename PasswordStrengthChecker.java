
import java.util.Scanner;

public class PasswordStrengthChecker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== PASSWORD STRENGTH CHECKER =====");

        System.out.print("Enter your password: ");
        String password = sc.nextLine();

        boolean hasUpper = false;
        boolean hasLower = false;
        boolean hasDigit = false;
        boolean hasSpecial = false;

        // Check each character
        for (int i = 0; i < password.length(); i++) {

            char ch = password.charAt(i);

            if (Character.isUpperCase(ch)) {
                hasUpper = true;
            }

            else if (Character.isLowerCase(ch)) {
                hasLower = true;
            }

            else if (Character.isDigit(ch)) {
                hasDigit = true;
            }

            else if (!Character.isWhitespace(ch)) {
                hasSpecial = true;
            }
        }

        int score = 0;

        if (password.length() >= 8) {
            score++;
        }

        if (hasUpper) {
            score++;
        }

        if (hasLower) {
            score++;
        }

        if (hasDigit) {
            score++;
        }

        if (hasSpecial) {
            score++;
        }

        // Display password strength
        System.out.println("\n===== RESULT =====");

        System.out.println("Length of password: "
                           + password.length());

        System.out.println("Uppercase letter: " + hasUpper);
        System.out.println("Lowercase letter: " + hasLower);
        System.out.println("Contains digit: " + hasDigit);
        System.out.println("Special character: " + hasSpecial);

        if (score <= 2) {
            System.out.println("Password Strength: WEAK");
        }

        else if (score <= 4) {
            System.out.println("Password Strength: MEDIUM");
        }

        else {
            System.out.println("Password Strength: STRONG");
        }

        sc.close();
    }
}
