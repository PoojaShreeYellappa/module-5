import java.util.Scanner;

// Custom exception class
class InvalidEmailException extends Exception {
    public InvalidEmailException(String message) {
        super(message);
    }
}

// Main program to validate email
public class EmailValidator {

    // Method to validate email
    public static void validateEmail(String email) throws InvalidEmailException {
        if (!email.contains("@")) {
            throw new InvalidEmailException("Invalid email: '@' symbol is missing.");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your email: ");
        String email = scanner.nextLine();

        try {
            validateEmail(email);
            System.out.println("Email is valid: " + email);

        } catch (InvalidEmailException e) {
            System.out.println("Error: " + e.getMessage());

        } finally {
            scanner.close();
        }
    }
}
