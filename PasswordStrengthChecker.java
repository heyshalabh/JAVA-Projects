import java.util.Scanner;

public class PasswordStrengthChecker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=================================");
        System.out.println("     PASSWORD STRENGTH CHECKER");
        System.out.println("=================================");

        System.out.print("Enter your password: ");
        String password = sc.nextLine();

        int score = 0;

        boolean hasUppercase = false;
        boolean hasLowercase = false;
        boolean hasNumber = false;
        boolean hasSpecial = false;

        // Check each character
        for (char ch : password.toCharArray()) {

            if (Character.isUpperCase(ch)) {
                hasUppercase = true;
            }
            else if (Character.isLowerCase(ch)) {
                hasLowercase = true;
            }
            else if (Character.isDigit(ch)) {
                hasNumber = true;
            }
            else {
                hasSpecial = true;
            }
        }

        // Check password length
        if (password.length() >= 8) {
            score++;
        }

        if (password.length() >= 12) {
            score++;
        }

        // Check character types
        if (hasUppercase) {
            score++;
        }

        if (hasLowercase) {
            score++;
        }

        if (hasNumber) {
            score++;
        }

        if (hasSpecial) {
            score++;
        }

        // Display analysis
        System.out.println("\n---------- Analysis ----------");

        System.out.println("Length: " + password.length());
        System.out.println("Uppercase: " + (hasUppercase ? "Yes" : "No"));
        System.out.println("Lowercase: " + (hasLowercase ? "Yes" : "No"));
        System.out.println("Number: " + (hasNumber ? "Yes" : "No"));
        System.out.println("Special Character: " + (hasSpecial ? "Yes" : "No"));

        // Display strength
        System.out.print("\nPassword Strength: ");

        if (score <= 2) {
            System.out.println("WEAK");
        }
        else if (score <= 4) {
            System.out.println("MEDIUM");
        }
        else {
            System.out.println("STRONG");
        }

        // Suggestions
        System.out.println("\nSuggestions:");

        if (password.length() < 8) {
            System.out.println("- Use at least 8 characters.");
        }

        if (!hasUppercase) {
            System.out.println("- Add an uppercase letter.");
        }

        if (!hasLowercase) {
            System.out.println("- Add a lowercase letter.");
        }

        if (!hasNumber) {
            System.out.println("- Add a number.");
        }

        if (!hasSpecial) {
            System.out.println("- Add a special character.");
        }

        sc.close();
    }
}