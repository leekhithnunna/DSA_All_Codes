import java.util.Scanner;

// Node class for doubly linked list used in stack
class Node {
    int data;
    Node prev;
    Node next;

    public Node(int data) {
        this.data = data;
        this.prev = null;
        this.next = null;
    }
}

// Stack implementation using doubly linked list
class StackDoublyLinkedList {
    private Node top; // Top of the stack
    private int size; // Size of the stack

    // Constructor to initialize the stack
    public StackDoublyLinkedList() {
        this.top = null;
        this.size = 0;
    }

    // Method to push element onto the stack
    public void push(int data) {
        Node newNode = new Node(data);
        if (top == null) {
            top = newNode;
        } else {
            newNode.next = top;
            top.prev = newNode;
            top = newNode;
        }
        size++;
        System.out.println("Element pushed onto stack: " + data);
    }

    // Method to pop element from the stack
    public void pop() {
        if (isEmpty()) {
            System.out.println("Stack Underflow. Cannot pop element from empty stack.");
            return;
        }
        int poppedElement = top.data;
        top = top.next;
        if (top != null) {
            top.prev = null;
        }
        size--;
        System.out.println("Popped element from stack: " + poppedElement);
    }

    // Method to display elements of the stack
    public void display() {
        if (isEmpty()) {
            System.out.println("Stack is empty.");
            return;
        }
        Node current = top;
        System.out.print("Elements in the stack: ");
        while (current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }
        System.out.println();
    }

    // Method to peek at the top element of the stack
    public void peek() {
        if (isEmpty()) {
            System.out.println("Stack is empty. No top element to peek.");
            return;
        }
        System.out.println("Top element of stack: " + top.data);
    }

    // Method to check if the stack is empty
    public boolean isEmpty() {
        return top == null;
    }

    // Method to return the size of the stack
    public int size() {
        return size;
    }
}

// Main class to demonstrate the stack operations using doubly linked list
public class StackDoublyLinkedListImplementation {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StackDoublyLinkedList stack = new StackDoublyLinkedList();

        // Input number of elements to add to the stack
        System.out.print("Enter the number of elements to add to the stack: ");
        int numElements = scanner.nextInt();

        // Input the elements
        System.out.println("Enter " + numElements + " elements:");
        for (int i = 0; i < numElements; i++) {
            int element = scanner.nextInt();
            stack.push(element);
        }

        // Menu for stack operations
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
                    scanner.close();
                    System.exit(0);
                default:
                    System.out.println("Invalid choice. Please enter a valid option.");
            }
        }
    }
}
