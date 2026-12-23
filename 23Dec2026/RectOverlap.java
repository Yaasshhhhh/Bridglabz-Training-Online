import java.util.Scanner;

public class RectOverlap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Zone 1 (x1 y1 x2 y2): ");
        double x1 = sc.nextDouble(), y1 = sc.nextDouble();
        double x2 = sc.nextDouble(), y2 = sc.nextDouble();

        System.out.print("Zone 2 (x3 y3 x4 y4): ");
        double x3 = sc.nextDouble(), y3 = sc.nextDouble();
        double x4 = sc.nextDouble(), y4 = sc.nextDouble();
        sc.close();

        if (x1 >= x2 || y1 >= y2 || x3 >= x4 || y3 >= y4) {
            System.out.println("Invalid rectangle: bottom-left must be below and left of top-right.");
            return;
        }

        double width  = Math.min(x2, x4) - Math.max(x1, x3);
        double height = Math.min(y2, y4) - Math.max(y1, y3);

        if (width > 0 && height > 0) {
            System.out.println("Zones Overlap: Yes | Overlap Area: " + (width * height) + " sq.m");
        } else {
            System.out.println("Zones Overlap: No | Overlap Area: 0 sq.m");
        }
    }
}
