import java.util.Scanner;

public class TaxCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Annual Taxable Income (Rs): ");
        double income = sc.nextDouble();
        sc.close();

        if (income < 0) {
            System.out.println("Income cannot be negative.");
            return;
        }

        double[] limits = {300000, 700000, 1200000, Double.MAX_VALUE};
        double[] rates  = {0.00, 0.05, 0.10, 0.15};

        double baseTax = 0, lower = 0;
        for (int i = 0; i < limits.length; i++) {
            if (income > lower) {
                baseTax += (Math.min(income, limits[i]) - lower) * rates[i];
            }
            lower = limits[i];
        }

        double cess = baseTax * 0.04;
        double total = baseTax + cess;
        double net = income - total;

        System.out.printf("Base Tax : Rs %.2f%n", baseTax);
        System.out.printf("Cess (4%%) : Rs %.2f%n", cess);
        System.out.printf("Total Tax : Rs %.2f%n", total);
        System.out.printf("Net Take-Home : Rs %.2f%n", net);
    }
}