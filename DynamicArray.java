import java.util.Scanner;

public class DynamicArray {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            // Read array size from user
            System.out.print("Enter the size of the array: ");
            int size = scanner.nextInt();

            // Dynamically allocate the array
            int[] arr = new int[size];
            System.out.println("Array of size " + size + " created successfully.");

            // Optional: read elements of the array
            for (int i = 0; i < size; i++) {
                System.out.print("Enter element " + i + ": ");
                arr[i] = scanner.nextInt();
            }

            // Display array elements
            System.out.println("Array elements:");
            for (int i = 0; i < size; i++) {
                System.out.print(arr[i] + " ");
            }
            System.out.println();

        } catch (NegativeArraySizeException e) {
            System.out.println("Error: Array size cannot be negative.");
        } catch (Exception e) {
            System.out.println("Invalid input. Please enter integers only.");
        } finally {
            scanner.close();
        }
    }
}
