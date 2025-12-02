import java.util.Scanner;

public class DivisionProgram {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Enter the first number (numerator): ");
            int numerator = scanner.nextInt();

            System.out.print("Enter the second number (denominator): ");
            int denominator = scanner.nextInt();

            // Perform division
            int result = numerator / denominator;
            System.out.println("Result of division: " + result);

        } catch (ArithmeticException e) {
            // Handle divide by zero error
            System.out.println("Error: Cannot divide by zero.");
        } catch (java.util.InputMismatchException e) {
            // Handle non-integer input
            System.out.println("Error: Invalid input. Please enter integers only.");
        } finally {
            scanner.close();
        }
    }
}