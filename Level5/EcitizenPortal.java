package Level5;
import java.util.Scanner;

public class EcitizenPortal {
    public static double calculateTax(double amount) {
        return amount * 0.15;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("--- eCitizen Java Portal ---");
        
        System.out.print("Username: ");
        String u = sc.nextLine();
        System.out.print("Password: ");
        String p = sc.nextLine();

        if (u.equals("adminKE") && p.equals("254Secure")) {
            double balance = 50000.0;
            double tax = calculateTax(balance);
            
            System.out.println("Login Success. ID: 1001");
            System.out.println("Tax to Pay: KES " + tax);
        } else {
            System.out.println("Authentication Failed.");
        }
    }
}