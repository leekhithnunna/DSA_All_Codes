import java.util.Scanner;

// Node class for circular doubly linked list used in stack
class Node {
    int data;
    Node next;
    Node prev;

    public Node(int data) {
        this.data = data;
        this.next = null;
        this.prev = null;
    }
}

// Circular Doubly Linked List Stack implementation
class CircularDoublyStackLinkedList {
    private Node top; // Top of the stack
    private int size; // Size of the stack

    // Constructor to initialize the circular doubly linked list stack
    public CircularDoublyStackLinkedList() {
        this.top = null;
        this.size = 0;
    }

    // Method to push element onto the stack
    public void push(int data) {
        Node newNode = new Node(data);
        if (isEmpty()) {
            newNode.next = newNode;
            newNode.prev = newNode;
        } else {
            newNode.next = top;
            newNode.prev = top.prev;
            top.prev.next = newNode;
            top.prev = newNode;
        }
        top = newNode;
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
        if (size == 1) {
            top = null;
        } else {
            top.prev.next = top.next;
            top.next.prev = top.prev;
            top = top.next;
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
        do {
            System.out.print(current.data + " ");
            current = current.next;
        } while (current != top);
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

// Main class to demonstrate the circular doubly linked list stack operations
public class CircularDoublyStackLinkedListImplementation {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CircularDoublyStackLinkedList stack = new CircularDoublyStackLinkedList();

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
