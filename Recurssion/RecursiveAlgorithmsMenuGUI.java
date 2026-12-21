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

        String[] algorithms = {
            "Factorial calculation", 
            "Fibonacci sequence generation", 
            "Check for palindrome", 
            "Sum of digits of a number", 
            "Towers of Hanoi"
        };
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
        String resultText = "";

        switch (selectedAlgorithm) {
            case "Factorial calculation":
                int numFactorial = Integer.parseInt(input);
                resultText = "Factorial of " + numFactorial + " is: " + factorial(numFactorial);
                break;
            case "Fibonacci sequence generation":
                int numFibonacci = Integer.parseInt(input);
                resultText = "Fibonacci number at position " + numFibonacci + " is: " + fibonacci(numFibonacci);
                break;
            case "Check for palindrome":
                resultText = input + " is " + (isPalindrome(input) ? "" : "not ") + "a palindrome.";
                break;
            case "Sum of digits of a number":
                int numSumOfDigits = Integer.parseInt(input);
                resultText = "Sum of digits of " + numSumOfDigits + " is: " + sumOfDigits(numSumOfDigits);
                break;
            case "Towers of Hanoi":
                int numDisks = Integer.parseInt(input);
                StringBuilder steps = new StringBuilder();
                towersOfHanoi(numDisks, 'A', 'C', 'B', steps);
                resultText = "Steps to solve Towers of Hanoi with " + numDisks + " disks:\n" + steps.toString();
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

    // Check for palindrome
    public static boolean isPalindrome(String str) {
        if (str.length() <= 1)
            return true;
        if (str.charAt(0) != str.charAt(str.length() - 1))
            return false;
        return isPalindrome(str.substring(1, str.length() - 1));
    }

    // Sum of digits of a number
    public static int sumOfDigits(int n) {
        if (n < 10)
            return n;
        return n % 10 + sumOfDigits(n / 10);
    }

    // Towers of Hanoi
    public static void towersOfHanoi(int n, char fromRod, char toRod, char auxRod, StringBuilder steps) {
        if (n == 1) {
            steps.append("Move disk 1 from rod ").append(fromRod).append(" to rod ").append(toRod).append("\n");
            return;
        }
        towersOfHanoi(n - 1, fromRod, auxRod, toRod, steps);
        steps.append("Move disk ").append(n).append(" from rod ").append(fromRod).append(" to rod ").append(toRod).append("\n");
        towersOfHanoi(n - 1, auxRod, toRod, fromRod, steps);
    }
}
