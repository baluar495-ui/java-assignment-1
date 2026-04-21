public class EvenNumberSum {
    public static void main(String[] args) {
        System.out.println("=== SUM OF EVEN NUMBERS (1 to 100) ===");
        
        int sum = 0;
        int count = 0;
        
        // For loop from 1 to 100
        for (int i = 1; i <= 100; i++) {
            // Check if number is even
            if (i % 2 == 0) {
                sum = sum + i;  // Add to sum
                count++;         // Increment count
            }
        }
        
        // Calculate average (cast to double for decimal)
        double average = (double) sum / count;
        
        // Display results
        System.out.println("Sum of even numbers: " + sum);
        System.out.println("Count of even numbers: " + count);
        System.out.println("Average of even numbers: " + average);
    }
}