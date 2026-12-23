import java.util.Scanner;

public class AccessRights {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Permission code (0-7): ");
        int code = sc.nextInt();
        sc.close();

        if (code < 0 || code > 7) {
            System.out.println("Invalid code. Use a value from 0 to 7.");
            return;
        }

        final int VIEW = 1, EDIT = 2, DELETE = 4;

        System.out.println("Code " + code
                + " -> View: "   + ((code & VIEW)   != 0 ? "Yes" : "No")
                + " | Edit: "    + ((code & EDIT)   != 0 ? "Yes" : "No")
                + " | Delete: "  + ((code & DELETE) != 0 ? "Yes" : "No"));
    }
}
