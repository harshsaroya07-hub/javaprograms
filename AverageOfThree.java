import java.util.Scanner;

public class AverageOfThree {
    public static void main(String[] args) {
        // Create a Scanner object for input
        Scanner sc = new Scanner(System.in);
        
        // Prompt for three numbers
        System.out.print("Enter first number: ");
        double a = sc.nextDouble();
        
        System.out.print("Enter second number: ");
        double b = sc.nextDouble();
        
        System.out.print("Enter third number: ");
        double c = sc.nextDouble();
        
        // Calculate average
        double avg = (a + b + c) / 3;
        
        // Display the result
        System.out.println("Average: " + avg);
        
        // Close the scanner
        sc.close();
    }
}