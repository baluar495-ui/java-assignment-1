import java.util.Scanner;

public class LinearSearch {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Create array with given values
        int[] numbers = {23, 45, 12, 67, 34, 89, 56, 78, 90, 33};
        
        System.out.println("=== LINEAR SEARCH ===");
        
        // Display the array
        System.out.print("Array: [");
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i]);
            if (i < numbers.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
        
        // Accept search key
        System.out.print("Enter number to search: ");
        int searchKey = scanner.nextInt();
        
        // Linear search
        int index = -1;  // -1 means not found
        int comparisons = 0;
        
        for (int i = 0; i < numbers.length; i++) {
            comparisons++;  // Count this comparison
            if (numbers[i] == searchKey) {
                index = i;  // Store the index
                break;      // Exit loop once found
            }
        }
        
        // Display result
        if (index != -1) {
            System.out.println(searchKey + " found at index " + index);
        } else {
            System.out.println("Element not found");
        }
        System.out.println("Total comparisons: " + comparisons);
        
        scanner.close();
    }
}