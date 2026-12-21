import java.util.Scanner;

// Node class for singly linked list
class Node {
    int data;
    Node next;

    public Node(int data) {
        this.data = data;
        this.next = null;
    }
}

// Singly linked list class
class SinglyLinkedList {
    private Node head;
    private int size;

    // Constructor to initialize the singly linked list
    public SinglyLinkedList() {
        this.head = null;
        this.size = 0;
    }

    // Method to insert elements into the linked list
    public void insert(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
        } else {
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
        size++;
    }

    // Method to display elements of the linked list
    public void display() {
        if (head == null) {
            System.out.println("Linked list is empty.");
        } else {
            Node current = head;
            System.out.print("Linked list elements: ");
            while (current != null) {
                System.out.print(current.data + " ");
                current = current.next;
            }
            System.out.println();
        }
    }

    // Method to get the size of the linked list
    public int size() {
        return size;
    }
}

// Main class to demonstrate the singly linked list
public class SinLinkedlist {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SinglyLinkedList list = new SinglyLinkedList();

        // Input number of elements
        System.out.print("Enter the number of elements in Linked list: ");
        int numElements = scanner.nextInt();

        // Input the elements
        System.out.println("Enter the numbers:");
        for (int i = 0; i < numElements; i++) {
            int element = scanner.nextInt();
            list.insert(element);
        }

        // Display the linked list
        list.display();

        scanner.close();
    }
}
