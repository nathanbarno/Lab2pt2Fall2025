/**
 * Program using scanner method
 *@author Nathan barno 
 * @version v1.0
 * @since 9/14/2025
 */
import java.util.Scanner;

public class ProgChall12 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter a city: ");
        String city = scanner.nextLine();
        
        int charCount = city.length();
        System.out.println("The city entered has: " + charCount + " chars");
        
        String upperCity = city.toUpperCase();
        System.out.println("In upper case: " + upperCity);
        
        String lowerCity = city.toLowerCase();
        System.out.println("In lower case: " + lowerCity);
        
        char firstChar = city.charAt(0);
        System.out.println("First character: " + firstChar);
        
        scanner.close();
    }
}