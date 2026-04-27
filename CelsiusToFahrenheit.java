import java.util.Scanner;

public class CelsiusToFahrenheit {
    public static void main(String[] args) {
        // Create a Scanner object for input
        Scanner sc = new Scanner(System.in);
        
        // Prompt for temperature in Celsius
        System.out.print("Enter temperature in Celsius: ");
        double c = sc.nextDouble();
        
        // Convert to Fahrenheit
        double f = (c * 9 / 5) + 32;
        
        // Display the result
        System.out.println("Temperature in Fahrenheit: " + f);
        
        // Close the scanner
        sc.close();
    }
}