import javax.swing.JOptionPane;

public class ArithmeticCalculator {
    public static void main(String[] args) {
        // Get first number as String
        String firstNumberStr = JOptionPane.showInputDialog("Enter first number:");
        
        // Get second number as String
        String secondNumberStr = JOptionPane.showInputDialog("Enter second number:");
        
        // Convert Strings to integers using wrapper class
        int num1 = Integer.parseInt(firstNumberStr);
        int num2 = Integer.parseInt(secondNumberStr);
        
        // Calculate operations
        int sum = num1 + num2;
        int difference = num1 - num2;
        int product = num1 * num2;
        int quotient = num1 / num2;  // Note: This gives integer division
        
        // Create output message
        String output = "First number: " + num1 + "\n" +
                        "Second number: " + num2 + "\n" +
                        "Sum: " + sum + "\n" +
                        "Difference: " + difference + "\n" +
                        "Product: " + product + "\n" +
                        "Quotient: " + quotient;
        
        // Display results
        JOptionPane.showMessageDialog(null, output);
    }
}