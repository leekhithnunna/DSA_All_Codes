import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ArrayOperationsGUI extends JFrame {

    private static final int MAX_SIZE = 100; // Maximum size of the array
    private int[] array = new int[MAX_SIZE];
    private int size = 0;

    private JTextField inputField;
    private JTextArea outputArea;

    public ArrayOperationsGUI() {
        super("Array Operations");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 300);
        setLayout(new BorderLayout());

        // Panel for user input and operations
        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new FlowLayout());

        inputField = new JTextField(10);
        JButton insertButton = new JButton("Insert");
        JButton deleteButton = new JButton("Delete");
        JButton searchButton = new JButton("Search");
        JButton displayButton = new JButton("Display");

        inputPanel.add(inputField);
        inputPanel.add(insertButton);
        inputPanel.add(deleteButton);
        inputPanel.add(searchButton);
        inputPanel.add(displayButton);

        // Panel for displaying output
        outputArea = new JTextArea(10, 30);
        outputArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(outputArea);

        add(inputPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        // ActionListener for Insert button
        insertButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (size < MAX_SIZE) {
                    try {
                        int insertElement = Integer.parseInt(inputField.getText());
                        array[size] = insertElement;
                        size++;
                        outputArea.append("Element inserted successfully.\n");
                    } catch (NumberFormatException ex) {
                        outputArea.append("Invalid input. Please enter a valid integer.\n");
                    }
                } else {
                    outputArea.append("Array is full. Cannot insert more elements.\n");
                }
            }
        });

        // ActionListener for Delete button
        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (size > 0) {
                    try {
                        int deleteIndex = Integer.parseInt(inputField.getText());
                        if (deleteIndex >= 0 && deleteIndex < size) {
                            for (int i = deleteIndex; i < size - 1; i++) {
                                array[i] = array[i + 1];
                            }
                            size--;
                            outputArea.append("Element deleted successfully.\n");
                        } else {
                            outputArea.append("Invalid index. Deletion failed.\n");
                        }
                    } catch (NumberFormatException ex) {
                        outputArea.append("Invalid input. Please enter a valid integer index.\n");
                    }
                } else {
                    outputArea.append("Array is empty. Nothing to delete.\n");
                }
            }
        });

        // ActionListener for Search button
        searchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int searchElement = Integer.parseInt(inputField.getText());
                    boolean found = false;
                    for (int i = 0; i < size; i++) {
                        if (array[i] == searchElement) {
                            outputArea.append("Element found at index " + i + "\n");
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        outputArea.append("Element not found in the array.\n");
                    }
                } catch (NumberFormatException ex) {
                    outputArea.append("Invalid input. Please enter a valid integer.\n");
                }
            }
        });

        // ActionListener for Display button
        displayButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (size > 0) {
                    StringBuilder sb = new StringBuilder();
                    for (int i = 0; i < size; i++) {
                        sb.append(array[i]).append(" ");
                    }
                    outputArea.setText("Elements in the array: " + sb.toString() + "\n");
                } else {
                    outputArea.setText("Array is empty.\n");
                }
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                ArrayOperationsGUI gui = new ArrayOperationsGUI();
                gui.setVisible(true);
            }
        });
    }
}
