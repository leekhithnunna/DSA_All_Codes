import java.util.Scanner;

// Node class for circular doubly linked list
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

// Circular doubly linked list class
class CircularDoublyLinkedList {
    private Node head;
    private Node tail;
    private int size;

    // Constructor to initialize the circular doubly linked list
    public CircularDoublyLinkedList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    // Method to insert elements at the end of the circular doubly linked list
    public void insert(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = tail = newNode;
            head.prev = tail;
            tail.next = head;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            newNode.next = head;
            head.prev = newNode;
            tail = newNode;
        }
        size++;
    }

    // Method to display elements of the circular doubly linked list forwards
    public void displayForward() {
        if (head == null) {
            System.out.println("Circular doubly linked list is empty.");
        } else {
            Node current = head;
            System.out.print("Circular doubly linked list elements (forward): ");
            do {
                System.out.print(current.data + " ");
                current = current.next;
            } while (current != head);
            System.out.println();
        }
    }

    // Method to display elements of the circular doubly linked list backwards
    public void displayBackward() {
        if (head == null) {
            System.out.println("Circular doubly linked list is empty.");
        } else {
            Node current = tail;
            System.out.print("Circular doubly linked list elements (backward): ");
            do {
                System.out.print(current.data + " ");
                current = current.prev;
            } while (current != tail);
            System.out.println();
        }
    }

    // Method to get the size of the circular doubly linked list
    public int size() {
        return size;
    }
}

// Main class to demonstrate the circular doubly linked list
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CircularDoublyLinkedList list = new CircularDoublyLinkedList();

        // Input number of elements
        System.out.print("Enter the number of elements in Circular doubly linked list: ");
        int numElements = scanner.nextInt();

        // Input the elements
        System.out.println("Enter the numbers:");
        for (int i = 0; i < numElements; i++) {
            int element = scanner.nextInt();
            list.insert(element);
        }

        // Display the circular doubly linked list forwards and backwards
        list.displayForward();
        list.displayBackward();

        scanner.close();
    }
}
