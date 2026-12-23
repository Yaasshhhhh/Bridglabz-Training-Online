import java.util.Scanner;

public class HonorsStanding {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter 3 subject marks: ");
        int m1 = sc.nextInt(), m2 = sc.nextInt(), m3 = sc.nextInt();
        sc.close();

        if (m1 < 0 || m1 > 100 || m2 < 0 || m2 > 100 || m3 < 0 || m3 > 100) {
            System.out.println("Invalid marks. Each must be between 0 and 100.");
            return;
        }

        double percentage = (m1 + m2 + m3) / 3.0;
        double score = percentage / 10.0;
        int lowest = Math.min(m1, Math.min(m2, m3));

        String standing;
        if (lowest < 40)                        standing = "Fail";
        else if (score >= 8.5 && lowest >= 50)  standing = "First Division with Distinction";
        else if (score >= 6.0)                  standing = "First Division";
        else if (score >= 4.0)                  standing = "Pass";
        else                                    standing = "Fail";

        System.out.printf("Percentage: %.2f%% | Score: %.2f/10 | Standing: %s%n",
                percentage, score, standing);
    }
}
