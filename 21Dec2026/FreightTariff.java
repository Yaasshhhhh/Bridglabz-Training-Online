import java.util.Scanner;

public class FreightTariff {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Zone (N/S/E/W): ");
        char zone = Character.toUpperCase(sc.next().charAt(0));
        System.out.print("Enter Weight (kg): ");
        double weight = sc.nextDouble();
        System.out.print("Hazardous? (Y/N): ");
        boolean hazardous = Character.toUpperCase(sc.next().charAt(0)) == 'Y';
        System.out.print("Priority overnight? (Y/N): ");
        boolean priority = Character.toUpperCase(sc.next().charAt(0)) == 'Y';
        sc.close();

        double rate;
        switch (zone) {
            case 'N': rate = 12; break;
            case 'S': rate = 15; break;
            case 'E': rate = 18; break;
            case 'W': rate = 14; break;
            default:
                System.out.println("Invalid zone.");
                return;
        }
        if (weight <= 0) {
            System.out.println("Weight must be positive.");
            return;
        }

        double baseCharge = weight * rate;

        double heavyFee = (weight > 50) ? baseCharge * 0.10 : 0;

        double hazardFee = hazardous ? 500.00 : 0;

        double combined = baseCharge + heavyFee + hazardFee;
        double finalTotal = priority ? combined * 1.25 : combined;

        System.out.printf("Zone Base Charge : Rs %.2f%n", baseCharge);
        System.out.printf("Heavy Fee (10%%) : Rs %.2f%n", heavyFee);
        System.out.printf("Hazard Escort Fee : Rs %.2f%n", hazardFee);
        System.out.printf("Priority Total : Rs %.2f%n", finalTotal);
    }
}