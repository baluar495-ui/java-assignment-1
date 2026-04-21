import java.util.Scanner;

public class CircleCalculations {
    public static void main(String[] args) {
        // Create Scanner for input
        Scanner scanner = new Scanner(System.in);
        
        // Accept radius from user
        System.out.print("Enter radius: ");
        double radius = scanner.nextDouble();
        
        // Calculate using arithmetic operators
        double diameter = 2 * radius;
        double circumference = 2 * Math.PI * radius;
        double area = Math.PI * Math.pow(radius, 2);
        
        // Display results with 2 decimal places using printf
        System.out.println("=== CIRCLE CALCULATIONS ===");
        System.out.printf("Diameter = %.2f\n", diameter);
        System.out.printf("Circumference = %.2f\n", circumference);
        System.out.printf("Area = %.2f\n", area);
        
        scanner.close();
    }
}