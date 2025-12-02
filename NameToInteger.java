import java.util.Scanner;

public class NameToInteger {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = scanner.nextLine();

        try {
            // Extract first three characters
            String firstThree = name.substring(0, 3);

            // Try to convert to integer
            int number = Integer.parseInt(firstThree);
            System.out.println("Converted number: " + number);

        } catch (StringIndexOutOfBoundsException e) {
            System.out.println("Error: Name must have at least 3 characters.");

        } catch (NumberFormatException e) {
            System.out.println("Error: First three characters are not a valid number.");

        } finally {
            scanner.close();
        }
    }
}
