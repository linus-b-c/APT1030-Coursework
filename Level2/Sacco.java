package Level2;

public class Sacco {
    public static void main(String[] args) {
        String memberName = "Linus";
        int memberId = 1001;
        double contribution = 5000.75;

        System.out.println("Member: " + memberName + " (ID: " + memberId + ")");
        System.out.println("Contribution: KES " + contribution);

        // Uncommenting the line below will cause a COMPILATION ERROR
        // contribution = "Five Thousand"; // Error: incompatible types
    }
}