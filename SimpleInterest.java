import java.util.Scanner;

public class SimpleInterest {
    public static void main(String[] args) {
        // Create a Scanner object for input
        Scanner sc = new Scanner(System.in);
        
        // Prompt for principal, rate, and time
        System.out.print("Enter principal: ");
        double p = sc.nextDouble();
        
        System.out.print("Enter rate: ");
        double r = sc.nextDouble();
        
        System.out.print("Enter time: ");
        double t = sc.nextDouble();
        
        // Calculate simple interest
        double si = (p * r * t) / 100;
        
        // Display the result
        System.out.println("Simple Interest: " + si);
        
        // Close the scanner
        sc.close();
    }
}