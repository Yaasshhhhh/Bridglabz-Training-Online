import java.util.Scanner;

public class QuadraticSolver {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a, b, c: ");
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double c = sc.nextDouble();
        sc.close();

        if (a == 0) {
            System.out.println("Invalid: a must not be 0.");
            return;
        }

        double d = b * b - 4 * a * c;

        if (d > 0) {
            double sqrtD = Math.sqrt(d);
            double r1 = (-b + sqrtD) / (2 * a);
            double r2 = (-b - sqrtD) / (2 * a);
            System.out.printf("Discriminant: %.2f | Nature: Two Real Roots%n", d);
            System.out.printf("Root 1: %.2f | Root 2: %.2f%n", r1, r2);
        } else if (d == 0) {
            double r = -b / (2 * a);
            System.out.printf("Discriminant: %.2f | Nature: One Repeated Real Root%n", d);
            System.out.printf("Root: %.2f%n", r);
        } else {
            System.out.printf("Discriminant: %.2f | Nature: Complex (No Real Roots)%n", d);
        }
    }
}
