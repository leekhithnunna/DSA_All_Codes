import java.util.Scanner;

// Node class for circular linked list
class Node {
    int data;
    Node next;

    public Node(int data) {
        this.data = data;
        this.next = null;
    }
}

// Circular linked list class
class CircularLinkedList {
    private Node head;
    private int size;

    // Constructor to initialize the circular linked list
    public CircularLinkedList() {
        this.head = null;
        this.size = 0;
    }

    // Method to insert elements into the circular linked list
    public void insert(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            head.next = head; // Point to itself for circular reference
        } else {
            Node current = head;
            while (current.next != head) {
                current = current.next;
            }
            current.next = newNode;
            newNode.next = head;
        }
        size++;
    }

    // Method to display elements of the circular linked list
    public void display() {
        if (head == null) {
            System.out.println("Circular linked list is empty.");
        } else {
            Node current = head;
            System.out.print("Circular linked list elements: ");
            do {
                System.out.print(current.data + " ");
                current = current.next;
            } while (current != head);
            System.out.println();
        }
    }

    // Method to get the size of the circular linked list
    public int size() {
        return size;
    }
}

// Main class to demonstrate the circular linked list
public class main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CircularLinkedList list = new CircularLinkedList();

        // Input number of elements
        System.out.print("Enter the number of elements in Circular linked list: ");
        int numElements = scanner.nextInt();

        // Input the elements
        System.out.println("Enter the numbers:");
        for (int i = 0; i < numElements; i++) {
            int element = scanner.nextInt();
            list.insert(element);
        }

        // Display the circular linked list
        list.display();

        scanner.close();
    }
}