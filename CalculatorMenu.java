import java.util.Scanner;

public class CalculatorMenu {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;
        double num1, num2, result;
        
        System.out.println("=== SIMPLE CALCULATOR MENU ===");
        
        // do-while loop - executes at least once
        do {
            // Display menu
            System.out.println("\n1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            
            // Process user choice
            switch (choice) {
                case 1:  // Addition
                    System.out.print("Enter first number: ");
                    num1 = scanner.nextDouble();
                    System.out.print("Enter second number: ");
                    num2 = scanner.nextDouble();
                    result = num1 + num2;
                    System.out.printf("Result: %.2f + %.2f = %.2f\n", num1, num2, result);
                    break;
                    
                case 2:  // Subtraction
                    System.out.print("Enter first number: ");
                    num1 = scanner.nextDouble();
                    System.out.print("Enter second number: ");
                    num2 = scanner.nextDouble();
                    result = num1 - num2;
                    System.out.printf("Result: %.2f - %.2f = %.2f\n", num1, num2, result);
                    break;
                    
                case 3:  // Multiplication
                    System.out.print("Enter first number: ");
                    num1 = scanner.nextDouble();
                    System.out.print("Enter second number: ");
                    num2 = scanner.nextDouble();
                    result = num1 * num2;
                    System.out.printf("Result: %.2f × %.2f = %.2f\n", num1, num2, result);
                    break;
                    
                case 4:  // Division
                    System.out.print("Enter first number: ");
                    num1 = scanner.nextDouble();
                    System.out.print("Enter second number: ");
                    num2 = scanner.nextDouble();
                    
                    // Handle division by zero
                    if (num2 != 0) {
                        result = num1 / num2;
                        System.out.printf("Result: %.2f ÷ %.2f = %.2f\n", num1, num2, result);
                    } else {
                        System.out.println("ERROR: Cannot divide by zero!");
                    }
                    break;
                    
                case 5:  // Exit
                    System.out.println("Thank you for using the calculator!");
                    break;
                    
                default:  // Invalid choice
                    System.out.println("Invalid choice! Please enter 1-5.");
                    break;
            }
            
        } while (choice != 5);  // Continue until user chooses Exit
        
        scanner.close();
    }
}