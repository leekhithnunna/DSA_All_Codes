import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class StackImplementationGUI extends JFrame {

    private static final int MAX_SIZE = 100; // Maximum size of the stack
    private int[] stack = new int[MAX_SIZE];
    private int top = -1; // Initialize top of the stack

    private JTextField inputField;
    private JTextArea outputArea;

    public StackImplementationGUI() {
        setTitle("Stack Implementation");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());

        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new FlowLayout());
        inputPanel.add(new JLabel("Enter Element:"));
        inputField = new JTextField(10);
        inputPanel.add(inputField);

        JButton pushButton = new JButton("Push");
        JButton popButton = new JButton("Pop");
        JButton displayButton = new JButton("Display");
        JButton peekButton = new JButton("Peek");
        JButton isEmptyButton = new JButton("Is Empty?");
        JButton sizeButton = new JButton("Size");
        JButton exitButton = new JButton("Exit");

        pushButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String elementStr = inputField.getText().trim();
                if (!elementStr.isEmpty()) {
                    int element = Integer.parseInt(elementStr);
                    push(element);
                    inputField.setText("");
                } else {
                    JOptionPane.showMessageDialog(StackImplementationGUI.this, "Please enter a valid element.");
                }
            }
        });

        popButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                pop();
            }
        });

        displayButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                display();
            }
        });

        peekButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                peek();
            }
        });

        isEmptyButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                checkIsEmpty();
            }
        });

        sizeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                displaySize();
            }
        });

        exitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(3, 3, 10, 10));
        buttonPanel.add(pushButton);
        buttonPanel.add(popButton);
        buttonPanel.add(displayButton);
        buttonPanel.add(peekButton);
        buttonPanel.add(isEmptyButton);
        buttonPanel.add(sizeButton);
        buttonPanel.add(exitButton);

        outputArea = new JTextArea(10, 30);
        outputArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(outputArea);

        mainPanel.add(inputPanel, BorderLayout.NORTH);
        mainPanel.add(buttonPanel, BorderLayout.CENTER);
        mainPanel.add(scrollPane, BorderLayout.SOUTH);

        add(mainPanel);

        setVisible(true);
    }

    // Method to push element onto the stack
    private void push(int element) {
        if (top < MAX_SIZE - 1) {
            stack[++top] = element;
            outputArea.append("Element pushed onto stack: " + element + "\n");
        } else {
            outputArea.append("Stack Overflow. Cannot push element onto stack.\n");
        }
    }

    // Method to pop element from the stack
    private void pop() {
        if (top >= 0) {
            int poppedElement = stack[top--];
            outputArea.append("Popped element from stack: " + poppedElement + "\n");
        } else {
            outputArea.append("Stack Underflow. Cannot pop element from empty stack.\n");
        }
    }

    // Method to display elements of the stack
    private void display() {
        if (top >= 0) {
            outputArea.append("Elements in the stack: ");
            for (int i = 0; i <= top; i++) {
                outputArea.append(stack[i] + " ");
            }
            outputArea.append("\n");
        } else {
            outputArea.append("Stack is empty.\n");
        }
    }

    // Method to peek at the top element of the stack
    private void peek() {
        if (top >= 0) {
            outputArea.append("Top element of stack: " + stack[top] + "\n");
        } else {
            outputArea.append("Stack is empty. No top element to peek.\n");
        }
    }

    // Method to check if the stack is empty
    private void checkIsEmpty() {
        if (top == -1) {
            outputArea.append("Stack is empty.\n");
        } else {
            outputArea.append("Stack is not empty.\n");
        }
    }

    // Method to display size of the stack
    private void displaySize() {
        outputArea.append("Size of stack: " + (top + 1) + "\n");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new StackImplementationGUI();
            }
        });
    }
}
