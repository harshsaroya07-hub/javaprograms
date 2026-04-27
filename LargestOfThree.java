import java.util.Scanner;

public class LargestOfThree {
    public static void main(String[] args) {
        // Create a Scanner object for input
        Scanner sc = new Scanner(System.in);
        
        // Prompt for three numbers
        System.out.print("Enter first number: ");
        int a = sc.nextInt();
        
        System.out.print("Enter second number: ");
        int b = sc.nextInt();
        
        System.out.print("Enter third number: ");
        int c = sc.nextInt();
        
        // Find the largest
        int largest = a;
        if (b > largest) largest = b;
        if (c > largest) largest = c;
        
        // Display the result
        System.out.println("Largest: " + largest);
        
        // Close the scanner
        sc.close();
    }
}