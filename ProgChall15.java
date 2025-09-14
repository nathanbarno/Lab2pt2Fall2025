/**
 * Program using scanner method
 * @author Nathan barno 
 * @version v1.0
 * @since 9/14/2025
 */

import java.util.Scanner;

public class ProgChall15 {
    public static void main(String[] args) {
        final double COMMISSION_RATE = 0.02; 
        
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter the number of shares purchased: ");
        int numberOfShares = scanner.nextInt();
        
        System.out.print("Enter the price per share: $");
        double pricePerShare = scanner.nextDouble();
        
        double stockCost = pricePerShare * numberOfShares;
        double commission = stockCost * COMMISSION_RATE;
        double totalCost = stockCost + commission;
        
        System.out.println("The total cost of shares are: $" + String.format("%,.2f", stockCost));
        System.out.println("The commission cost is: $" + String.format("%,.2f", commission));
        System.out.println("The total cost is: $" + String.format("%,.2f", totalCost));
        
        scanner.close();
    }
}