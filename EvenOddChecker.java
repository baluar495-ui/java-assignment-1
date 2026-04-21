import java.util.Scanner;

public class EvenOddChecker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Accept a number from user
        System.out.print("Enter a number: ");
        int number = scanner.nextInt();
        
        System.out.println("=== EVEN/ODD CHECKER ===");
        
        // Check even or odd using modulus operator
        if (number % 2 == 0) {
            System.out.println(number + " is EVEN");
        } else {
            System.out.println(number + " is ODD");
        }
        
        // Check if divisible by 5
        if (number % 5 == 0) {
            System.out.println(number + " is divisible by 5");
        } else {
            System.out.println(number + " is NOT divisible by 5");
        }
        
        // Display remainder when divided by 3
        int remainder = number % 3;
        System.out.println(number + " divided by 3 gives remainder: " + remainder);
        
        scanner.close();
    }
}