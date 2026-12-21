import java.util.Scanner;

public class BinarySearch {

    // Method to perform Binary Search
    public static int binarySearch(int[] array, int key) {
        int left = 0;
        int right = array.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            // Check if the key is present at mid
            if (array[mid] == key) {
                return mid; // Return the index of the found element
            }

            // If the key is greater, ignore the left half
            if (array[mid] < key) {
                left = mid + 1;
            } else {
                // If the key is smaller, ignore the right half
                right = mid - 1;
            }
        }

        return -1; // Element not found
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Taking input for the number of elements
        System.out.print("Enter the number of elements in the array: ");
        int n = scanner.nextInt();

        int[] array = new int[n];

        // Taking input for the elements of the array
        System.out.println("Enter the elements of the array:");
        for (int i = 0; i < n; i++) {
            array[i] = scanner.nextInt();
        }

        // Taking input for the element to be searched
        System.out.print("Enter the element to search: ");
        int key = scanner.nextInt();

        // Performing Binary Search
        int result = binarySearch(array, key);

        // Printing the result of the search
        if (result == -1) {
            System.out.println("Element not found in the array.");
        } else {
            System.out.println("Element found at index: " + result);
        }
    }
}
