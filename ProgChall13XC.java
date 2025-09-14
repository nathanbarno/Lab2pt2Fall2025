/**
 * Program using scanner method
 * @author Nathan barno 
 * @version v1.0
 * @since 9/14/2025
 */
import java.util.Scanner;

public class ProgChall13XC {
    public static void main(String[] args) {
        final double TAX_RATE = 0.0675; 
        final double TIP_RATE = 0.20;   
        
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter meal amount: $");
        double mealAmount = scanner.nextDouble();
        
        double tax = mealAmount * TAX_RATE;
        double tip = mealAmount * TIP_RATE;
        
        double totalCost = mealAmount + tax + tip;
        
        System.out.println("The tax is: $" + String.format("%.2f", tax));
        System.out.println("The tip is: $" + String.format("%.2f", tip));
        System.out.printf("The meal cost with tax and tip is: $%,.2f\n", totalCost);
        
        scanner.close();
    }
}