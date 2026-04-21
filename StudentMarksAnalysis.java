import java.util.Scanner;

public class StudentMarksAnalysis {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Create array for 8 students
        int[] marks = new int[8];
        
        System.out.println("=== STUDENT MARKS ANALYSIS ===");
        System.out.println("Enter marks for 8 students:");
        
        // Accept marks using for loop
        for (int i = 0; i < marks.length; i++) {
            System.out.print("Student " + (i + 1) + ": ");
            marks[i] = scanner.nextInt();
        }
        
        // Initialize variables
        int highest = marks[0];
        int lowest = marks[0];
        int sum = 0;
        int passed = 0;
        int failed = 0;
        
        // Calculate statistics
        for (int i = 0; i < marks.length; i++) {
            // Check for highest
            if (marks[i] > highest) {
                highest = marks[i];
            }
            
            // Check for lowest
            if (marks[i] < lowest) {
                lowest = marks[i];
            }
            
            // Add to sum
            sum = sum + marks[i];
            
            // Count passed and failed
            if (marks[i] >= 50) {
                passed++;
            } else {
                failed++;
            }
        }
        
        // Calculate average
        double average = (double) sum / marks.length;
        
        // Display results
        System.out.println("\nHighest mark: " + highest);
        System.out.println("Lowest mark: " + lowest);
        System.out.println("Sum of marks: " + sum);
        System.out.println("Average marks: " + average);
        System.out.println("Number of students who passed: " + passed);
        System.out.println("Number of students who failed: " + failed);
        
        // Display marks in reverse order
        System.out.println("\nMarks in reverse order:");
        for (int i = marks.length - 1; i >= 0; i--) {
            System.out.print(marks[i] + " ");
        }
        System.out.println();
        
        scanner.close();
    }
}