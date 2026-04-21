public class PatternPrinter {
    public static void main(String[] args) {
        System.out.println("=== PATTERNS ===\n");
        
        // Pattern 1: Increasing stars (Triangle)
        System.out.println("Pattern 1:");
        for (int i = 1; i <= 5; i++) {      // Outer loop for rows
            for (int j = 1; j <= i; j++) {   // Inner loop for stars in each row
                System.out.print("*");
            }
            System.out.println();  // Move to next line after each row
        }
        
        // Blank line between patterns
        System.out.println();
        
        // Pattern 2: Decreasing stars (Inverted Triangle)
        System.out.println("Pattern 2:");
        for (int i = 5; i >= 1; i--) {      // Outer loop from 5 down to 1
            for (int j = 1; j <= i; j++) {   // Inner loop prints i stars
                System.out.print("*");
            }
            System.out.println();  // Move to next line
        }
    }
}