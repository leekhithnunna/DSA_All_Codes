import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RecursiveAlgorithmsMenuGUI extends JFrame implements ActionListener {
    private JButton calculateButton;
    private JComboBox<String> algorithmComboBox;
    private JTextField inputField;
    private JTextArea resultArea;

    public RecursiveAlgorithmsMenuGUI() {
        setTitle("Recursive Algorithms Menu");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(null);

        JLabel titleLabel = new JLabel("Choose a recursive algorithm:");
        titleLabel.setBounds(20, 20, 200, 20);
        panel.add(titleLabel);

        String[] algorithms = {"Factorial calculation", "Fibonacci sequence generation", "Check for palindrome", "Sum of digits of a number"};
        algorithmComboBox = new JComboBox<>(algorithms);
        algorithmComboBox.setBounds(20, 50, 300, 30);
        panel.add(algorithmComboBox);

        inputField = new JTextField();
        inputField.setBounds(20, 100, 300, 30);
        panel.add(inputField);

        calculateButton = new JButton("Calculate");
        calculateButton.setBounds(20, 150, 100, 30);
        calculateButton.addActionListener(this);
        panel.add(calculateButton);

        resultArea = new JTextArea();
        resultArea.setBounds(20, 200, 300, 50);
        resultArea.setEditable(false);
        panel.add(resultArea);

        add(panel);
        setVisible(true);
    }

    public static void main(String[] args) {
        new RecursiveAlgorithmsMenuGUI();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String selectedAlgorithm = (String) algorithmComboBox.getSelectedItem();
        String input = inputField.getText();
        int inputValue = Integer.parseInt(input);
        String resultText = "";

        switch (selectedAlgorithm) {
            case "Factorial calculation":
                resultText = "Factorial of " + inputValue + " is: " + factorial(inputValue);
                break;
            case "Fibonacci sequence generation":
                resultText = "Fibonacci number at position " + inputValue + " is: " + fibonacci(inputValue);
                break;
            case "Check for palindrome":
                resultText = "Not applicable";
                break;
            case "Sum of digits of a number":
                resultText = "Sum of digits of " + inputValue + " is: " + sumOfDigits(inputValue);
                break;
        }

        resultArea.setText(resultText);
    }

    // Factorial calculation
    public static int factorial(int n) {
        if (n == 0)
            return 1;
        return n * factorial(n - 1);
    }

    // Fibonacci sequence generation
    public static int fibonacci(int n) {
        if (n <= 1)
            return n;
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    // Sum of digits of a number
    public static int sumOfDigits(int n) {
        if (n < 10)
            return n;
        return n % 10 + sumOfDigits(n / 10);
    }
}
