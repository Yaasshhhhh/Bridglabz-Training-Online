import java.util.Scanner;

public class TempMonitor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of readings: ");
        int n = sc.nextInt();

        int[] readings = new int[n];
        System.out.println("Enter " + n + " readings (C):");
        for (int i = 0; i < n; i++) {
            readings[i] = sc.nextInt();
        }
        sc.close();

        boolean spikeFound = false;

        for (int i = 0; i < n; i++) {
            int r = readings[i];

            if (r < -10) {                       
                System.out.println("Skipped Glitch : " + r + " C");
                continue;
            }
            if (r > 8) {                         
                System.out.println("Danger Spike Halted at Reading #" + (i + 1) + " (" + r + " C)");
                spikeFound = true;
                break;
            }
        }

        if (!spikeFound) {
            System.out.println("All Safe");
        }
    }
}