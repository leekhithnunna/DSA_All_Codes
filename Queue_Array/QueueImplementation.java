import java.util.Scanner;

public class QueueImplementation {

    static final int MAX_SIZE = 100; // Maximum size of the queue
    int[] queue = new int[MAX_SIZE];
    int front = 0; // Front of the queue
    int rear = -1; // Rear of the queue
    int size = 0; // Current size of the queue

    // Method to enqueue (add) element to the queue
    public void enqueue(int element) {
        if (size < MAX_SIZE) {
            queue[++rear] = element;
            size++;
            System.out.println("Element enqueued: " + element);
        } else {
            System.out.println("Queue Overflow. Cannot enqueue element.");
        }
    }

    // Method to dequeue (remove) element from the queue
    public void dequeue() {
        if (size > 0) {
            int dequeuedElement = queue[front++];
            size--;
            System.out.println("Element dequeued: " + dequeuedElement);
        } else {
            System.out.println("Queue Underflow. Cannot dequeue element from empty queue.");
        }
    }

    // Method to display elements of the queue
    public void display() {
        if (size > 0) {
            System.out.print("Elements in the queue: ");
            for (int i = front; i <= rear; i++) {
                System.out.print(queue[i] + " ");
            }
            System.out.println();
        } else {
            System.out.println("Queue is empty.");
        }
    }

    // Method to peek at the front element of the queue
    public void peek() {
        if (size > 0) {
            System.out.println("Front element of queue: " + queue[front]);
        } else {
            System.out.println("Queue is empty. No front element to peek.");
        }
    }

    // Method to check if the queue is empty
    public boolean isEmpty() {
        return size == 0;
    }

    // Method to return the size of the queue
    public int size() {
        return size;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        QueueImplementation queue = new QueueImplementation();

        System.out.print("Enter the number of elements to add to the queue: ");
        int numElements = scanner.nextInt();

        if (numElements > MAX_SIZE) {
            System.out.println("Exceeds maximum queue size. Setting number of elements to " + MAX_SIZE);
            numElements = MAX_SIZE;
        }

        System.out.println("Enter " + numElements + " elements to enqueue:");

        for (int i = 0; i < numElements; i++) {
            System.out.print("Element " + (i + 1) + ": ");
            int element = scanner.nextInt();
            queue.enqueue(element);
        }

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
                    System.exit(0);
                default:
                    System.out.println("Invalid choice. Please enter a valid option.");
            }
        }
    }
}
