import java.util.Scanner;

public class GuessingGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Generate random number between 1 and 50
        // Math.random() returns 0.0 to 0.999...
        // Multiply by 50 → 0 to 49.999, add 1 → 1 to 50.999, cast to int
        int secretNumber = (int)(Math.random() * 50) + 1;
        
        int guess = 0;
        int attempts = 0;
        
        System.out.println("=== NUMBER GUESSING GAME ===");
        System.out.println("I have chosen a number between 1 and 50. Guess it!");
        
        // While loop - continues until guess is correct
        while (guess != secretNumber) {
            attempts++;
            System.out.print("Guess #" + attempts + ": ");
            guess = scanner.nextInt();
            
            if (guess < secretNumber) {
                System.out.println("Too low!");
            } else if (guess > secretNumber) {
                System.out.println("Too high!");
            } else {
                System.out.println("Correct! The number was " + secretNumber + ".");
                System.out.println("You took " + attempts + " attempts.");
            }
        }
        
        scanner.close();
    }
}