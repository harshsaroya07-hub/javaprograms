import java.util.Scanner;

public class EvenOrOdd {
    public static void main(String[] args) {
        // Create a Scanner object for input
        Scanner sc = new Scanner(System.in);
        
        // Prompt for a number
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        
        // Check if even or odd
        if (num % 2 == 0) {
            System.out.println("Even");
        } else {
            System.out.println("Odd");
        }
        
        // Close the scanner
        sc.close();
    }
}