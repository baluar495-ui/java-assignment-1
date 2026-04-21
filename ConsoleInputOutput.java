import java.util.Scanner;  // Import Scanner class

public class ConsoleInputOutput {
    public static void main(String[] args) {
        // Create a Scanner object to read input
        Scanner scanner = new Scanner(System.in);
        
        // Ask for name
        System.out.print("Enter your full name: ");
        String fullName = scanner.nextLine();  // Reads entire line
       
        // Ask for age
        System.out.print("Enter your age: ");
        int age = scanner.nextInt();  // Reads integer
        
        // Ask for height
        System.out.print("Enter your height in meters: ");
        double height = scanner.nextDouble();  // Reads decimal
        
        // Display output
        System.out.println("Welcome " + fullName + "! You are " + 
                           age + " years old and " + height + " meters tall.");
        
        // Close the scanner
        scanner.close();
    }
}