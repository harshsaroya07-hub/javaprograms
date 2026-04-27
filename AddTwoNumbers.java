import java.util.Scanner;

public class AddTwoNumbers {
    public static void main(String[] args) {
        // Create a Scanner object for input
        Scanner sc = new Scanner(System.in);
        
        // Prompt for first number
        System.out.print("Enter first number: ");
        int a = sc.nextInt();
        
        // Prompt for second number
        System.out.print("Enter second number: ");
        int b = sc.nextInt();
        
        // Calculate sum
        int sum = a + b;
        
        // Display the result
        System.out.println("Sum: " + sum);
        
        // Close the scanner
        sc.close();
    }
}