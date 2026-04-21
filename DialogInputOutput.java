import javax.swing.JOptionPane;  // Import JOptionPane class

public class DialogInputOutput {
    public static void main(String[] args) {
        // Get favorite food using input dialog
        String favoriteFood = JOptionPane.showInputDialog("Enter your favorite food:");
        
        // Get favorite color using input dialog
        String favoriteColor = JOptionPane.showInputDialog("Enter your favorite color:");
        
        // Display message dialog with the information
        JOptionPane.showMessageDialog(null, 
            "Your favorite food is " + favoriteFood + 
            " and favorite color is " + favoriteColor);
    }
}