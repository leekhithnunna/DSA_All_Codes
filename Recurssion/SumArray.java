import java.util.Scanner;

public class SumArray {
    public static int sumArray(int[] arr, int n) {
        if (n <= 0)
            return 0;
        return arr[n - 1] + sumArray(arr, n - 1);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int size = scanner.nextInt();
        int[] arr = new int[size];
        System.out.println("Enter the elements of the array:");
        for (int i = 0; i < size; i++) {
            arr[i] = scanner.nextInt();
        }
        int result = sumArray(arr, size);
        System.out.println("Sum of array elements is " + result);
    }
}
