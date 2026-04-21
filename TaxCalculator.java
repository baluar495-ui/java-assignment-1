import java.util.Scanner;

public class TaxCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== TAX CALCULATOR ===");
        System.out.print("Enter gender (M/F): ");
        char gender = scanner.next().toUpperCase().charAt(0);
        
        System.out.print("Enter monthly salary: ");
        double salary = scanner.nextDouble();
        
        double taxRate = 0;
        double taxAmount = 0;
        double netSalary = 0;
        String genderFull = "";
        
        // Nested if-else for tax calculation
        if (gender == 'M') {
            genderFull = "Male";
            if (salary < 30000) {
                taxRate = 0.10;  // 10%
            } else {
                taxRate = 0.15;  // 15%
            }
        } else if (gender == 'F') {
            genderFull = "Female";
            if (salary < 25000) {
                taxRate = 0.08;  // 8%
            } else {
                taxRate = 0.12;  // 12%
            }
        } else {
            System.out.println("ERROR: Invalid gender! Please enter M or F.");
            scanner.close();
            return;
        }
        
        // Calculate tax and net salary
        taxAmount = salary * taxRate;
        netSalary = salary - taxAmount;
        
        // Display results with 2 decimal places
        System.out.println("Gender: " + genderFull);
        System.out.printf("Salary: KES %.2f\n", salary);
        System.out.printf("Tax (%.0f%%): KES %.2f\n", taxRate * 100, taxAmount);
        System.out.printf("Net Salary: KES %.2f\n", netSalary);
        
        scanner.close();
    }
}