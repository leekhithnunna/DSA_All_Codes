import java.util.Scanner;

// Node class for doubly linked list used in circular queue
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

// Queue implementation using circular doubly linked list
class QueueCircularDoublyLinkedList {
    private Node front; // Front of the queue
    private Node rear; // Rear of the queue
    private int size; // Size of the queue

    // Constructor to initialize the queue
    public QueueCircularDoublyLinkedList() {
        this.front = null;
        this.rear = null;
        this.size = 0;
    }

    // Method to enqueue (add) element to the queue
    public void enqueue(int data) {
        Node newNode = new Node(data);
        if (isEmpty()) {
            front = newNode;
            rear = newNode;
            front.prev = rear;
            rear.next = front;
        } else {
            rear.next = newNode;
            newNode.prev = rear;
            rear = newNode;
            rear.next = front;
            front.prev = rear;
        }
        size++;
        System.out.println("Element enqueued: " + data);
    }

    // Method to dequeue (remove) element from the queue
    public void dequeue() {
        if (isEmpty()) {
            System.out.println("Queue Underflow. Cannot dequeue element from empty queue.");
            return;
        }
        int dequeuedElement = front.data;
        if (front == rear) {
            front = null;
            rear = null;
        } else {
            front = front.next;
            front.prev = rear;
            rear.next = front;
        }
        size--;
        System.out.println("Element dequeued: " + dequeuedElement);
    }

    // Method to display elements of the queue
    public void display() {
        if (isEmpty()) {
            System.out.println("Queue is empty.");
            return;
        }
        Node current = front;
        System.out.print("Elements in the queue: ");
        do {
            System.out.print(current.data + " ");
            current = current.next;
        } while (current != front);
        System.out.println();
    }

    // Method to peek at the front element of the queue
    public void peek() {
        if (isEmpty()) {
            System.out.println("Queue is empty. No front element to peek.");
            return;
        }
        System.out.println("Front element of queue: " + front.data);
    }

    // Method to check if the queue is empty
    public boolean isEmpty() {
        return front == null;
    }

    // Method to return the size of the queue
    public int size() {
        return size;
    }
}

// Main class to demonstrate the queue operations using circular doubly linked list
public class QueueCircularDoublyLinkedListImplementation {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        QueueCircularDoublyLinkedList queue = new QueueCircularDoublyLinkedList();

        // Input number of elements to add to the queue
        System.out.print("Enter the number of elements to add to the queue: ");
        int numElements = scanner.nextInt();

        // Input the elements
        System.out.println("Enter " + numElements + " elements:");
        for (int i = 0; i < numElements; i++) {
            int element = scanner.nextInt();
            queue.enqueue(element);
        }

        // Menu for queue operations
        while (true) {
            System.out.println("\nMenu:");
            System.out.println("1) Enqueue");
            System.out.println("2) Dequeue");
            System.out.println("3) Display");
            System.out.println("4) Peek");
            System.out.println("5) Is Empty?");
            System.out.println("6) Size");
            System.out.println("7) Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter element to enqueue: ");
                    int element = scanner.nextInt();
                    queue.enqueue(element);
                    break;
                case 2:
                    queue.dequeue();
                    break;
                case 3:
                    queue.display();
                    break;
                case 4:
                    queue.peek();
                    break;
                case 5:
                    System.out.println("Queue is empty: " + queue.isEmpty());
                    break;
                case 6:
                    System.out.println("Size of queue: " + queue.size());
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
