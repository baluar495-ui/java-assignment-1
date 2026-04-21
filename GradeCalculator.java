import java.util.Scanner;

public class GradeCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== GRADE CALCULATOR ===");
        System.out.print("Enter student's marks (0-100): ");
        int marks = scanner.nextInt();
        
        String grade = "";
        String remark = "";
        
        // Handle invalid marks first
        if (marks < 0 || marks > 100) {
            System.out.println("ERROR: Invalid marks! Marks must be between 0 and 100.");
        } else {
            // If-else if ladder for grade determination
            if (marks >= 70 && marks <= 100) {
                grade = "A";
                remark = "Excellent";
            } else if (marks >= 60 && marks <= 69) {
                grade = "B";
                remark = "Very Good";
            } else if (marks >= 50 && marks <= 59) {
                grade = "C";
                remark = "Good";
            } else if (marks >= 40 && marks <= 49) {
                grade = "D";
                remark = "Pass";
            } else if (marks >= 0 && marks <= 39) {
                grade = "E";
                remark = "Fail";
            }
            
            System.out.println("Grade: " + grade);
            System.out.println("Remark: " + remark);
        }
        
        scanner.close();
    }
}