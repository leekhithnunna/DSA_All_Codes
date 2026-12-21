import java.util.Scanner;

// Node class for doubly linked list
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

// Doubly linked list class
class DoublyLinkedList {
    private Node head;
    private Node tail;
    private int size;

    // Constructor to initialize the doubly linked list
    public DoublyLinkedList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    // Method to insert elements at the end of the linked list
    public void insert(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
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

    // Method to display elements of the linked list in reverse order
    public void displayReverse() {
        if (tail == null) {
            System.out.println("Linked list is empty.");
        } else {
            Node current = tail;
            System.out.print("Linked list elements in reverse: ");
            while (current != null) {
                System.out.print(current.data + " ");
                current = current.prev;
            }
            System.out.println();
        }
    }

    // Method to get the size of the linked list
    public int size() {
        return size;
    }
}

// Main class to demonstrate the doubly linked list
public class douLinkedlist {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DoublyLinkedList list = new DoublyLinkedList();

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
        list.displayReverse();

        scanner.close();
    }
}
