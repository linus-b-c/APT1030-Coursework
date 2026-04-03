package Level4;

public class TaxCalc {
    // Method definition
    public static double calculateTax(double income) {
        double taxRate = 0.15;
        return income * taxRate;
    }

    public static void main(String[] args) {
        double salary = 50000.0;
        double payableTax = calculateTax(salary);

        System.out.println("Salary: KES " + salary);
        System.out.println("Tax Due (15%): KES " + payableTax);
    }
}
