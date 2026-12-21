import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class QueueGUI extends JFrame {
    private static final int MAX_SIZE = 100; // Maximum size of the queue
    private int[] queue = new int[MAX_SIZE];
    private int front = 0; // Front of the queue
    private int rear = -1; // Rear of the queue
    private int size = 0; // Current size of the queue

    private JLabel statusLabel;
    private JTextField elementField;
    private JTextArea displayArea;

    public QueueGUI() {
        setTitle("Queue Implementation with GUI");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());

        // Text field for entering elements
        elementField = new JTextField(10);
        panel.add(elementField, BorderLayout.NORTH);

        // Button panel for operations
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(2, 3));

        JButton enqueueButton = new JButton("Enqueue");
        enqueueButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    int element = Integer.parseInt(elementField.getText());
                    enqueue(element);
                } catch (NumberFormatException ex) {
                    displayStatus("Invalid input. Please enter a number.");
                }
            }
        });
        buttonPanel.add(enqueueButton);

        JButton dequeueButton = new JButton("Dequeue");
        dequeueButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dequeue();
            }
        });
        buttonPanel.add(dequeueButton);

        JButton displayButton = new JButton("Display");
        displayButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                display();
            }
        });
        buttonPanel.add(displayButton);

        JButton peekButton = new JButton("Peek");
        peekButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                peek();
            }
        });
        buttonPanel.add(peekButton);

        JButton isEmptyButton = new JButton("Is Empty?");
        isEmptyButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                displayStatus("Queue is empty: " + isEmpty());
            }
        });
        buttonPanel.add(isEmptyButton);

        JButton sizeButton = new JButton("Size");
        sizeButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                displayStatus("Size of queue: " + size());
            }
        });
        buttonPanel.add(sizeButton);

        panel.add(buttonPanel, BorderLayout.CENTER);

        // Text area for displaying elements
        displayArea = new JTextArea(10, 20);
        displayArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(displayArea);
        panel.add(scrollPane, BorderLayout.SOUTH);

        // Status label
        statusLabel = new JLabel("Queue initialized.");
        panel.add(statusLabel, BorderLayout.PAGE_END);

        add(panel);
        setVisible(true);
    }

    // Method to enqueue (add) element to the queue
    private void enqueue(int element) {
        if (size < MAX_SIZE) {
            queue[++rear] = element;
            size++;
            displayStatus("Element enqueued: " + element);
            display();
        } else {
            displayStatus("Queue Overflow. Cannot enqueue element.");
        }
    }

    // Method to dequeue (remove) element from the queue
    private void dequeue() {
        if (size > 0) {
            int dequeuedElement = queue[front++];
            size--;
            displayStatus("Element dequeued: " + dequeuedElement);
            display();
        } else {
            displayStatus("Queue Underflow. Cannot dequeue element from empty queue.");
        }
    }

    // Method to display elements of the queue
    private void display() {
        if (size > 0) {
            StringBuilder sb = new StringBuilder("Elements in the queue: ");
            for (int i = front; i <= rear; i++) {
                sb.append(queue[i]).append(" ");
            }
            displayArea.setText(sb.toString());
        } else {
            displayArea.setText("Queue is empty.");
        }
    }

    // Method to peek at the front element of the queue
    private void peek() {
        if (size > 0) {
            displayStatus("Front element of queue: " + queue[front]);
        } else {
            displayStatus("Queue is empty. No front element to peek.");
        }
    }

    // Method to check if the queue is empty
    private boolean isEmpty() {
        return size == 0;
    }

 
    // Method to update status label
    private void displayStatus(String message) {
        statusLabel.setText(message);
    }

    // Main method to run the application
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new QueueGUI();
            }
        });
    }
}
