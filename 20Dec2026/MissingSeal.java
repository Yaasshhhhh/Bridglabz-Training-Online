import java.util.Scanner;

public class MissingSeal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter total seal count N: ");
        int n = sc.nextInt();

        long expected = (long) n * (n + 1) / 2;
        long actual = 0;

        System.out.println("Enter " + (n - 1) + " scanned seals:");
        for (int i = 0; i < n - 1; i++) {
            actual += sc.nextInt();
        }
        sc.close();

        System.out.println("Missing Seal Number: " + (expected - actual));
    }
}
