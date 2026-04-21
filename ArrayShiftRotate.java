import java.util.Scanner;

public class ArrayShiftRotate {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Create array for 6 integers
        int[] numbers = new int[6];
        
        System.out.println("=== ARRAY SHIFT AND ROTATE ===");
        System.out.println("Enter 6 integers:");
        
        // Accept 6 integers from user
        for (int i = 0; i < numbers.length; i++) {
            System.out.print((i + 1) + ": ");
            numbers[i] = scanner.nextInt();
        }
        
        // Display original array
        System.out.print("\nOriginal array: [");
        printArray(numbers);
        
        // RIGHT SHIFT: Move all elements one position to the right
        int[] rightShifted = rightShift(numbers);
        System.out.print("After right shift: [");
        printArray(rightShifted);
        
        // LEFT ROTATE BY 2: Move first two elements to the end
        int[] leftRotated = leftRotateByTwo(numbers);
        System.out.print("After left rotate by 2: [");
        printArray(leftRotated);
        
        scanner.close();
    }
    
    // Method to print array in formatted way
    public static void printArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
    
    // Method to right shift array by one position
    public static int[] rightShift(int[] arr) {
        int[] result = new int[arr.length];
        
        // Last element moves to front
        result[0] = arr[arr.length - 1];
        
        // All other elements shift right
        for (int i = 1; i < arr.length; i++) {
            result[i] = arr[i - 1];
        }
        
        return result;
    }
    
    // Method to left rotate by two positions
    public static int[] leftRotateByTwo(int[] arr) {
        int[] result = new int[arr.length];
        
        // Elements from index 2 to end move to front
        for (int i = 2; i < arr.length; i++) {
            result[i - 2] = arr[i];
        }
        
        // First two elements move to end
        result[arr.length - 2] = arr[0];
        result[arr.length - 1] = arr[1];
        
        return result;
    }
}