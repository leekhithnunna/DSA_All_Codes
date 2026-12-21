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
            System.out.println("Doubly linked list is empty.");
        } else {
            Node current = head;
            System.out.print("Doubly linked list elements: ");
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
        while (current != null && current.data != data) {
            current = current.next;
        }

        if (current == null) {
            System.out.println("Node with data " + data + " not found.");
            return;
        }

        if (current == head) {
            head = current.next;
        }

        if (current == tail) {
            tail = current.prev;
        }

        if (current.prev != null) {
            current.prev.next = current.next;
        }

        if (current.next != null) {
            current.next.prev = current.prev;
        }

        size--;
        System.out.println("Node with data " + data + " removed.");
    }

    // Method to insert a node in sorted order (ascending)
    public void insertSorted(int data) {
        Node newNode = new Node(data);
        if (head == null || head.data >= data) {
            newNode.next = head;
            if (head != null) {
                head.prev = newNode;
            }
            head = newNode;
            if (tail == null) {
                tail = newNode;
            }
            size++;
            return;
        }

        Node current = head;
        while (current.next != null && current.next.data < data) {
            current = current.next;
        }

        newNode.next = current.next;
        if (current.next != null) {
            current.next.prev = newNode;
        }
        current.next = newNode;
        newNode.prev = current;

        if (current == tail) {
            tail = newNode;
        }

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

// Main class to demonstrate the doubly linked list operations
public class DoublyLinkedListOperations {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DoublyLinkedList list = new DoublyLinkedList();

        // Input number of elements
        System.out.print("Enter the number of elements in the Doubly linked list: ");
        int numElements = scanner.nextInt();

        // Input the elements
        System.out.println("Enter the elements:");
        for (int i = 0; i < numElements; i++) {
            int element = scanner.nextInt();
            list.insert(element);
        }

        // Menu for operations
        while (true) {
            System.out.println("\nDoubly Linked List Operations:");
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
                    System.out.println("Sorted doubly linked list:");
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
