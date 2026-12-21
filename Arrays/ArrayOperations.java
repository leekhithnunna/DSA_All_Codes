import java.util.Scanner;

public class ArrayOperations {

    static final int MAX_SIZE = 100; // Maximum size of the array

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] array = new int[MAX_SIZE];
        int size = 0;

        // Taking input for the elements of the array
        System.out.print("Enter the number of elements to add to the array: ");
        int numElements = scanner.nextInt();

        if (numElements > MAX_SIZE) {
            System.out.println("Exceeds maximum array size. Setting number of elements to " + MAX_SIZE);
            numElements = MAX_SIZE;
        }

        System.out.println("Enter " + numElements + " elements:");

        for (int i = 0; i < numElements; i++) {
            array[i] = scanner.nextInt();
            size++;
        }

        while (true) {
            System.out.println("\nMenu:");
            System.out.println("1) Insert");
            System.out.println("2) Delete");
            System.out.println("3) Search");
            System.out.println("4) Display");
            System.out.println("5) Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    if (size < MAX_SIZE) {
                        System.out.print("Enter the element to insert: ");
                        int insertElement = scanner.nextInt();
                        array[size] = insertElement;
                        size++;
                        System.out.println("Element inserted successfully.");
                    } else {
                        System.out.println("Array is full. Cannot insert more elements.");
                    }
                    break;
                case 2:
                    if (size > 0) {
                        System.out.print("Enter the index of the element to delete (0 to " + (size - 1) + "): ");
                        int deleteIndex = scanner.nextInt();
                        if (deleteIndex >= 0 && deleteIndex < size) {
                            for (int i = deleteIndex; i < size - 1; i++) {
                                array[i] = array[i + 1];
                            }
                            size--;
                            System.out.println("Element deleted successfully.");
                        } else {
                            System.out.println("Invalid index. Deletion failed.");
                        }
                    } else {
                        System.out.println("Array is empty. Nothing to delete.");
                    }
                    break;
                case 3:
                    System.out.print("Enter the element to search: ");
                    int searchElement = scanner.nextInt();
                    boolean found = false;
                    for (int i = 0; i < size; i++) {
                        if (array[i] == searchElement) {
                            System.out.println("Element found at index " + i);
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println("Element not found in the array.");
                    }
                    break;
                case 4:
                    if (size > 0) {
                        System.out.print("Elements in the array: ");
                        for (int i = 0; i < size; i++) {
                            System.out.print(array[i] + " ");
                        }
                        System.out.println();
                    } else {
                        System.out.println("Array is empty.");
                    }
                    break;
                case 5:
                    System.out.println("Exiting program...");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice. Please enter a valid option.");
            }
        }
    }
}
