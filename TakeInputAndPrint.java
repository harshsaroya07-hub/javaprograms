import java.util.Scanner;

public class TakeInputAndPrint {
    public static void main(String[] args) {
        // Create a Scanner object for input
        Scanner sc = new Scanner(System.in);
        
        // Prompt user for input
        System.out.print("Enter something: ");
        
        // Read the input as a string
        String input = sc.nextLine();
        
        // Print the input back to the user
        System.out.println("You entered: " + input);
        
        // Close the scanner
        sc.close();
    }
}