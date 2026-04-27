import java.util.Scanner;

public class PositiveNegativeZero {
    public static void main(String[] args) {
        // Create a Scanner object for input
        Scanner sc = new Scanner(System.in);
        
        // Prompt for a number
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        
        // Check if positive, negative, or zero
        if (num > 0) {
            System.out.println("Positive");
        } else if (num < 0) {
            System.out.println("Negative");
        } else {
            System.out.println("Zero");
        }
        
        // Close the scanner
        sc.close();
    }
}