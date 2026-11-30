
import java.util.Scanner;

public class QuizCompetition {

    // Display one question and check the answer
    static boolean askQuestion(
        Scanner sc,
        String question,
        String[] options,
        char correctAnswer
    ) {

        System.out.println("\n" + question);

        for (int i = 0; i < options.length; i++) {
            System.out.println(options[i]);
        }

        System.out.print("Enter your answer (A/B/C/D): ");
        String input = sc.nextLine().trim().toUpperCase();

        if (input.length() != 1 ||
            "ABCD".indexOf(input.charAt(0)) == -1) {
            System.out.println("Invalid answer!");
            return false;
        }

        char answer = input.charAt(0);

        if (answer == correctAnswer) {
            System.out.println("Correct answer!");
            return true;
        } else {
            System.out.println("Wrong answer!");
            System.out.println("Correct answer: " + correctAnswer);
            return false;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int score = 0;
        int totalQuestions = 5;

        String[] questions = {
            "1. Which language is used for Java development?",
            "2. Which keyword creates an object in Java?",
            "3. Which symbol is used for comments in Java?",
            "4. Which method is the starting point of Java?",
            "5. Which data type stores true or false?"
        };

        String[][] options = {
            {"A. HTML", "B. Java", "C. CSS", "D. SQL"},
            {"A. class", "B. static", "C. new", "D. void"},
            {"A. //", "B. ##", "C. **", "D. $$"},
            {"A. start()", "B. run()", "C. print()", "D. main()"},
            {"A. int", "B. char", "C. boolean", "D. double"}
        };

        char[] answers = {'B', 'C', 'A', 'D', 'C'};

        System.out.println("================================");
        System.out.println("     QUIZ COMPETITION SYSTEM");
        System.out.println("================================");

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.println("\nWelcome, " + name + "!");
        System.out.println("There are 5 questions.");
        System.out.println("Each correct answer gives 1 mark.");

        for (int i = 0; i < totalQuestions; i++) {

            boolean correct = askQuestion(
                sc,
                questions[i],
                options[i],
                answers[i]
            );

            if (correct) {
                score++;
            }
        }

        double percentage = (score * 100.0) / totalQuestions;

        System.out.println("\n================================");
        System.out.println("          FINAL RESULT");
        System.out.println("================================");

        System.out.println("Student Name: " + name);
        System.out.println("Total Questions: " + totalQuestions);
        System.out.println("Correct Answers: " + score);
        System.out.println("Wrong Answers: " + (totalQuestions - score));

        System.out.println("Final Score: " + score + "/" + totalQuestions);
        System.out.printf("Percentage: %.2f%%%n", percentage);

        if (percentage >= 80) {
            System.out.println("Performance: Excellent!");
        } else if (percentage >= 60) {
            System.out.println("Performance: Good!");
        } else if (percentage >= 40) {
            System.out.println("Performance: Average!");
        } else {
            System.out.println("Performance: Needs Improvement!");
        }

        System.out.println("================================");
        System.out.println("Thank you for participating!");

        sc.close();
    }
}
