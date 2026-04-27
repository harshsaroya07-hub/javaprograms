import java.util.Scanner;

public class SwapWithoutTemp {
    public static void main(String[] args) {
        // Create a Scanner object for input
        Scanner sc = new Scanner(System.in);
        
        // Prompt for two numbers
        System.out.print("Enter first number: ");
        int a = sc.nextInt();
        
        System.out.print("Enter second number: ");
        int b = sc.nextInt();
        
        // Display before swap
        System.out.println("Before swap: a = " + a + ", b = " + b);
        
        // Swap without using a temporary variable
        a = a + b;
        b = a - b;
        a = a - b;
        
        // Display after swap
        System.out.println("After swap: a = " + a + ", b = " + b);
        
        // Close the scanner
        sc.close();
    }
}