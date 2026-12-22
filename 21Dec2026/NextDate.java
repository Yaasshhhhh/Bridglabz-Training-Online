import java.util.Scanner;

public class NextDate {

    static boolean isLeap(int y) {
        return (y % 4 == 0 && y % 100 != 0) || (y % 400 == 0);
    }

    static int daysIn(int m, int y) {
        int[] days = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        if (m == 2 && isLeap(y)) return 29;
        return days[m - 1];
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter date (dd mm yyyy): ");
        int d = sc.nextInt();
        int m = sc.nextInt();
        int y = sc.nextInt();
        sc.close();

        if (y < 1 || m < 1 || m > 12 || d < 1 || d > daysIn(m, y)) {
            System.out.println("Invalid date.");
            return;
        }

        if (d < daysIn(m, y)) {
            d++;                    // normal day
        } else if (m < 12) {
            d = 1;                  // end of month
            m++;
        } else {
            d = 1;                  // 31 December
            m = 1;
            y++;
        }

        System.out.printf("Next Date: %02d-%02d-%04d%n", d, m, y);
    }
}
