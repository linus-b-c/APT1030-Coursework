package Level6;
import java.util.Scanner;

public class ErrorHandle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter ID Number: ");
            int id = Integer.parseInt(sc.nextLine());
            System.out.println("ID " + id + " verified.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid Input: ID must be numeric.");
        }
    }
}