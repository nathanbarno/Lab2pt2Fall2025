/**
 * Program using scanner method
 * @author Nathan barno 
 * @version v1.0
 * @since 9/14/2025
 */
import java.util.Scanner;

public class ProgChall2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter your first name: ");
        String firstName = scanner.nextLine();
        
        System.out.print("Enter your middle name: ");
        String middleName = scanner.nextLine();
        
        System.out.print("Enter your last name: ");
        String lastName = scanner.nextLine();
        
        char firstInit = firstName.charAt(0);
        char middleInit = middleName.charAt(0);
        char lastInit = lastName.charAt(0);
        
        System.out.println("\nMy name is: " + firstName + " " + middleName + " " + lastName);
        System.out.println("My initials are: " + firstInit + middleInit + lastInit);
        
        scanner.close();
    }
}
    
    
