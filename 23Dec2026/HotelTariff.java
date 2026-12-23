import java.util.Scanner;

public class HotelTariff{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Room type(S/D/U: ");
        char room = Character.toUpperCase(sc.next().charAt(0));
        System.out.print("Number of nights ");
        int nights = sc.nextInt();
        System.out.print("Peak Season? (Y/N ");
        boolean peak = Character.toUpperCase(sc.next().charAt(0)) == 'Y';
        System.out.print("Weekend? (Y/N): ");
        boolean weekend = Character.toUpperCase(sc.next().charAt(0)) == 'Y';
        System.out.print("Breakfast? (Y/N): ");
        boolean breakfast = Character.toUpperCase(sc.next().charAt(0)) == 'Y';
        sc.close();

        double base;
        switch (room) {
            case 'S': base = 2500; break;
            case 'D': base = 4000; break;
            case 'U': base = 7000; break;
            default:
                System.out.println("Invalid room type.");
                return;
        }
        if (nights <= 0) {
            System.out.println("Nights must be positive.");
            return;
        }

        double nightly = peak ? base * 1.25 : base;
        if (weekend)   nightly += 500;
        if (breakfast) nightly += 350;

        double total = nightly * nights;

        System.out.printf("Nightly Rate : Rs %.2f%n", nightly);
        System.out.printf("%d-Night Total: Rs %.2f%n", nights, total);
    }
}
