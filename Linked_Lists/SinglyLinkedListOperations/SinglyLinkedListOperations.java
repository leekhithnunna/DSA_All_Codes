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

    // Method to remove a node with given data from the linked list
    public void remove(int data) {
        Node current = head;
        Node prev = null;

        // Traverse the list to find the node with given data
        while (current != null && current.data != data) {
            prev = current;
            current = current.next;
        }

        // If node with given data is found, remove it
        if (current != null) {
            if (prev == null) { // Node to be removed is the head
                head = current.next;
            } else {
                prev.next = current.next;
            }
            size--;
            System.out.println("Node with data " + data + " removed.");
        } else {
            System.out.println("Node with data " + data + " not found.");
        }
    }

    // Method to insert a node in sorted order (ascending)
    public void insertSorted(int data) {
        Node newNode = new Node(data);
        if (head == null || head.data >= data) {
            newNode.next = head;
            head = newNode;
            size++;
            return;
        }
        Node current = head;
        while (current.next != null && current.next.data < data) {
            current = current.next;
        }
        newNode.next = current.next;
        current.next = newNode;
        size++;
    }

    // Method to sort the linked list in ascending order
    public void sort() {
        if (head == null || head.next == null) {
            return; // No need to sort if empty or only one node
        }

        Node current = head;
        Node index = null;
        int temp;

        while (current != null) {
            index = current.next;
            while (index != null) {
                if (current.data > index.data) {
                    temp = current.data;
                    current.data = index.data;
                    index.data = temp;
                }
                index = index.next;
            }
            current = current.next;
        }
    }
}

// Main class to demonstrate the singly linked list operations
public class SinglyLinkedListOperations {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SinglyLinkedList list = new SinglyLinkedList();

        // Input number of elements
        System.out.print("Enter the number of elements in the Linked list: ");
        int numElements = scanner.nextInt();

        // Input the elements
        System.out.println("Enter the elements:");
        for (int i = 0; i < numElements; i++) {
            int element = scanner.nextInt();
            list.insert(element);
        }

        // Menu for operations
        while (true) {
            System.out.println("\nSingly Linked List Operations:");
            System.out.println("1. Insert");
            System.out.println("2. Remove");
            System.out.println("3. Display");
            System.out.println("4. Sort");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter element to insert: ");
                    int insertElement = scanner.nextInt();
                    list.insert(insertElement);
                    break;
                case 2:
                    System.out.print("Enter element to remove: ");
                    int removeElement = scanner.nextInt();
                    list.remove(removeElement);
                    break;
                case 3:
                    list.display();
                    break;
                case 4:
                    list.sort();
                    System.out.println("Sorted linked list:");
                    list.display();
                    break;
                case 5:
                    System.out.println("Exiting program.");
                    scanner.close();
                    System.exit(0);
                default:
                    System.out.println("Invalid choice. Please enter a valid choice.");
            }
        }
    }
}
