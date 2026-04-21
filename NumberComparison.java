import java.util.Scanner;

public class NumberComparison {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Accept two integers
        System.out.print("Enter first number: ");
        int num1 = scanner.nextInt();
        
        System.out.print("Enter second number: ");
        int num2 = scanner.nextInt();
        
        System.out.println("=== NUMBER COMPARISON ===");
        
        // Relational operators
        System.out.println(num1 + " is greater than " + num2 + ": " + (num1 > num2));
        System.out.println(num1 + " is less than " + num2 + ": " + (num1 < num2));
        System.out.println(num1 + " is equal to " + num2 + ": " + (num1 == num2));
        
        // Logical operators
        // Check if both numbers are even (AND: both conditions must be true)
        boolean bothEven = (num1 % 2 == 0) && (num2 % 2 == 0);
        System.out.println("Both numbers are even: " + bothEven);
        
        // Check if at least one is positive (OR: at least one condition true)
        boolean atLeastOnePositive = (num1 > 0) || (num2 > 0);
        System.out.println("At least one number is positive: " + atLeastOnePositive);
        
        scanner.close();
    }
}