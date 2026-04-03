package Level1;
import java.util.Scanner;

public class Login {
    public static void main(String[] args) {
        String userStored = "adminKE";
        String passStored = "254Secure";

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Username: ");
        String u = sc.nextLine();
        System.out.print("Enter Password: ");
        String p = sc.nextLine();

        if (u.equals(userStored) && p.equals(passStored)) {
            System.out.println("Access Granted");
        } else {
            System.out.println("Invalid Credentials");
        }
    }
}