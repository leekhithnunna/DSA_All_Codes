import java.util.Scanner;

public class RecursiveAlgorithmsMenu {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("Choose a recursive algorithm:");
            System.out.println("1. Factorial calculation");
            System.out.println("2. Fibonacci sequence generation");
            System.out.println("3. Binary search");
            System.out.println("4. Towers of Hanoi solution");
            System.out.println("5. Check for palindrome");
            System.out.println("6. Sum of digits of a number");
            System.out.println("7. Merge sort");
            System.out.println("8. Quick sort");
            System.out.println("9. Subset sum");
            System.out.println("10. N-th triangular number calculation");
            System.out.println("11. Pascal's triangle generation");
            System.out.println("Enter 0 to exit");

            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter a number to calculate its factorial: ");
                    int numFactorial = scanner.nextInt();
                    System.out.println("Factorial of " + numFactorial + " is: " + factorial(numFactorial));
                    break;
                case 2:
                    System.out.print("Enter the position to generate Fibonacci sequence: ");
                    int numFibonacci = scanner.nextInt();
                    System.out.println("Fibonacci number at position " + numFibonacci + " is: " + fibonacci(numFibonacci));
                    break;
                case 3:
                    // Binary search
                    break;
                case 4:
                    // Towers of Hanoi solution
                    break;
                case 5:
                    System.out.print("Enter a string to check if it's a palindrome: ");
                    scanner.nextLine(); // Consume newline
                    String strPalindrome = scanner.nextLine();
                    if (isPalindrome(strPalindrome))
                        System.out.println(strPalindrome + " is a palindrome.");
                    else
                        System.out.println(strPalindrome + " is not a palindrome.");
                    break;
                case 6:
                    System.out.print("Enter a number to find its sum of digits: ");
                    int numSumOfDigits = scanner.nextInt();
                    System.out.println("Sum of digits of " + numSumOfDigits + " is: " + sumOfDigits(numSumOfDigits));
                    break;
                case 7:
                    // Merge sort
                    break;
                case 8:
                    // Quick sort
                    break;
                case 9:
                    // Subset sum
                    break;
                case 10:
                    System.out.print("Enter a number to calculate its N-th triangular number: ");
                    int numTriangular = scanner.nextInt();
                    System.out.println("N-th triangular number of " + numTriangular + " is: " + triangularNumber(numTriangular));
                    break;
                case 11:
                    // Pascal's triangle generation
                    break;
                case 0:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 0);

        scanner.close();
    }

    // Factorial calculation
    public static int factorial(int n) {
        if (n == 0)
            return 1;
        return n * factorial(n - 1);
    }

    // Fibonacci sequence generation
    public static int fibonacci(int n) {
        if (n <= 1)
            return n;
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    // Check for palindrome
    public static boolean isPalindrome(String str) {
        if (str.length() <= 1)
            return true;
        if (str.charAt(0) != str.charAt(str.length() - 1))
            return false;
        return isPalindrome(str.substring(1, str.length() - 1));
    }

    // Sum of digits of a number
    public static int sumOfDigits(int n) {
        if (n < 10)
            return n;
        return n % 10 + sumOfDigits(n / 10);
    }

    // N-th triangular number calculation
    public static int triangularNumber(int n) {
        if (n == 1)
            return 1;
        return n + triangularNumber(n - 1);
    }
}
// 3, 4, 7, 8, 9, 11 will not work
