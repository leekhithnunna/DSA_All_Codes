import java.util.Scanner;

public class StackImplementation {

    static final int MAX_SIZE = 100; // Maximum size of the stack
    int[] stack = new int[MAX_SIZE];
    int top = -1; // Initialize top of the stack

    // Method to push element onto the stack
    public void push(int element) {
        if (top < MAX_SIZE - 1) {
            stack[++top] = element;
            System.out.println("Element pushed onto stack: " + element);
        } else {
            System.out.println("Stack Overflow. Cannot push element onto stack.");
        }
    }

    // Method to pop element from the stack
    public void pop() {
        if (top >= 0) {
            int poppedElement = stack[top--];
            System.out.println("Popped element from stack: " + poppedElement);
        } else {
            System.out.println("Stack Underflow. Cannot pop element from empty stack.");
        }
    }

    // Method to display elements of the stack
    public void display() {
        if (top >= 0) {
            System.out.print("Elements in the stack: ");
            for (int i = 0; i <= top; i++) {
                System.out.print(stack[i] + " ");
            }
            System.out.println();
        } else {
            System.out.println("Stack is empty.");
        }
    }

    // Method to peek at the top element of the stack
    public void peek() {
        if (top >= 0) {
            System.out.println("Top element of stack: " + stack[top]);
        } else {
            System.out.println("Stack is empty. No top element to peek.");
        }
    }

    // Method to check if the stack is empty
    public boolean isEmpty() {
        return top == -1;
    }

    // Method to return the size of the stack
    public int size() {
        return top + 1;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StackImplementation stack = new StackImplementation();

        System.out.print("Enter the number of elements to add to the stack: ");
        int numElements = scanner.nextInt();

        if (numElements > MAX_SIZE) {
            System.out.println("Exceeds maximum stack size. Setting number of elements to " + MAX_SIZE);
            numElements = MAX_SIZE;
        }

        System.out.println("Enter " + numElements + " elements:");

        for (int i = 0; i < numElements; i++) {
            System.out.print("Element " + (i + 1) + ": ");
            int element = scanner.nextInt();
            stack.push(element);
        }

        while (true) {
            System.out.println("\nMenu:");
            System.out.println("1) Push");
            System.out.println("2) Pop");
            System.out.println("3) Display");
            System.out.println("4) Peek");
            System.out.println("5) Is Empty?");
            System.out.println("6) Size");
            System.out.println("7) Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter element to push onto stack: ");
                    int element = scanner.nextInt();
                    stack.push(element);
                    break;
                case 2:
                    stack.pop();
                    break;
                case 3:
                    stack.display();
                    break;
                case 4:
                    stack.peek();
                    break;
                case 5:
                    System.out.println("Stack is empty: " + stack.isEmpty());
                    break;
                case 6:
                    System.out.println("Size of stack: " + stack.size());
                    break;
                case 7:
                    System.out.println("Exiting program...");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice. Please enter a valid option.");
            }
        }
    }
}
